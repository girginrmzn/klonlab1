package com.example

import com.example.data.CloningCurriculum
import com.example.data.InMemoryGamificationRepository
import com.example.data.TermQuestionBank
import com.example.data.TermQuestionBankAdvanced
import com.example.engine.CloningEngine
import com.example.engine.CloningViewModel
import com.example.engine.GamificationEngine
import com.example.types.CloningOutcomeTier
import com.example.types.DecisionRecord
import com.example.types.GamePhase
import com.example.types.QuestionDifficulty
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import kotlin.random.Random

@OptIn(ExperimentalCoroutinesApi::class)
class CloningEngineTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `question bank holds all 60 questions across four difficulty pools`() {
        assertEquals(20, TermQuestionBank.easyQuestions.size)
        assertEquals(20, TermQuestionBank.mediumQuestions.size)
        assertEquals(10, TermQuestionBankAdvanced.hardQuestions.size)
        assertEquals(10, TermQuestionBankAdvanced.trueFalseQuestions.size)
    }

    @Test
    fun `optimal choices and high knowledge yield healthy cloned lamb capped at 99 percent`() {
        val engine = CloningEngine(Random(42))
        val outcomes = CloningCurriculum.stages.mapIndexed { idx, stage ->
            val records = stage.steps.map { step ->
                DecisionRecord(
                    stageId = stage.id,
                    stepId = step.id,
                    stepTitle = step.title,
                    selectedOption = step.options.maxBy { it.choicePoints },
                    wasCriticalBottleneck = step.isCriticalBottleneck
                )
            }
            engine.evaluateStage(stage, idx, records, knowledgeScoreRaw = 500)
        }

        outcomes.forEach { outcome ->
            assertTrue("Survival must not exceed 0.99", outcome.survivalProbability <= 0.99f)
            assertTrue("Stage choice score must not exceed 99", outcome.stageChoiceScore <= 99f)
        }

        val result = engine.computeFinalResult(knowledgeScoreRaw = 500, stageOutcomes = outcomes)
        assertEquals(CloningOutcomeTier.HEALTHY_CLONED_LAMB, result.outcomeTier)
        assertTrue(result.breakdown.compositeScore in 72f..99f)
        assertTrue(result.geneticIdentityNote.contains("99"))
        assertTrue(result.geneticIdentityNote.contains("B KOYUNU", ignoreCase = true))
    }

    @Test
    fun `early bottleneck errors produce arrest or failure`() {
        val engine = CloningEngine(Random(7))
        val outcomes = CloningCurriculum.stages.mapIndexed { idx, stage ->
            val records = stage.steps.map { step ->
                DecisionRecord(
                    stageId = stage.id,
                    stepId = step.id,
                    stepTitle = step.title,
                    selectedOption = step.options.minBy { it.choicePoints },
                    wasCriticalBottleneck = step.isCriticalBottleneck
                )
            }
            engine.evaluateStage(stage, idx, records, knowledgeScoreRaw = 260)
        }

        val result = engine.computeFinalResult(knowledgeScoreRaw = 260, stageOutcomes = outcomes)
        assertTrue(
            result.outcomeTier == CloningOutcomeTier.EARLY_EMBRYONIC_ARREST ||
                result.outcomeTier == CloningOutcomeTier.IMPLANTATION_FAILURE
        )
        assertTrue(result.breakdown.bottleneckCount >= 3)
        assertTrue(result.breakdown.compositeScore <= 99f)
    }

    @Test
    fun `every simulation stage step provides between 3 and 5 options`() {
        CloningCurriculum.stages.forEach { stage ->
            stage.steps.forEach { step ->
                assertTrue(
                    "Step ${step.id} in ${stage.id} has ${step.options.size} options (expected 3..5)",
                    step.options.size in 3..5
                )
            }
        }
    }

    @Test
    fun `randomized gate terms provide 5 questions with Easy first and varied composition and answers`() {
        val laterOrderSet = mutableSetOf<List<QuestionDifficulty>>()
        repeat(40) { seed ->
            val gate = CloningCurriculum.buildRandomizedGateTerms(Random(seed))
            assertEquals(5, gate.size)
            assertEquals("First question must always be EASY", QuestionDifficulty.EASY, gate[0].difficulty)
            assertEquals(2, gate.count { it.difficulty == QuestionDifficulty.EASY })
            assertEquals(1, gate.count { it.difficulty == QuestionDifficulty.MEDIUM })
            assertEquals(1, gate.count { it.difficulty == QuestionDifficulty.HARD })
            assertEquals(1, gate.count { it.difficulty == QuestionDifficulty.TRUE_FALSE })
            assertEquals(5, gate.map { it.id }.toSet().size)
            assertTrue(gate.all { term -> term.options.count { it.isCorrect } == 1 })
            assertTrue(
                "Each 5-question round should show at least 4 distinct visuals",
                gate.map { it.remediation.diagramType }.toSet().size >= 4
            )

            laterOrderSet += gate.drop(1).map { it.difficulty }

            val correctIndices = gate.map { term -> term.options.indexOfFirst { it.isCorrect } }
            assertTrue("At most one question can have A as correct", correctIndices.count { it == 0 } <= 1)
            assertTrue("Consecutive questions must vary correct option slot", correctIndices.zipWithNext().all { (a, b) -> a != b })
        }
        assertTrue("Questions 2..5 order must vary randomly", laterOrderSet.size >= 4)
    }

    @Test
    fun `same-day history avoids repeats across 10 consecutive runs and never repeats immediately previous run`() {
        val seenToday = mutableSetOf<String>()
        var lastRun = emptySet<String>()

        repeat(10) { runIndex ->
            val gate = CloningCurriculum.buildRandomizedGateTerms(
                random = Random(200 + runIndex),
                avoidTermIds = lastRun,
                seenTodayIds = seenToday
            )
            val ids = gate.map { it.id }.toSet()
            assertTrue("Run $runIndex repeated a question from earlier today", ids.intersect(seenToday).isEmpty())
            assertTrue("Run $runIndex repeated a question from previous run", ids.intersect(lastRun).isEmpty())
            seenToday += ids
            lastRun = ids
        }
        assertEquals(50, seenToday.size)

        // Run 11: Hard/TF pools of 10 are exhausted for today, but immediate consecutive run must STILL not repeat
        val run11 = CloningCurriculum.buildRandomizedGateTerms(
            random = Random(999),
            avoidTermIds = lastRun,
            seenTodayIds = seenToday
        )
        val run11Ids = run11.map { it.id }.toSet()
        assertTrue("Consecutive run 11 must never repeat run 10 questions", run11Ids.intersect(lastRun).isEmpty())
    }

    @Test
    fun `randomized stages mix optimal and bad choice positions across steps`() {
        repeat(25) { seed ->
            val stages = CloningCurriculum.buildRandomizedStages(Random(seed))
            assertEquals(4, stages.size)
            stages.forEach { stage ->
                val bestIndices = stage.steps.map { step ->
                    val maxPts = step.options.maxOf { it.choicePoints }
                    step.options.indexOfFirst { it.choicePoints == maxPts }
                }
                assertTrue("Stage ${stage.id} must not put all optimal choices at top", bestIndices.any { it != 0 })
            }
            val allSteps = stages.flatMap { it.steps }
            val allWorstBottom = allSteps.all { step ->
                val minPts = step.options.minOf { it.choicePoints }
                step.options.indexOfFirst { it.choicePoints == minPts } == step.options.lastIndex
            }
            assertFalse("Worst option must not always sit at bottom across all steps", allWorstBottom)
        }
    }

    @Test
    fun `viewModel flows through 5-question gate, StageHub boxes, and GestationWait before FinalReport`() {
        val repo = InMemoryGamificationRepository()
        val vm = CloningViewModel(CloningEngine(Random(42)), Random(42), repo)
        assertEquals(1, vm.uiState.value.selectedHomeTab)
        vm.startGate()
        val firstRunIds = vm.uiState.value.activeGateTerms.map { it.id }.toSet()
        assertEquals(5, firstRunIds.size)
        assertEquals(5, vm.uiState.value.gamificationProfile.seenQuestionIdsToday.size)
        repeat(5) { idx ->
            val term = vm.uiState.value.activeGateTerms[idx]
            val correctOpt = term.options.first { it.isCorrect }
            vm.selectTermOption(correctOpt.id)
            vm.submitTermAnswer()
        }

        assertEquals(GamePhase.StageHub, vm.uiState.value.phase)
        assertEquals(500, vm.uiState.value.knowledgeScore)

        listOf(1, 0, 3, 2).forEach { stageIdx ->
            vm.openStageFromHub(stageIdx)
            val stage = vm.uiState.value.activeStages[stageIdx]
            stage.steps.forEach { step ->
                vm.selectStageChoice(step.options.maxBy { it.choicePoints })
                vm.confirmStageStep()
            }
            assertEquals(GamePhase.StageResolution(stageIdx), vm.uiState.value.phase)
            vm.proceedFromStageResolution()
            assertEquals(GamePhase.StageHub, vm.uiState.value.phase)
        }

        assertEquals(4, vm.uiState.value.stageOutcomes.size)
        vm.startGestationWait()
        assertEquals(GamePhase.GestationWait, vm.uiState.value.phase)
        vm.completeGestationWait()
        assertEquals(GamePhase.FinalReport, vm.uiState.value.phase)
        assertNotNull(vm.uiState.value.simulationResult)
        assertTrue(vm.uiState.value.simulationResult!!.breakdown.compositeScore <= 99f)
        assertNotNull(vm.uiState.value.lastRunReward)
        assertTrue(vm.uiState.value.gamificationProfile.totalXp > 0)

        // Starting a second run must not repeat any question from run 1, and reset returns to Ana Sayfa (tab 0)
        vm.resetSimulation(skipKnowledgeGate = false)
        assertEquals(0, vm.uiState.value.selectedHomeTab)
        vm.startGate()
        val secondRunIds = vm.uiState.value.activeGateTerms.map { it.id }.toSet()
        assertTrue("Second run must not overlap with first run", secondRunIds.intersect(firstRunIds).isEmpty())
        assertEquals(10, vm.uiState.value.gamificationProfile.seenQuestionIdsToday.size)
    }

    @Test
    fun `gamification engine advances ranks and unlocks streak and multi-birth badges`() {
        val engine = CloningEngine(Random(42))
        val outcomes = CloningCurriculum.stages.mapIndexed { idx, stage ->
            val records = stage.steps.map { step ->
                DecisionRecord(stage.id, step.id, step.title, step.options.maxBy { it.choicePoints }, step.isCriticalBottleneck)
            }
            engine.evaluateStage(stage, idx, records, knowledgeScoreRaw = 500)
        }
        val winningResult = engine.computeFinalResult(knowledgeScoreRaw = 500, stageOutcomes = outcomes)

        var profile = com.example.types.GamificationProfile()
        // Run 1
        val (p1, r1) = GamificationEngine.evaluateRunAndApply(profile, winningResult, firstTryCorrectCount = 5, remediatedCount = 0)
        profile = p1
        assertTrue(r1.newlyUnlockedBadges.any { it.id == "badge_first_lamb" })
        assertTrue(r1.newlyUnlockedBadges.any { it.id == "badge_first_gate" })
        assertTrue(r1.leveledUp)

        // Run 2 (streak = 2)
        val (p2, r2) = GamificationEngine.evaluateRunAndApply(profile, winningResult, firstTryCorrectCount = 5, remediatedCount = 0)
        profile = p2
        assertTrue(r2.newlyUnlockedBadges.any { it.id == "badge_streak_two" })

        // Run 3 (3 healthy lambs -> triple lamb badge + higher rank)
        val (p3, r3) = GamificationEngine.evaluateRunAndApply(profile, winningResult, firstTryCorrectCount = 5, remediatedCount = 0)
        assertTrue(r3.newlyUnlockedBadges.any { it.id == "badge_triple_lamb" })
        assertTrue(GamificationEngine.rankForXp(p3.totalXp).level >= 4)
    }

    @Test
    fun `daily streak increments across consecutive days, stays stable same day, resets on gap, and unlocks 3-day badge`() {
        val engine = CloningEngine(Random(42))
        val outcomes = CloningCurriculum.stages.mapIndexed { idx, stage ->
            val records = stage.steps.map { step ->
                DecisionRecord(stage.id, step.id, step.title, step.options.maxBy { it.choicePoints }, step.isCriticalBottleneck)
            }
            engine.evaluateStage(stage, idx, records, knowledgeScoreRaw = 500)
        }
        val winningResult = engine.computeFinalResult(knowledgeScoreRaw = 500, stageOutcomes = outcomes)

        var profile = com.example.types.GamificationProfile()
        // Day 1
        val (day1, _) = GamificationEngine.evaluateRunAndApply(
            profile, winningResult, 5, 0, todayKey = "2026-12-10", yesterdayKey = "2026-12-09"
        )
        assertEquals(1, day1.currentDailyStreak)
        assertEquals(1, day1.bestDailyStreak)

        // Same Day 1 repeat should keep streak at 1
        val (day1Repeat, _) = GamificationEngine.evaluateRunAndApply(
            day1, winningResult, 5, 0, todayKey = "2026-12-10", yesterdayKey = "2026-12-09"
        )
        assertEquals(1, day1Repeat.currentDailyStreak)

        // Day 2 consecutive
        val (day2, _) = GamificationEngine.evaluateRunAndApply(
            day1Repeat, winningResult, 5, 0, todayKey = "2026-12-11", yesterdayKey = "2026-12-10"
        )
        assertEquals(2, day2.currentDailyStreak)

        // Day 3 consecutive unlocks 3-day streak badge
        val (day3, r3) = GamificationEngine.evaluateRunAndApply(
            day2, winningResult, 5, 0, todayKey = "2026-12-12", yesterdayKey = "2026-12-11"
        )
        assertEquals(3, day3.currentDailyStreak)
        assertEquals(3, day3.bestDailyStreak)
        assertTrue(r3.newlyUnlockedBadges.any { it.id == "badge_daily_streak_3" })

        // Gap (skipped Dec 13 -> Dec 14) resets current streak to 1 while preserving bestDailyStreak = 3
        val (dayAfterGap, _) = GamificationEngine.evaluateRunAndApply(
            day3, winningResult, 5, 0, todayKey = "2026-12-14", yesterdayKey = "2026-12-13"
        )
        assertEquals(1, dayAfterGap.currentDailyStreak)
        assertEquals(3, dayAfterGap.bestDailyStreak)
    }

    @Test
    fun `theme selection supports all four themes and persists via ViewModel`() {
        assertEquals(7, com.example.ui.theme.AppThemeId.entries.size)
        val expectedThemes = listOf(
            com.example.ui.theme.AppThemeId.KLONLAB_COBALT,
            com.example.ui.theme.AppThemeId.OCEAN_DEPTHS,
            com.example.ui.theme.AppThemeId.BOTANICAL_GARDEN,
            com.example.ui.theme.AppThemeId.TECH_INNOVATION,
            com.example.ui.theme.AppThemeId.SUNSET_CORAL,
            com.example.ui.theme.AppThemeId.ARCTIC_AURORA,
            com.example.ui.theme.AppThemeId.ROYAL_LAVENDER
        )
        expectedThemes.forEach { themeId ->
            val palette = com.example.ui.theme.paletteForTheme(themeId)
            assertEquals(themeId, palette.id)
            assertEquals(themeId.isDark, palette.isDark)
            assertEquals("Theme $themeId must define 4 quiz tile tones", 4, palette.quizTileTones.size)
            assertEquals(
                "Theme $themeId quiz tile accents must all be distinct",
                4,
                palette.quizTileTones.map { it.accent }.toSet().size
            )
            assertEquals(
                "Theme $themeId quiz tile containers must all be distinct",
                4,
                palette.quizTileTones.map { it.container }.toSet().size
            )
        }

        val repo = InMemoryGamificationRepository()
        val vm = CloningViewModel(CloningEngine(Random(42)), Random(42), repo)
        vm.selectTheme(com.example.ui.theme.AppThemeId.OCEAN_DEPTHS)
        assertEquals("OCEAN_DEPTHS", vm.uiState.value.gamificationProfile.selectedThemeId)
        vm.selectTheme(com.example.ui.theme.AppThemeId.BOTANICAL_GARDEN)
        assertEquals("BOTANICAL_GARDEN", vm.uiState.value.gamificationProfile.selectedThemeId)
        vm.selectTheme(com.example.ui.theme.AppThemeId.TECH_INNOVATION)
        assertEquals("TECH_INNOVATION", vm.uiState.value.gamificationProfile.selectedThemeId)

        // Resetting gamification progress preserves selected visual theme
        vm.resetLocalGamificationProgress()
        assertEquals("TECH_INNOVATION", vm.uiState.value.gamificationProfile.selectedThemeId)
        assertEquals(12, GamificationEngine.badges.size)
    }

    @Test
    fun `retry after wrong answer keeps option order identical in same session`() {
        val repo = InMemoryGamificationRepository()
        val vm = CloningViewModel(CloningEngine(Random(7)), Random(7), repo)
        vm.startGate()
        val termBefore = vm.uiState.value.activeGateTerms[0]
        val orderBefore = termBefore.options.map { it.id }
        val wrongOpt = termBefore.options.first { !it.isCorrect }

        vm.selectTermOption(wrongOpt.id)
        vm.submitTermAnswer()
        assertTrue(vm.uiState.value.phase is GamePhase.TermRemediation)

        vm.retryTermAfterRemediation()
        assertTrue(vm.uiState.value.phase is GamePhase.TermQuestion)
        val orderAfter = vm.uiState.value.activeGateTerms[0].options.map { it.id }
        assertEquals("Option positions must not change on retry", orderBefore, orderAfter)
    }

    @Test
    fun `turkish video library covers dolly, all stages, core terms, and every diagram type`() {
        val lib = com.example.data.CloningVideoLibrary
        assertTrue(lib.dollyFeatureLesson.scenes.size >= 8)
        assertEquals(4, lib.stageRoleLessons.size)
        assertEquals(14, lib.allLessons.size)
        lib.allLessons.forEach { lesson ->
            assertTrue("Lesson ${lesson.id} must have scenes", lesson.scenes.isNotEmpty())
            assertNotNull("Lesson ${lesson.id} must bundle studio audio", lesson.audioRes)
            assertTrue("Lesson ${lesson.id} must define positive duration", lesson.totalDurationMs > 0)
            assertEquals("Lesson ${lesson.id} first scene must start at 0ms", 0, lesson.scenes.first().startMs)
            lesson.scenes.zipWithNext().forEach { (prev, next) ->
                assertTrue(
                    "Scene cues in ${lesson.id} must strictly increase (${prev.startMs} vs ${next.startMs})",
                    next.startMs > prev.startMs
                )
            }
            assertTrue(
                "Last scene in ${lesson.id} must start before totalDurationMs",
                lesson.scenes.last().startMs < lesson.totalDurationMs
            )
            lesson.scenes.forEach { scene ->
                assertTrue("Scene ${scene.id} must include Turkish narration", scene.narrationText.isNotBlank())
                assertTrue("Scene ${scene.id} must include subtitle", scene.subtitleText.isNotBlank())
            }
        }
        com.example.types.VisualDiagramType.entries.forEach { diagram ->
            val guide = lib.simpleGuideFor(diagram)
            assertTrue(guide.plainMeaning.isNotBlank())
            assertTrue(guide.everydayAnalogy.isNotBlank())
            assertTrue(lib.findLessonForDiagram(diagram).scenes.isNotEmpty())
        }
    }

    @Test
    fun `sheep matching round is balanced and perfect score unlocks badge`() {
        val round = com.example.data.SheepMatchingData.buildShuffledRound(Random(1), size = 8)
        assertEquals(8, round.size)
        assertEquals(8, round.map { it.id }.toSet().size)
        com.example.data.SheepRoleTarget.entries.forEach { role ->
            val count = round.count { it.target == role }
            assertTrue("Role $role should have at least 2 items, got $count", count >= 2)
        }

        val repo = InMemoryGamificationRepository()
        val vm = CloningViewModel(CloningEngine(Random(1)), Random(1), repo)
        vm.openSheepMatching()
        assertTrue(vm.uiState.value.phase is GamePhase.SheepMatching)

        vm.recordSheepMatchingComplete(correctCount = 8, totalCount = 8)
        val profile = vm.uiState.value.gamificationProfile
        assertEquals(1, profile.matchingWins)
        assertEquals(8, profile.bestMatchingScore)
        assertTrue("badge_matching_master" in profile.unlockedBadgeIds)
    }

    @Test
    fun `watched video tracking is idempotent and completing all 14 unlocks scholar badge`() {
        val repo = InMemoryGamificationRepository()
        val vm = CloningViewModel(CloningEngine(Random(2)), Random(2), repo)
        val allIds = com.example.data.CloningVideoLibrary.allLessons.map { it.id }
        assertEquals(14, allIds.size)

        vm.markVideoWatched(allIds.first())
        val xpAfterFirst = vm.uiState.value.gamificationProfile.totalXp
        assertEquals(10, xpAfterFirst)
        assertTrue(allIds.first() in vm.uiState.value.gamificationProfile.watchedVideoIds)

        // Marking the same video twice must not grant duplicate XP
        vm.markVideoWatched(allIds.first())
        assertEquals(xpAfterFirst, vm.uiState.value.gamificationProfile.totalXp)

        allIds.drop(1).forEach { vm.markVideoWatched(it) }
        val profile = vm.uiState.value.gamificationProfile
        assertEquals(14, profile.watchedVideoIds.size)
        assertTrue("badge_video_scholar" in profile.unlockedBadgeIds)
    }

    @Test
    fun `wrong answer bookmarks weak spot and retry quiz clears it for xp`() {
        val repo = InMemoryGamificationRepository()
        val vm = CloningViewModel(CloningEngine(Random(3)), Random(3), repo)
        vm.startGate()
        val firstTerm = vm.uiState.value.activeGateTerms.first()
        val wrongOpt = firstTerm.options.first { !it.isCorrect }

        vm.selectTermOption(wrongOpt.id)
        vm.submitTermAnswer()
        assertTrue(firstTerm.id in vm.uiState.value.gamificationProfile.weakQuestionIds)

        vm.startWeakSpotsQuiz()
        assertTrue(vm.uiState.value.phase is GamePhase.WeakSpotsQuiz)
        assertEquals(1, vm.uiState.value.weakSpotTerms.size)

        val xpBefore = vm.uiState.value.gamificationProfile.totalXp
        val correctOpt = vm.uiState.value.weakSpotTerms.first().options.first { it.isCorrect }
        vm.answerWeakSpotQuestion(correctOpt.id)

        assertTrue(vm.uiState.value.weakSpotCompleted)
        assertEquals(1, vm.uiState.value.weakSpotClearedCount)
        assertFalse(firstTerm.id in vm.uiState.value.gamificationProfile.weakQuestionIds)
        assertEquals(xpBefore + 15, vm.uiState.value.gamificationProfile.totalXp)
    }

    @Test
    fun `mock exam runs 10 questions, generates topic report, saves weak spots, and unlocks exam star`() {
        val repo = InMemoryGamificationRepository()
        val vm = CloningViewModel(CloningEngine(Random(5)), Random(5), repo)
        vm.startMockExam()
        val terms = vm.uiState.value.mockExamTerms
        assertEquals(10, terms.size)
        assertTrue(vm.uiState.value.phase is GamePhase.MockExamPlay)

        // Answer 8 correctly and 2 wrongly
        terms.forEachIndexed { idx, term ->
            val opt = if (idx < 8) {
                term.options.first { it.isCorrect }
            } else {
                term.options.first { !it.isCorrect }
            }
            vm.answerMockExamQuestion(opt.id, elapsedSec = (idx + 1) * 10)
        }

        assertTrue(vm.uiState.value.phase is GamePhase.MockExamReport)
        val summary = vm.uiState.value.mockExamSummary
        assertNotNull(summary)
        summary!!
        assertEquals(10, summary.totalQuestions)
        assertEquals(8, summary.correctCount)
        assertEquals(2, summary.wrongQuestionIds.size)
        assertTrue(summary.topicResults.isNotEmpty())
        assertFalse(summary.timedOut)

        val profile = vm.uiState.value.gamificationProfile
        assertEquals(1, profile.mockExamsCompleted)
        assertEquals(8, profile.bestMockExamScore)
        assertTrue(summary.wrongQuestionIds.all { it in profile.weakQuestionIds })
        assertTrue("badge_exam_star" in profile.unlockedBadgeIds)
    }

    @Test
    fun `first launch intro video shows once and stays dismissed across resets`() {
        val freshRepo = InMemoryGamificationRepository(com.example.types.GamificationProfile(hasSeenIntroVideo = false))
        val freshVm = CloningViewModel(CloningEngine(Random(11)), Random(11), freshRepo)
        assertTrue(freshVm.uiState.value.hasLoadedProfile)
        assertTrue(freshVm.uiState.value.isIntroVideoOpen)

        freshVm.dismissIntroVideo()
        assertFalse(freshVm.uiState.value.isIntroVideoOpen)
        assertTrue(freshVm.uiState.value.gamificationProfile.hasSeenIntroVideo)

        // Resetting game progress must preserve hasSeenIntroVideo = true
        freshVm.resetLocalGamificationProgress()
        assertTrue(freshVm.uiState.value.gamificationProfile.hasSeenIntroVideo)

        // Returning user should not see intro video automatically
        val returningRepo = InMemoryGamificationRepository(com.example.types.GamificationProfile(hasSeenIntroVideo = true))
        val returningVm = CloningViewModel(CloningEngine(Random(12)), Random(12), returningRepo)
        assertTrue(returningVm.uiState.value.hasLoadedProfile)
        assertFalse(returningVm.uiState.value.isIntroVideoOpen)

        // Manual replay opens it anytime
        returningVm.openIntroVideo()
        assertTrue(returningVm.uiState.value.isIntroVideoOpen)
    }

    @Test
    fun `pocket reels catalog resolves 50 unique studio-backed clips and persists likes and saves`() {
        val reels = com.example.data.PocketReelsData.allReels
        assertEquals(50, reels.size)
        assertEquals(50, reels.map { it.spec.id }.toSet().size)
        assertEquals(50, reels.map { it.spec.lessonId to it.spec.sceneIndex }.toSet().size)
        reels.forEach { reel ->
            assertNotNull("Reel ${reel.spec.id} must have studio audio", reel.lesson.audioRes)
            assertTrue("Reel ${reel.spec.id} endMs must exceed startMs", reel.endMs > reel.startMs)
            assertTrue("Reel ${reel.spec.id} must have positive duration", reel.durationSec >= 1)
            assertTrue("Reel ${reel.spec.id} must have caption", reel.scene.subtitleText.isNotBlank())
        }

        val feedA = com.example.data.PocketReelsData.buildRankedFeed(seed = 101L)
        val feedB = com.example.data.PocketReelsData.buildRankedFeed(seed = 202L)
        assertEquals(50, feedA.size)
        assertEquals(50, feedB.size)
        assertEquals(50, feedA.map { it.spec.id }.toSet().size)
        assertTrue(
            "Different seeds must vary reel order",
            feedA.map { it.spec.id } != feedB.map { it.spec.id }
        )
        // Verify adjacent reels do not repeat the same lesson when alternatives exist
        val consecutiveSame = feedA.zipWithNext().count { (a, b) -> a.lesson.id == b.lesson.id }
        assertEquals(0, consecutiveSame)

        val repo = InMemoryGamificationRepository()
        val vm = CloningViewModel(CloningEngine(Random(13)), Random(13), repo)
        vm.openPocketReels()
        assertTrue(vm.uiState.value.phase is GamePhase.PocketReels)
        assertFalse(vm.uiState.value.isIntroVideoOpen)
        assertTrue(vm.uiState.value.gamificationProfile.hasSeenIntroVideo)

        val firstId = reels.first().spec.id
        vm.toggleLikeReel(firstId)
        vm.toggleSaveReel(firstId)
        assertTrue(firstId in vm.uiState.value.gamificationProfile.likedReelIds)
        assertTrue(firstId in vm.uiState.value.gamificationProfile.savedReelIds)

        vm.toggleLikeReel(firstId)
        assertFalse(firstId in vm.uiState.value.gamificationProfile.likedReelIds)
        assertTrue(firstId in vm.uiState.value.gamificationProfile.savedReelIds)
    }

    @Test
    fun `clone workshop has 8 species with sheep easier than frog and 32 cytoplasm plus 28 donor cells`() {
        val data = com.example.data.CloneWorkshopData
        val species = com.example.data.ClonedSpecies.entries
        assertEquals(8, species.size)
        assertEquals(32, data.cytoplasmPool.size)
        assertEquals(32, data.cytoplasmPool.map { it.id }.toSet().size)
        assertEquals(28, data.donorCellPool.size)
        assertEquals(28, data.donorCellPool.map { it.id }.toSet().size)
        species.forEach { sp ->
            val next = data.pickNextRandomSpecies(sp, Random(42))
            assertTrue("Random next species must differ from ${sp.name}", next != sp)
        }

        // Explicitly verify Koyun (Sheep) is easier than Kurbağa (Frog)
        assertTrue(
            "Sheep difficulty (${com.example.data.ClonedSpecies.SHEEP.difficultyLevel}) must be lower than Frog (${com.example.data.ClonedSpecies.FROG.difficultyLevel})",
            com.example.data.ClonedSpecies.SHEEP.difficultyLevel < com.example.data.ClonedSpecies.FROG.difficultyLevel
        )
        assertTrue(
            "Sheep base success must exceed Frog base success",
            com.example.data.ClonedSpecies.SHEEP.baseSuccessPercent > com.example.data.ClonedSpecies.FROG.baseSuccessPercent
        )

        // Compatible sheep pair succeeds
        val sheepCyto = data.cytoplasmPool.first { it.id == "cyto_sheep_white" }
        val sheepCell = data.donorCellPool.first { it.id == "cell_sheep_white_g0" }
        val okRes = data.evaluateClone(
            com.example.data.ClonedSpecies.SHEEP,
            sheepCyto,
            sheepCell
        )
        assertTrue(okRes.succeeded)
        assertEquals(99, okRes.nuclearDnaPercent)
        assertEquals(1, okRes.mtDnaPercent)
        assertEquals(0, okRes.surrogateDnaPercent)

        // Lookalike quiz flags & bonus XP
        assertTrue(com.example.data.LookalikeGuess.DONOR_OWNER.isScientificallyAccurate)
        assertFalse(com.example.data.LookalikeGuess.CYTOPLASM_OWNER.isScientificallyAccurate)
        assertFalse(com.example.data.LookalikeGuess.SURROGATE_MOTHER.isScientificallyAccurate)
        assertFalse(com.example.data.LookalikeGuess.RANDOM_LOOK.isScientificallyAccurate)
        assertEquals(30, com.example.data.CloneWorkshopData.LOOKALIKE_BONUS_XP)
        assertTrue(
            data.lookalikeFeedbackFor(com.example.data.LookalikeGuess.DONOR_OWNER, sheepCell)
                .contains("+30 XP")
        )

        // Ensure selection cards have NO spoiler labels like "Tuzak" or "Riskli"
        data.cytoplasmPool.forEach { cyto ->
            assertFalse("Cytoplasm ${cyto.id} shortTrait must not spoil traps", cyto.shortTrait.contains("Tuzak", ignoreCase = true))
            assertFalse("Cytoplasm ${cyto.id} shortTrait must not say Riskli", cyto.shortTrait.contains("Risk", ignoreCase = true))
        }
        data.donorCellPool.forEach { cell ->
            assertFalse("Donor cell ${cell.id} shortTrait must not spoil traps", cell.shortTrait.contains("Tuzak", ignoreCase = true))
            assertFalse("Donor cell ${cell.id} shortTrait must not say Riskli", cell.shortTrait.contains("Risk", ignoreCase = true))
        }

        // Un-enucleated trap fails with UNENUCLEATED_EGG reason and real remediation video
        val trapCyto = data.cytoplasmPool.first { it.id == "cyto_sheep_unenuc" }
        val trapRes = data.evaluateClone(
            com.example.data.ClonedSpecies.SHEEP,
            trapCyto,
            sheepCell
        )
        assertFalse(trapRes.succeeded)
        assertEquals(com.example.data.CloneFailureReason.UNENUCLEATED_EGG, trapRes.primaryFailureReason)
        assertTrue(trapRes.warnings.isNotEmpty())
        val failureOpts = data.buildFailureQuizOptions(trapRes.primaryFailureReason!!)
        assertEquals(4, failureOpts.size)
        assertTrue(trapRes.primaryFailureReason in failureOpts)
        assertNotNull(com.example.data.CloningVideoLibrary.findLessonById(trapRes.primaryFailureReason!!.remediationLessonId))

        // Cross-species mismatch fails with SPECIES_MISMATCH reason and real remediation video
        val frogCell = data.donorCellPool.first { it.id == "cell_frog_tadpole" }
        val mismatchRes = data.evaluateClone(
            com.example.data.ClonedSpecies.SHEEP,
            sheepCyto,
            frogCell
        )
        assertFalse(mismatchRes.succeeded)
        assertEquals(0, mismatchRes.successChancePercent)
        assertEquals(com.example.data.CloneFailureReason.SPECIES_MISMATCH, mismatchRes.primaryFailureReason)
        assertNotNull(com.example.data.CloningVideoLibrary.findLessonById(mismatchRes.primaryFailureReason!!.remediationLessonId))

        // ViewModel navigation + XP award
        val repo = InMemoryGamificationRepository()
        val vm = CloningViewModel(CloningEngine(Random(21)), Random(21), repo)
        vm.openCloneWorkshop()
        assertTrue(vm.uiState.value.phase is GamePhase.CloneWorkshop)
        val xpBefore = vm.uiState.value.gamificationProfile.totalXp
        vm.awardWorkshopXp(okRes.xpEarned)
        assertEquals(xpBefore + okRes.xpEarned, vm.uiState.value.gamificationProfile.totalXp)
    }
}
