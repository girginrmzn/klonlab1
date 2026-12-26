package com.example.engine

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.CloningCurriculum
import com.example.data.CloningVideoLibrary
import com.example.data.DataStoreGamificationRepository
import com.example.data.GamificationRepository
import com.example.data.InMemoryGamificationRepository
import com.example.data.TermQuestionBank
import com.example.data.TermQuestionBankAdvanced
import com.example.types.BiologyTerm
import com.example.types.CloningGameUiState
import com.example.types.DecisionRecord
import com.example.types.GamePhase
import com.example.types.MockExamSummary
import com.example.types.MockExamTopicResult
import com.example.types.StageChoiceOption
import com.example.types.VisualDiagramType
import com.example.ui.theme.AppThemeId
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

class CloningViewModel(
    private val engine: CloningEngine = CloningEngine(),
    private val random: Random = Random.Default,
    private val gamificationRepository: GamificationRepository = InMemoryGamificationRepository()
) : ViewModel() {

    private var lastGateTermIds: Set<String> = emptySet()

    private val _uiState = MutableStateFlow(
        CloningGameUiState(
            activeStages = CloningCurriculum.buildRandomizedStages(random)
        )
    )
    val uiState: StateFlow<CloningGameUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            gamificationRepository.profileFlow.collect { storedProfile ->
                _uiState.update { state ->
                    val shouldAutoShowIntro = !state.hasLoadedProfile && !storedProfile.hasSeenIntroVideo
                    state.copy(
                        gamificationProfile = storedProfile,
                        hasLoadedProfile = true,
                        isIntroVideoOpen = state.isIntroVideoOpen || shouldAutoShowIntro
                    )
                }
            }
        }
    }

    fun startGate() {
        val currentProfile = _uiState.value.gamificationProfile
        val (today, yesterday) = GamificationEngine.dateKeysFor()
        val effectiveSeenToday = if (currentProfile.questionHistoryDate == today) {
            currentProfile.seenQuestionIdsToday.toSet()
        } else {
            emptySet()
        }
        val avoidConsecutive = lastGateTermIds + currentProfile.lastRunQuestionIds.toSet()

        val randomizedTerms = CloningCurriculum.buildRandomizedGateTerms(
            random = random,
            avoidTermIds = avoidConsecutive,
            seenTodayIds = effectiveSeenToday
        )
        val randomizedStages = CloningCurriculum.buildRandomizedStages(random)
        val newIds = randomizedTerms.map { it.id }
        lastGateTermIds = newIds.toSet()

        val updatedHistoryProfile = GamificationEngine.applyDailyStreak(
            profile = currentProfile.copy(
                questionHistoryDate = today,
                seenQuestionIdsToday = (effectiveSeenToday + newIds).toList(),
                lastRunQuestionIds = newIds
            ),
            todayKey = today,
            yesterdayKey = yesterday
        )
        viewModelScope.launch {
            gamificationRepository.saveProfile(updatedHistoryProfile)
        }

        _uiState.update {
            it.copy(
                phase = GamePhase.TermQuestion(termIndex = 0),
                activeGateTerms = randomizedTerms,
                activeStages = randomizedStages,
                knowledgeScore = 0,
                firstTryCorrectCount = 0,
                termAttempts = emptyMap(),
                remediatedTermIds = emptySet(),
                selectedTermOptionId = null,
                termWrongNotice = null,
                gamificationProfile = updatedHistoryProfile
            )
        }
    }

    fun selectTermOption(optionId: String) {
        _uiState.update {
            it.copy(
                selectedTermOptionId = optionId,
                termWrongNotice = null
            )
        }
    }

    fun submitTermAnswer() {
        val current = _uiState.value
        val phase = current.phase as? GamePhase.TermQuestion ?: return
        val gateTerms = current.activeGateTerms.ifEmpty { CloningCurriculum.criticalTerms }
        val term = gateTerms.getOrNull(phase.termIndex) ?: return
        val selectedId = current.selectedTermOptionId ?: return
        val option = term.options.find { it.id == selectedId } ?: return

        val previousAttempts = current.termAttempts[term.id] ?: 0
        val updatedAttempts = current.termAttempts + (term.id to (previousAttempts + 1))

        if (option.isCorrect) {
            val hadRemediation = term.id in current.remediatedTermIds
            val earnedPoints = if (previousAttempts == 0 && !hadRemediation) {
                term.masteryPointsFirstTry
            } else {
                term.masteryPointsAfterLearning
            }
            val updatedScore = current.knowledgeScore + earnedPoints
            val updatedFirstTry = if (previousAttempts == 0 && !hadRemediation) {
                current.firstTryCorrectCount + 1
            } else {
                current.firstTryCorrectCount
            }

            val nextTermIndex = phase.termIndex + 1
            val nextPhase = if (nextTermIndex < gateTerms.size) {
                GamePhase.TermQuestion(termIndex = nextTermIndex)
            } else {
                GamePhase.StageHub
            }

            _uiState.update {
                it.copy(
                    phase = nextPhase,
                    knowledgeScore = updatedScore,
                    firstTryCorrectCount = updatedFirstTry,
                    termAttempts = updatedAttempts,
                    selectedTermOptionId = null,
                    termWrongNotice = null
                )
            }
        } else {
            // Do not eliminate player: launch interactive Micro-Learning Remediation Card
            // and automatically bookmark this question under Weak Spots for later review
            val updatedWeak = (current.gamificationProfile.weakQuestionIds + term.id).distinct()
            val updatedProfile = current.gamificationProfile.copy(weakQuestionIds = updatedWeak)
            viewModelScope.launch {
                gamificationRepository.saveProfile(updatedProfile)
            }
            _uiState.update {
                it.copy(
                    phase = GamePhase.TermRemediation(termIndex = phase.termIndex),
                    termAttempts = updatedAttempts,
                    remediatedTermIds = it.remediatedTermIds + term.id,
                    selectedTermOptionId = null,
                    termWrongNotice = option.quickFeedback,
                    gamificationProfile = updatedProfile
                )
            }
        }
    }

    fun retryTermAfterRemediation() {
        val current = _uiState.value
        val phase = current.phase as? GamePhase.TermRemediation ?: return
        // Preserve exact option order on retry so the learner is not confused by shifting slots.
        // Option shuffling only happens when a brand-new quiz session starts via startGate().
        _uiState.update {
            it.copy(
                phase = GamePhase.TermQuestion(termIndex = phase.termIndex),
                selectedTermOptionId = null,
                termWrongNotice = null
            )
        }
    }

    fun selectStageChoice(option: StageChoiceOption) {
        val current = _uiState.value
        val phase = current.phase as? GamePhase.StagePlay ?: return
        val stages = current.activeStages.ifEmpty { CloningCurriculum.stages }
        val stage = stages.getOrNull(phase.stageIndex) ?: return
        val step = stage.steps.getOrNull(phase.stepIndex) ?: return

        _uiState.update { state ->
            state.copy(
                currentStageDecisions = state.currentStageDecisions + (step.id to option)
            )
        }
    }

    fun confirmStageStep() {
        val current = _uiState.value
        val phase = current.phase as? GamePhase.StagePlay ?: return
        val stages = current.activeStages.ifEmpty { CloningCurriculum.stages }
        val stage = stages.getOrNull(phase.stageIndex) ?: return
        val step = stage.steps.getOrNull(phase.stepIndex) ?: return

        current.currentStageDecisions[step.id] ?: return
        val nextStepIndex = phase.stepIndex + 1

        if (nextStepIndex < stage.steps.size) {
            _uiState.update {
                it.copy(phase = GamePhase.StagePlay(stageIndex = phase.stageIndex, stepIndex = nextStepIndex))
            }
        } else {
            val records = stage.steps.mapNotNull { s ->
                val opt = current.currentStageDecisions[s.id] ?: return@mapNotNull null
                DecisionRecord(
                    stageId = stage.id,
                    stepId = s.id,
                    stepTitle = s.title,
                    selectedOption = opt,
                    wasCriticalBottleneck = s.isCriticalBottleneck
                )
            }
            val stageOutcome = engine.evaluateStage(
                stage = stage,
                stageIndex = phase.stageIndex,
                decisions = records,
                knowledgeScoreRaw = current.knowledgeScore
            )

            _uiState.update { state ->
                val updatedOutcomes = state.stageOutcomes
                    .filterNot { it.stageIndex == phase.stageIndex } + stageOutcome
                state.copy(
                    phase = GamePhase.StageResolution(stageIndex = phase.stageIndex),
                    allStageDecisions = state.allStageDecisions + (phase.stageIndex to records),
                    stageOutcomes = updatedOutcomes.sortedBy { it.stageIndex },
                    currentStageDecisions = emptyMap()
                )
            }
        }
    }

    fun openStageFromHub(stageIndex: Int) {
        val current = _uiState.value
        val stages = current.activeStages.ifEmpty { CloningCurriculum.stages }
        if (stageIndex !in stages.indices) return
        _uiState.update {
            it.copy(
                phase = GamePhase.StagePlay(stageIndex = stageIndex, stepIndex = 0),
                currentStageDecisions = emptyMap()
            )
        }
    }

    fun proceedFromStageResolution() {
        val current = _uiState.value
        if (current.phase !is GamePhase.StageResolution) return
        _uiState.update {
            it.copy(
                phase = GamePhase.StageHub,
                currentStageDecisions = emptyMap()
            )
        }
    }

    fun startGestationWait() {
        val current = _uiState.value
        val stages = current.activeStages.ifEmpty { CloningCurriculum.stages }
        if (current.stageOutcomes.size < stages.size) return
        _uiState.update {
            it.copy(phase = GamePhase.GestationWait)
        }
    }

    fun completeGestationWait() {
        val current = _uiState.value
        if (current.phase !is GamePhase.GestationWait) return
        val result = engine.computeFinalResult(
            knowledgeScoreRaw = current.knowledgeScore,
            stageOutcomes = current.stageOutcomes
        )
        val (today, yesterday) = GamificationEngine.dateKeysFor()
        val (updatedProfile, reward) = GamificationEngine.evaluateRunAndApply(
            currentProfile = current.gamificationProfile,
            result = result,
            firstTryCorrectCount = current.firstTryCorrectCount,
            remediatedCount = current.remediatedTermIds.size,
            todayKey = today,
            yesterdayKey = yesterday
        )
        viewModelScope.launch {
            gamificationRepository.saveProfile(updatedProfile)
        }
        _uiState.update {
            it.copy(
                phase = GamePhase.FinalReport,
                simulationResult = result,
                gamificationProfile = updatedProfile,
                lastRunReward = reward
            )
        }
    }

    fun selectHomeTab(tabIndex: Int) {
        _uiState.update { it.copy(selectedHomeTab = tabIndex.coerceIn(0, 1)) }
    }

    fun openBadgeCabinet(open: Boolean) {
        _uiState.update { it.copy(isBadgeCabinetOpen = open) }
    }

    fun openThemeDialog(open: Boolean) {
        _uiState.update {
            it.copy(
                isThemeDialogOpen = open,
                widgetPinNotice = if (open) it.widgetPinNotice else null
            )
        }
    }

    fun selectTheme(themeId: AppThemeId) {
        val currentProfile = _uiState.value.gamificationProfile
        if (currentProfile.selectedThemeId == themeId.name) return
        val updated = currentProfile.copy(selectedThemeId = themeId.name)
        _uiState.update { it.copy(gamificationProfile = updated) }
        viewModelScope.launch {
            gamificationRepository.saveProfile(updated)
        }
    }

    fun setWidgetPinNotice(notice: String?) {
        _uiState.update { it.copy(widgetPinNotice = notice) }
    }

    fun resetLocalGamificationProgress() {
        val currentProfile = _uiState.value.gamificationProfile
        val preservedTheme = currentProfile.selectedThemeId
        val preservedIntroSeen = currentProfile.hasSeenIntroVideo
        viewModelScope.launch {
            gamificationRepository.clearProfile()
            if (preservedIntroSeen) {
                gamificationRepository.saveProfile(
                    com.example.types.GamificationProfile(
                        selectedThemeId = preservedTheme,
                        hasSeenIntroVideo = true
                    )
                )
            }
        }
        _uiState.update {
            it.copy(
                gamificationProfile = com.example.types.GamificationProfile(
                    selectedThemeId = preservedTheme,
                    hasSeenIntroVideo = preservedIntroSeen
                ),
                lastRunReward = null
            )
        }
    }

    fun navigateBackInStageOrGate(): Boolean {
        val current = _uiState.value
        if (current.isIntroVideoOpen) {
            dismissIntroVideo()
            return true
        }
        if (current.isBadgeCabinetOpen) {
            _uiState.update { it.copy(isBadgeCabinetOpen = false) }
            return true
        }
        if (current.isThemeDialogOpen) {
            _uiState.update { it.copy(isThemeDialogOpen = false, widgetPinNotice = null) }
            return true
        }
        return when (val phase = current.phase) {
            is GamePhase.IntroGate -> false
            is GamePhase.TermQuestion -> {
                if (phase.termIndex == 0) {
                    _uiState.update { it.copy(phase = GamePhase.IntroGate, selectedTermOptionId = null) }
                } else {
                    _uiState.update { it.copy(phase = GamePhase.TermQuestion(phase.termIndex - 1), selectedTermOptionId = null) }
                }
                true
            }
            is GamePhase.TermRemediation -> {
                retryTermAfterRemediation()
                true
            }
            is GamePhase.StageHub -> false
            is GamePhase.StagePlay -> {
                if (phase.stepIndex > 0) {
                    _uiState.update {
                        it.copy(phase = GamePhase.StagePlay(phase.stageIndex, phase.stepIndex - 1))
                    }
                } else {
                    _uiState.update {
                        it.copy(
                            phase = GamePhase.StageHub,
                            currentStageDecisions = emptyMap()
                        )
                    }
                }
                true
            }
            is GamePhase.StageResolution -> {
                _uiState.update {
                    it.copy(
                        phase = GamePhase.StageHub,
                        currentStageDecisions = emptyMap()
                    )
                }
                true
            }
            is GamePhase.GestationWait -> true
            is GamePhase.FinalReport -> {
                if (current.reviewModeStageIndex != null) {
                    _uiState.update { it.copy(reviewModeStageIndex = null) }
                } else {
                    resetSimulation(skipKnowledgeGate = false)
                }
                true
            }
            is GamePhase.SheepMatching,
            is GamePhase.WeakSpotsQuiz,
            is GamePhase.MockExamPlay,
            is GamePhase.MockExamReport,
            is GamePhase.PocketReels,
            is GamePhase.CloneWorkshop -> {
                _uiState.update {
                    it.copy(
                        phase = GamePhase.IntroGate,
                        selectedHomeTab = 0,
                        weakSpotFeedback = null
                    )
                }
                true
            }
        }
    }

    private fun allQuestionsPool(): List<BiologyTerm> {
        return TermQuestionBank.easyQuestions +
            TermQuestionBank.mediumQuestions +
            TermQuestionBankAdvanced.hardQuestions +
            TermQuestionBankAdvanced.trueFalseQuestions
    }

    private fun unlockEligibleExtraBadges(profile: com.example.types.GamificationProfile): com.example.types.GamificationProfile {
        val newlyUnlocked = GamificationEngine.badges.filter { badge ->
            badge.id !in profile.unlockedBadgeIds &&
                GamificationEngine.badgeProgress(badge, profile).let { (cur, target) -> cur >= target }
        }
        if (newlyUnlocked.isEmpty()) return profile
        val bonusXp = newlyUnlocked.sumOf { it.xpReward }
        return profile.copy(
            totalXp = profile.totalXp + bonusXp,
            unlockedBadgeIds = profile.unlockedBadgeIds + newlyUnlocked.map { it.id }
        )
    }

    // Feature #1: Track watched video lessons & unlock 14-video scholar badge
    fun markVideoWatched(lessonId: String) {
        val current = _uiState.value.gamificationProfile
        if (lessonId in current.watchedVideoIds) return
        val updatedBase = current.copy(
            watchedVideoIds = current.watchedVideoIds + lessonId,
            totalXp = current.totalXp + 10
        )
        val updated = unlockEligibleExtraBadges(updatedBase)
        _uiState.update { it.copy(gamificationProfile = updated) }
        viewModelScope.launch {
            gamificationRepository.saveProfile(updated)
        }
    }

    // Feature #2: A / B / C Sheep Matching Mini-Game
    fun openSheepMatching() {
        _uiState.update {
            it.copy(phase = GamePhase.SheepMatching)
        }
    }

    fun recordSheepMatchingComplete(correctCount: Int, totalCount: Int) {
        val current = _uiState.value.gamificationProfile
        val xpGain = if (correctCount == totalCount) 55 else 25 + correctCount * 3
        val updatedBase = current.copy(
            totalXp = current.totalXp + xpGain,
            matchingWins = current.matchingWins + if (correctCount == totalCount) 1 else 0,
            bestMatchingScore = maxOf(current.bestMatchingScore, correctCount)
        )
        val updated = unlockEligibleExtraBadges(updatedBase)
        _uiState.update { it.copy(gamificationProfile = updated) }
        viewModelScope.launch {
            gamificationRepository.saveProfile(updated)
        }
    }

    // First-launch App Intro / How-To-Use Video
    fun openIntroVideo() {
        _uiState.update { it.copy(isIntroVideoOpen = true) }
    }

    fun dismissIntroVideo() {
        val current = _uiState.value.gamificationProfile
        val updated = if (current.hasSeenIntroVideo) current else current.copy(hasSeenIntroVideo = true)
        _uiState.update {
            it.copy(
                isIntroVideoOpen = false,
                gamificationProfile = updated
            )
        }
        if (!current.hasSeenIntroVideo) {
            viewModelScope.launch {
                gamificationRepository.saveProfile(updated)
            }
        }
    }

    // Cep Bilgi — Vertical Reels Mode
    fun openPocketReels() {
        val current = _uiState.value.gamificationProfile
        val updated = if (current.hasSeenIntroVideo) current else current.copy(hasSeenIntroVideo = true)
        _uiState.update {
            it.copy(
                phase = GamePhase.PocketReels,
                isIntroVideoOpen = false,
                gamificationProfile = updated
            )
        }
        if (!current.hasSeenIntroVideo) {
            viewModelScope.launch {
                gamificationRepository.saveProfile(updated)
            }
        }
    }

    fun toggleLikeReel(reelId: String) {
        val current = _uiState.value.gamificationProfile
        val nextLiked = if (reelId in current.likedReelIds) {
            current.likedReelIds - reelId
        } else {
            current.likedReelIds + reelId
        }
        val updated = current.copy(likedReelIds = nextLiked)
        _uiState.update { it.copy(gamificationProfile = updated) }
        viewModelScope.launch {
            gamificationRepository.saveProfile(updated)
        }
    }

    fun toggleSaveReel(reelId: String) {
        val current = _uiState.value.gamificationProfile
        val nextSaved = if (reelId in current.savedReelIds) {
            current.savedReelIds - reelId
        } else {
            current.savedReelIds + reelId
        }
        val updated = current.copy(savedReelIds = nextSaved)
        _uiState.update { it.copy(gamificationProfile = updated) }
        viewModelScope.launch {
            gamificationRepository.saveProfile(updated)
        }
    }

    // Clone Workshop (8 species + mouse/touch drag-and-drop + lookalike tab)
    fun openCloneWorkshop() {
        _uiState.update { it.copy(phase = GamePhase.CloneWorkshop) }
    }

    fun awardWorkshopXp(xpEarned: Int) {
        if (xpEarned <= 0) return
        val current = _uiState.value.gamificationProfile
        val updatedBase = current.copy(totalXp = current.totalXp + xpEarned)
        val updated = unlockEligibleExtraBadges(updatedBase)
        _uiState.update { it.copy(gamificationProfile = updated) }
        viewModelScope.launch {
            gamificationRepository.saveProfile(updated)
        }
    }

    // Feature #3: Weak Spots Retry Mode
    fun startWeakSpotsQuiz() {
        val weakIds = _uiState.value.gamificationProfile.weakQuestionIds.toSet()
        val matched = allQuestionsPool().filter { it.id in weakIds }.shuffled(random)
        _uiState.update {
            it.copy(
                phase = GamePhase.WeakSpotsQuiz(questionIndex = 0),
                weakSpotTerms = matched,
                weakSpotClearedCount = 0,
                weakSpotFeedback = null,
                weakSpotCompleted = matched.isEmpty()
            )
        }
    }

    fun answerWeakSpotQuestion(optionId: String) {
        val current = _uiState.value
        val phase = current.phase as? GamePhase.WeakSpotsQuiz ?: return
        val term = current.weakSpotTerms.getOrNull(phase.questionIndex) ?: return
        val opt = term.options.find { it.id == optionId } ?: return

        if (opt.isCorrect) {
            val remainingWeak = current.gamificationProfile.weakQuestionIds.filterNot { it == term.id }
            val updatedProfile = current.gamificationProfile.copy(
                weakQuestionIds = remainingWeak,
                totalXp = current.gamificationProfile.totalXp + 15
            )
            viewModelScope.launch {
                gamificationRepository.saveProfile(updatedProfile)
            }
            val nextIdx = phase.questionIndex + 1
            val isDone = nextIdx >= current.weakSpotTerms.size
            _uiState.update {
                it.copy(
                    phase = GamePhase.WeakSpotsQuiz(questionIndex = if (isDone) phase.questionIndex else nextIdx),
                    weakSpotClearedCount = it.weakSpotClearedCount + 1,
                    weakSpotFeedback = null,
                    weakSpotCompleted = isDone,
                    gamificationProfile = updatedProfile
                )
            }
        } else {
            _uiState.update {
                it.copy(weakSpotFeedback = opt.quickFeedback)
            }
        }
    }

    // Feature #4: Timed 10-Question Mock Exam & Topic Report Card
    fun startMockExam() {
        val pool = allQuestionsPool()
        val easy = TermQuestionBank.easyQuestions.shuffled(random).take(3)
        val medium = TermQuestionBank.mediumQuestions.shuffled(random).take(3)
        val hard = TermQuestionBankAdvanced.hardQuestions.shuffled(random).take(2)
        val tf = TermQuestionBankAdvanced.trueFalseQuestions.shuffled(random).take(2)
        val selected = (easy + medium + hard + tf)
            .distinctBy { it.id }
            .ifEmpty { pool.take(10) }
            .shuffled(random)
            .map { term ->
                term.copy(options = term.options.shuffled(random))
            }

        _uiState.update {
            it.copy(
                phase = GamePhase.MockExamPlay(questionIndex = 0),
                mockExamTerms = selected,
                mockExamAnswers = emptyMap(),
                mockExamElapsedSec = 0,
                mockExamSummary = null
            )
        }
    }

    fun answerMockExamQuestion(optionId: String, elapsedSec: Int) {
        val current = _uiState.value
        val phase = current.phase as? GamePhase.MockExamPlay ?: return
        val term = current.mockExamTerms.getOrNull(phase.questionIndex) ?: return
        val updatedAnswers = current.mockExamAnswers + (term.id to optionId)
        val nextIdx = phase.questionIndex + 1

        if (nextIdx < current.mockExamTerms.size) {
            _uiState.update {
                it.copy(
                    phase = GamePhase.MockExamPlay(questionIndex = nextIdx),
                    mockExamAnswers = updatedAnswers,
                    mockExamElapsedSec = elapsedSec
                )
            }
        } else {
            finishMockExam(updatedAnswers, elapsedSec, timedOut = false)
        }
    }

    fun timeoutMockExam(elapsedSec: Int) {
        val current = _uiState.value
        if (current.phase !is GamePhase.MockExamPlay) return
        finishMockExam(current.mockExamAnswers, elapsedSec, timedOut = true)
    }

    private fun topicMetaFor(diagram: VisualDiagramType): Pair<String, String> = when (diagram) {
        VisualDiagramType.SHEEP_A_OOCYTE,
        VisualDiagramType.ENUCLEATION,
        VisualDiagramType.TERMS_SCNT_TOOLS -> "Yumurta & Enükleasyon" to CloningVideoLibrary.VIDEO_ID_ENUCLEATION
        VisualDiagramType.SHEEP_B_SOMATIC,
        VisualDiagramType.G0_SYNCHRONIZATION,
        VisualDiagramType.DOLLY_MAMMARY -> "B Koyunu & G0 Evresi" to CloningVideoLibrary.VIDEO_ID_G0
        VisualDiagramType.NUCLEAR_TRANSFER,
        VisualDiagramType.ELECTROFUSION_ACTIVATION,
        VisualDiagramType.LAB_CULTURE,
        VisualDiagramType.EMBRYO_DIVISION,
        VisualDiagramType.STAGES_FUSION_TIMELINE -> "Aktarım & Embriyo" to CloningVideoLibrary.VIDEO_ID_LAB
        VisualDiagramType.SHEEP_C_SURROGATE,
        VisualDiagramType.STAGES_BIRTH_OUTCOME -> "Taşıyıcı Anne (C)" to CloningVideoLibrary.VIDEO_ID_SHEEP_C
        VisualDiagramType.MITOCHONDRIAL_DNA,
        VisualDiagramType.GENETIC_INHERITANCE -> "Mitokondriyal DNA" to CloningVideoLibrary.VIDEO_ID_MTDNA
        VisualDiagramType.IDENTICAL_TWINS,
        VisualDiagramType.THERAPEUTIC_VS_REPRODUCTIVE,
        VisualDiagramType.CLONING_VS_ENGINEERING -> "Klonlama Türleri" to CloningVideoLibrary.VIDEO_ID_THERAPEUTIC
        VisualDiagramType.ENVIRONMENT_PHENOTYPE,
        VisualDiagramType.GENETIC_DIVERSITY_RISK,
        VisualDiagramType.ETHICS_CONSERVATION -> "Çevre & Etik" to CloningVideoLibrary.VIDEO_ID_ENVIRONMENT
        else -> "Temel Klonlama" to CloningVideoLibrary.VIDEO_ID_CLONING_BASICS
    }

    private fun finishMockExam(answers: Map<String, String>, elapsedSec: Int, timedOut: Boolean) {
        val current = _uiState.value
        val terms = current.mockExamTerms
        val wrongIds = mutableListOf<String>()
        var correctTotal = 0

        val topicBuckets = linkedMapOf<String, Triple<Int, Int, String>>()
        terms.forEach { term ->
            val pickedId = answers[term.id]
            val isRight = pickedId != null && term.options.any { it.id == pickedId && it.isCorrect }
            if (isRight) {
                correctTotal += 1
            } else {
                wrongIds += term.id
            }
            val (topicName, videoId) = topicMetaFor(term.remediation.diagramType)
            val prev = topicBuckets[topicName] ?: Triple(0, 0, videoId)
            topicBuckets[topicName] = Triple(prev.first + if (isRight) 1 else 0, prev.second + 1, videoId)
        }

        val topicResults = topicBuckets.map { (name, triple) ->
            MockExamTopicResult(
                topicName = name,
                correct = triple.first,
                total = triple.second,
                suggestedVideoId = triple.third
            )
        }.sortedBy { it.correct.toFloat() / it.total.coerceAtLeast(1) }

        val xpEarned = 20 + correctTotal * 8
        val summary = MockExamSummary(
            totalQuestions = terms.size,
            correctCount = correctTotal,
            elapsedSeconds = elapsedSec,
            xpEarned = xpEarned,
            timedOut = timedOut,
            topicResults = topicResults,
            wrongQuestionIds = wrongIds
        )

        val mergedWeak = (current.gamificationProfile.weakQuestionIds + wrongIds).distinct()
        val updatedBase = current.gamificationProfile.copy(
            totalXp = current.gamificationProfile.totalXp + xpEarned,
            weakQuestionIds = mergedWeak,
            mockExamsCompleted = current.gamificationProfile.mockExamsCompleted + 1,
            bestMockExamScore = maxOf(current.gamificationProfile.bestMockExamScore, correctTotal)
        )
        val updatedProfile = unlockEligibleExtraBadges(updatedBase)
        viewModelScope.launch {
            gamificationRepository.saveProfile(updatedProfile)
        }

        _uiState.update {
            it.copy(
                phase = GamePhase.MockExamReport,
                mockExamAnswers = answers,
                mockExamElapsedSec = elapsedSec,
                mockExamSummary = summary,
                gamificationProfile = updatedProfile
            )
        }
    }

    fun openStageReview(stageIndex: Int?) {
        _uiState.update { it.copy(reviewModeStageIndex = stageIndex) }
    }

    fun resetSimulation(skipKnowledgeGate: Boolean = false) {
        val freshStages = CloningCurriculum.buildRandomizedStages(random)
        val preservedProfile = _uiState.value.gamificationProfile
        if (skipKnowledgeGate && _uiState.value.knowledgeScore > 0) {
            val preservedKnowledge = _uiState.value.knowledgeScore
            val preservedFirstTry = _uiState.value.firstTryCorrectCount
            val preservedTerms = _uiState.value.activeGateTerms
            _uiState.value = CloningGameUiState(
                phase = GamePhase.StageHub,
                activeGateTerms = preservedTerms,
                activeStages = freshStages,
                knowledgeScore = preservedKnowledge,
                firstTryCorrectCount = preservedFirstTry,
                gamificationProfile = preservedProfile
            )
        } else {
            _uiState.value = CloningGameUiState(
                phase = GamePhase.IntroGate,
                activeStages = freshStages,
                gamificationProfile = preservedProfile,
                selectedHomeTab = 0
            )
        }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory {
            val appContext = context.applicationContext
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return CloningViewModel(
                        engine = CloningEngine(),
                        random = Random.Default,
                        gamificationRepository = DataStoreGamificationRepository(appContext)
                    ) as T
                }
            }
        }
    }
}
