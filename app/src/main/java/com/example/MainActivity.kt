package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.components.AppIntroVideoDialog
import com.example.components.BioluminescentLabBackground
import com.example.components.CloneWorkshopScreen
import com.example.components.FinalReportScreen
import com.example.components.GamificationCabinetDialog
import com.example.components.GestationWaitScreen
import com.example.components.IntroGateScreen
import com.example.components.LabHudBar
import com.example.components.MockExamPlayScreen
import com.example.components.MockExamReportScreen
import com.example.components.PocketReelsScreen
import com.example.components.SheepMatchingGameScreen
import com.example.components.StageHubScreen
import com.example.components.StagePlayScreen
import com.example.components.StageResolutionScreen
import com.example.components.TermQuestionScreen
import com.example.components.TermRemediationScreen
import com.example.components.ThemeAndWidgetDialog
import com.example.components.WeakSpotsQuizScreen
import com.example.data.CloningCurriculum
import com.example.engine.CloningViewModel
import com.example.types.GamePhase
import com.example.ui.theme.AppThemeId
import com.example.ui.theme.KlonLabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT)
        )
        setContent {
            KlonLabApp(
                onThemeDarkChanged = { isDark ->
                    val style = if (isDark) {
                        SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
                    } else {
                        SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT)
                    }
                    enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
                }
            )
        }
    }
}

private fun GamePhase.orderRank(): Int = when (this) {
    is GamePhase.IntroGate -> 0
    is GamePhase.TermQuestion -> 10 + termIndex * 2
    is GamePhase.TermRemediation -> 11 + termIndex * 2
    is GamePhase.StageHub -> 25
    is GamePhase.StagePlay -> 30 + stepIndex
    is GamePhase.StageResolution -> 40
    is GamePhase.GestationWait -> 80
    is GamePhase.FinalReport -> 100
    is GamePhase.SheepMatching -> 5
    is GamePhase.WeakSpotsQuiz -> 6
    is GamePhase.MockExamPlay -> 7
    is GamePhase.MockExamReport -> 8
    is GamePhase.PocketReels -> 4
    is GamePhase.CloneWorkshop -> 9
}

@Composable
fun KlonLabApp(
    viewModel: CloningViewModel = viewModel(factory = CloningViewModel.factory(LocalContext.current)),
    onThemeDarkChanged: (Boolean) -> Unit = {}
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val activeTheme = AppThemeId.fromId(state.gamificationProfile.selectedThemeId)

    LaunchedEffect(activeTheme.isDark) {
        onThemeDarkChanged(activeTheme.isDark)
    }

    BackHandler(
        enabled = state.phase !is GamePhase.IntroGate ||
            state.isBadgeCabinetOpen ||
            state.isThemeDialogOpen ||
            state.isIntroVideoOpen
    ) {
        viewModel.navigateBackInStageOrGate()
    }

    KlonLabTheme(themeId = activeTheme) {
        BioluminescentLabBackground {
            if (state.phase is GamePhase.PocketReels) {
                PocketReelsScreen(
                    likedReelIds = state.gamificationProfile.likedReelIds,
                    savedReelIds = state.gamificationProfile.savedReelIds,
                    watchedVideoIds = state.gamificationProfile.watchedVideoIds,
                    onToggleLike = viewModel::toggleLikeReel,
                    onToggleSave = viewModel::toggleSaveReel,
                    onVideoCompleted = viewModel::markVideoWatched,
                    onBack = { viewModel.navigateBackInStageOrGate() }
                )
            } else {
            Scaffold(
                containerColor = Color.Transparent,
                contentWindowInsets = WindowInsets.safeDrawing
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 640.dp)
                            .padding(horizontal = 16.dp, vertical = 10.dp)
                    ) {
                        val hideHud = state.phase is GamePhase.TermQuestion ||
                            state.phase is GamePhase.SheepMatching ||
                            state.phase is GamePhase.WeakSpotsQuiz ||
                            state.phase is GamePhase.MockExamPlay ||
                            state.phase is GamePhase.CloneWorkshop
                        if (!hideHud) {
                            LabHudBar(
                                state = state,
                                onOpenBadges = { viewModel.openBadgeCabinet(true) },
                                onOpenThemes = { viewModel.openThemeDialog(true) }
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                        }

                        AnimatedContent(
                            targetState = state.phase,
                            transitionSpec = {
                                val forward = targetState.orderRank() >= initialState.orderRank()
                                when {
                                    targetState is GamePhase.TermRemediation -> {
                                        (slideInVertically(
                                            animationSpec = tween(320, easing = FastOutSlowInEasing),
                                            initialOffsetY = { it / 5 }
                                        ) + fadeIn(tween(260))) togetherWith
                                            (scaleOut(targetScale = 0.95f, animationSpec = tween(220)) + fadeOut(tween(180)))
                                    }
                                    targetState is GamePhase.FinalReport -> {
                                        (scaleIn(initialScale = 0.92f, animationSpec = tween(380, easing = FastOutSlowInEasing)) +
                                            fadeIn(tween(320))) togetherWith
                                            (slideOutVertically(targetOffsetY = { -it / 6 }, animationSpec = tween(220)) + fadeOut(tween(180)))
                                    }
                                    forward -> {
                                        (slideInHorizontally(
                                            animationSpec = tween(320, easing = FastOutSlowInEasing),
                                            initialOffsetX = { it / 3 }
                                        ) + scaleIn(initialScale = 0.97f, animationSpec = tween(320)) + fadeIn(tween(260))) togetherWith
                                            (slideOutHorizontally(
                                                animationSpec = tween(260, easing = FastOutSlowInEasing),
                                                targetOffsetX = { -it / 4 }
                                            ) + scaleOut(targetScale = 0.97f, animationSpec = tween(240)) + fadeOut(tween(200)))
                                    }
                                    else -> {
                                        (slideInHorizontally(
                                            animationSpec = tween(300, easing = FastOutSlowInEasing),
                                            initialOffsetX = { -it / 3 }
                                        ) + fadeIn(tween(250))) togetherWith
                                            (slideOutHorizontally(
                                                animationSpec = tween(240, easing = FastOutSlowInEasing),
                                                targetOffsetX = { it / 4 }
                                            ) + fadeOut(tween(180)))
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            label = "game_phase_transition"
                        ) { phase ->
                            when (phase) {
                                is GamePhase.IntroGate -> {
                                    IntroGateScreen(
                                        gamificationProfile = state.gamificationProfile,
                                        selectedHomeTab = state.selectedHomeTab,
                                        onSelectHomeTab = viewModel::selectHomeTab,
                                        onOpenBadges = { viewModel.openBadgeCabinet(true) },
                                        onOpenThemes = { viewModel.openThemeDialog(true) },
                                        onOpenSheepMatching = viewModel::openSheepMatching,
                                        onOpenCloneWorkshop = viewModel::openCloneWorkshop,
                                        onOpenPocketReels = viewModel::openPocketReels,
                                        onOpenIntroVideo = viewModel::openIntroVideo,
                                        onStartWeakSpots = viewModel::startWeakSpotsQuiz,
                                        onStartMockExam = viewModel::startMockExam,
                                        onVideoCompleted = viewModel::markVideoWatched,
                                        onStartGate = viewModel::startGate
                                    )
                                }

                                is GamePhase.TermQuestion -> {
                                    val gateTerms = state.activeGateTerms.ifEmpty { CloningCurriculum.criticalTerms }
                                    val term = gateTerms[phase.termIndex]
                                    TermQuestionScreen(
                                        term = term,
                                        questionNumber = phase.termIndex + 1,
                                        totalQuestions = gateTerms.size,
                                        knowledgeScore = state.knowledgeScore,
                                        selectedOptionId = state.selectedTermOptionId,
                                        wasRemediated = term.id in state.remediatedTermIds,
                                        onSelectOption = viewModel::selectTermOption,
                                        onSubmitAnswer = viewModel::submitTermAnswer,
                                        onBack = { viewModel.navigateBackInStageOrGate() }
                                    )
                                }

                                is GamePhase.TermRemediation -> {
                                    val gateTerms = state.activeGateTerms.ifEmpty { CloningCurriculum.criticalTerms }
                                    val term = gateTerms[phase.termIndex]
                                    TermRemediationScreen(
                                        term = term,
                                        wrongFeedback = state.termWrongNotice,
                                        onRetryTerm = viewModel::retryTermAfterRemediation,
                                        watchedVideoIds = state.gamificationProfile.watchedVideoIds,
                                        onVideoCompleted = viewModel::markVideoWatched
                                    )
                                }

                                is GamePhase.StageHub -> {
                                    val stages = state.activeStages.ifEmpty { CloningCurriculum.stages }
                                    StageHubScreen(
                                        stages = stages,
                                        outcomes = state.stageOutcomes,
                                        onSelectStage = viewModel::openStageFromHub,
                                        onStartGestationWait = viewModel::startGestationWait
                                    )
                                }

                                is GamePhase.StagePlay -> {
                                    val stages = state.activeStages.ifEmpty { CloningCurriculum.stages }
                                    val stage = stages[phase.stageIndex]
                                    val step = stage.steps[phase.stepIndex]
                                    StagePlayScreen(
                                        stage = stage,
                                        stepIndex = phase.stepIndex,
                                        step = step,
                                        selectedOption = state.currentStageDecisions[step.id],
                                        onSelectOption = viewModel::selectStageChoice,
                                        onConfirmStep = viewModel::confirmStageStep,
                                        onBackStep = { viewModel.navigateBackInStageOrGate() }
                                    )
                                }

                                is GamePhase.StageResolution -> {
                                    val stages = state.activeStages.ifEmpty { CloningCurriculum.stages }
                                    val outcome = state.stageOutcomes.find { it.stageIndex == phase.stageIndex }
                                    if (outcome != null) {
                                        StageResolutionScreen(
                                            outcome = outcome,
                                            completedCount = state.stageOutcomes.size,
                                            totalStages = stages.size,
                                            onProceed = viewModel::proceedFromStageResolution
                                        )
                                    }
                                }

                                is GamePhase.GestationWait -> {
                                    GestationWaitScreen(
                                        onWaitComplete = viewModel::completeGestationWait
                                    )
                                }

                                is GamePhase.FinalReport -> {
                                    val result = state.simulationResult
                                    if (result != null) {
                                        FinalReportScreen(
                                            result = result,
                                            gamificationProfile = state.gamificationProfile,
                                            runReward = state.lastRunReward,
                                            reviewStageIndex = state.reviewModeStageIndex,
                                            onOpenBadges = { viewModel.openBadgeCabinet(true) },
                                            onOpenStageReview = viewModel::openStageReview,
                                            onReplayImproveStrategy = { viewModel.resetSimulation(skipKnowledgeGate = true) },
                                            onReplayFromStart = { viewModel.resetSimulation(skipKnowledgeGate = false) }
                                        )
                                    }
                                }

                                is GamePhase.SheepMatching -> {
                                    SheepMatchingGameScreen(
                                        onRoundComplete = viewModel::recordSheepMatchingComplete,
                                        onBack = { viewModel.navigateBackInStageOrGate() }
                                    )
                                }

                                is GamePhase.WeakSpotsQuiz -> {
                                    WeakSpotsQuizScreen(
                                        terms = state.weakSpotTerms,
                                        currentIndex = phase.questionIndex,
                                        clearedCount = state.weakSpotClearedCount,
                                        feedback = state.weakSpotFeedback,
                                        completed = state.weakSpotCompleted,
                                        watchedVideoIds = state.gamificationProfile.watchedVideoIds,
                                        onVideoCompleted = viewModel::markVideoWatched,
                                        onAnswer = viewModel::answerWeakSpotQuestion,
                                        onBack = { viewModel.navigateBackInStageOrGate() }
                                    )
                                }

                                is GamePhase.MockExamPlay -> {
                                    val terms = state.mockExamTerms
                                    val term = terms.getOrNull(phase.questionIndex)
                                    if (term != null) {
                                        MockExamPlayScreen(
                                            term = term,
                                            questionNumber = phase.questionIndex + 1,
                                            totalQuestions = terms.size,
                                            onAnswer = viewModel::answerMockExamQuestion,
                                            onTimeout = viewModel::timeoutMockExam,
                                            onBack = { viewModel.navigateBackInStageOrGate() }
                                        )
                                    }
                                }

                                is GamePhase.MockExamReport -> {
                                    val summary = state.mockExamSummary
                                    if (summary != null) {
                                        MockExamReportScreen(
                                            summary = summary,
                                            watchedVideoIds = state.gamificationProfile.watchedVideoIds,
                                            onVideoCompleted = viewModel::markVideoWatched,
                                            onRetryWeakSpots = viewModel::startWeakSpotsQuiz,
                                            onRetakeExam = viewModel::startMockExam,
                                            onHome = { viewModel.navigateBackInStageOrGate() }
                                        )
                                    }
                                }
                                is GamePhase.PocketReels -> {
                                    // Rendered full-bleed outside Scaffold
                                }
                                is GamePhase.CloneWorkshop -> {
                                    CloneWorkshopScreen(
                                        onAwardXp = viewModel::awardWorkshopXp,
                                        onBack = { viewModel.navigateBackInStageOrGate() },
                                        watchedVideoIds = state.gamificationProfile.watchedVideoIds,
                                        onVideoCompleted = viewModel::markVideoWatched
                                    )
                                }
                            }
                        }
                    }
                }
            }
            }
        }

        if (state.isBadgeCabinetOpen) {
            GamificationCabinetDialog(
                profile = state.gamificationProfile,
                onDismiss = { viewModel.openBadgeCabinet(false) },
                onResetProgress = viewModel::resetLocalGamificationProgress
            )
        }

        if (state.isThemeDialogOpen) {
            ThemeAndWidgetDialog(
                selectedThemeId = state.gamificationProfile.selectedThemeId,
                widgetPinNotice = state.widgetPinNotice,
                onSelectTheme = viewModel::selectTheme,
                onWidgetPinNotice = viewModel::setWidgetPinNotice,
                onDismiss = { viewModel.openThemeDialog(false) }
            )
        }

        if (state.isIntroVideoOpen) {
            AppIntroVideoDialog(
                onFinished = viewModel::dismissIntroVideo,
                onOpenCepBilgi = viewModel::openPocketReels
            )
        }
    }
}
