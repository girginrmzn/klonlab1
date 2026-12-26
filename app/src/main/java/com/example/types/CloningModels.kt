package com.example.types

import androidx.annotation.DrawableRes

/**
 * State Machine representing every phase of the SCNT cloning game.
 */
sealed interface GamePhase {
    data object IntroGate : GamePhase
    data class TermQuestion(val termIndex: Int) : GamePhase
    data class TermRemediation(val termIndex: Int) : GamePhase
    data object StageHub : GamePhase
    data class StagePlay(val stageIndex: Int, val stepIndex: Int) : GamePhase
    data class StageResolution(val stageIndex: Int) : GamePhase
    data object GestationWait : GamePhase
    data object FinalReport : GamePhase
    data object SheepMatching : GamePhase
    data class WeakSpotsQuiz(val questionIndex: Int) : GamePhase
    data class MockExamPlay(val questionIndex: Int) : GamePhase
    data object MockExamReport : GamePhase
    data object PocketReels : GamePhase
    data object CloneWorkshop : GamePhase
}

/**
 * Visual diagram keys for custom Canvas cellular microscopy illustrations.
 */
enum class VisualDiagramType {
    CLONING_OVERVIEW,
    DOLLY_MAMMARY,
    DNA_NUCLEUS,
    SOMATIC_VS_GERM,
    ENUCLEATION,
    NUCLEAR_TRANSFER,
    G0_SYNCHRONIZATION,
    ELECTROFUSION_ACTIVATION,
    EMBRYO_DIVISION,
    IDENTICAL_TWINS,
    THERAPEUTIC_VS_REPRODUCTIVE,
    MITOCHONDRIAL_DNA,
    ENVIRONMENT_PHENOTYPE,
    GENETIC_DIVERSITY_RISK,
    CLONING_VS_ENGINEERING,
    ETHICS_CONSERVATION,
    SHEEP_A_OOCYTE,
    SHEEP_B_SOMATIC,
    LAB_CULTURE,
    SHEEP_C_SURROGATE,
    GENETIC_INHERITANCE,
    TERMS_CELL_ANATOMY,
    TERMS_SCNT_TOOLS,
    STAGES_FUSION_TIMELINE,
    STAGES_BIRTH_OUTCOME,
    STAGE_BOXES_WORKFLOW
}

enum class QuestionFormat(val label: String) {
    CONCEPT_DEFINITION("KAVRAM ANALİZİ"),
    TRUE_FALSE("DOĞRU / YANLIŞ"),
    SCENARIO_TROUBLESHOOT("LABORATUVAR SENARYOSU"),
    PROCESS_SEQUENCE("SÜREÇ & MEKANİZMA")
}

enum class QuestionDifficulty(val label: String) {
    EASY("KOLAY"),
    MEDIUM("ORTA"),
    HARD("ZOR"),
    TRUE_FALSE("DOĞRU / YANLIŞ")
}

data class TermOption(
    val id: String,
    val label: String,
    val isCorrect: Boolean,
    val quickFeedback: String
)

data class RemediationCard(
    val title: String,
    val summary: String,
    val schematicPoints: List<String>,
    val analogy: String,
    val diagramType: VisualDiagramType
)

data class BiologyTerm(
    val id: String,
    val title: String,
    val subtitle: String,
    val difficulty: QuestionDifficulty = QuestionDifficulty.EASY,
    val questionFormat: QuestionFormat,
    val question: String,
    val options: List<TermOption>,
    val remediation: RemediationCard,
    val masteryPointsFirstTry: Int = 100,
    val masteryPointsAfterLearning: Int = 65
)

enum class RiskLevel(val label: String) {
    LOW("Düşük Risk"),
    MODERATE("Orta Risk"),
    HIGH("Yüksek Risk")
}

data class StageChoiceOption(
    val id: String,
    val title: String,
    val scientificSummary: String,
    val riskRewardHint: String,
    val riskLevel: RiskLevel,
    val choicePoints: Int,          // 0..100 normalized impact on this decision step
    val viabilityDelta: Float,      // Direct effect on stage survival probability (-0.35f..+0.18f)
    val luckVarianceMin: Float,     // Lower bound of random luck roll for this choice
    val luckVarianceMax: Float,     // Upper bound of random luck roll for this choice
    val isBottleneckError: Boolean = false,
    val consequenceNote: String
)

data class StageDecisionStep(
    val id: String,
    val title: String,
    val prompt: String,
    val isCriticalBottleneck: Boolean,
    val bottleneckLabel: String?,
    val options: List<StageChoiceOption>
)

data class CloningStage(
    val id: String,
    val stageNumber: Int,
    val title: String,
    val roleTag: String,
    val objective: String,
    val chanceFactorExplanation: String,
    val diagramType: VisualDiagramType,
    @DrawableRes val illustrationRes: Int?,
    val steps: List<StageDecisionStep>
)

data class DecisionRecord(
    val stageId: String,
    val stepId: String,
    val stepTitle: String,
    val selectedOption: StageChoiceOption,
    val wasCriticalBottleneck: Boolean
)

data class StageOutcome(
    val stageIndex: Int,
    val stageTitle: String,
    val roleTag: String,
    val stageChoiceScore: Float,       // 0..100
    val luckMultiplier: Float,         // e.g. 0.78..1.18
    val luckScoreNormalized: Float,    // 0..100 representation of luck roll
    val survivalProbability: Float,    // 0.0..1.0 after decision + luck + knowledge buffer
    val survivedStage: Boolean,
    val bottleneckTriggered: Boolean,
    val chanceEventSummary: String,
    val biologicalFeedback: String,
    val decisions: List<DecisionRecord>
)

enum class CloningOutcomeTier(
    val title: String,
    val badge: String,
    val summary: String
) {
    HEALTHY_CLONED_LAMB(
        title = "Başarılı ve Sağlıklı Klon Kuzu Doğumu",
        badge = "TAM BAŞARI • CANLI KLON",
        summary = "Tebrikler! A koyununun çekirdeksiz yumurta hücresi, B koyununun vücut hücresi DNA'sını başarıyla yeniden programladı ve C koyunu sağlıklı bir klon kuzu dünyaya getirdi."
    ),
    LATE_GESTATION_COMPLICATION(
        title = "Geç Gebelik / Doğum Komplikasyonu",
        badge = "KRİTİK EŞİK • KOMPLİKASYON",
        summary = "Embriyo rahme tutundu ve gebelik ilerledi; ancak çekirdeğin yeniden programlanmasındaki veya plasenta gelişimindeki aksaklıklar doğum sürecini zorlaştırdı."
    ),
    IMPLANTATION_FAILURE(
        title = "Rahme Tutunma Başarısızlığı",
        badge = "TUTUNMA BAŞARISIZ • AŞAMA 4",
        summary = "Laboratuvar ortamında embriyo gelişti ancak taşıyıcı C koyununun rahim duvarına tutunma sağlanamadı."
    ),
    EARLY_EMBRYONIC_ARREST(
        title = "Erken Embriyo Gelişimi Durması",
        badge = "GELİŞİM DURDU • AŞAMA 1–3",
        summary = "Çekirdek aktarımı sonrası hücre bölünmeleri erken embriyo aşamasına ulaşamadan durdu."
    )
}

data class ScoreBreakdown(
    val knowledgeScoreRaw: Int,         // 0..500
    val knowledgeCoefficient: Float,    // 0.0..1.0
    val knowledgePoints: Float,         // 0..25
    val choiceQualityAverage: Float,    // 0..99
    val choicePoints: Float,            // 0..55
    val luckAverageMultiplier: Float,   // ~0.78..1.18
    val luckPoints: Float,              // 0..20
    val bottleneckCount: Int,
    val compensationBonus: Float,       // Extra stability from high knowledge + good choices
    val compositeScore: Float           // 0..99
)

data class SimulationResult(
    val outcomeTier: CloningOutcomeTier,
    val breakdown: ScoreBreakdown,
    val stageOutcomes: List<StageOutcome>,
    val geneticIdentityNote: String,
    val keyLessons: List<String>
)

data class CloningGameUiState(
    val phase: GamePhase = GamePhase.IntroGate,
    val activeGateTerms: List<BiologyTerm> = emptyList(),
    val activeStages: List<CloningStage> = emptyList(),
    val knowledgeScore: Int = 0,
    val firstTryCorrectCount: Int = 0,
    val termAttempts: Map<String, Int> = emptyMap(),
    val remediatedTermIds: Set<String> = emptySet(),
    val selectedTermOptionId: String? = null,
    val termWrongNotice: String? = null,
    val currentStageDecisions: Map<String, StageChoiceOption> = emptyMap(),
    val allStageDecisions: Map<Int, List<DecisionRecord>> = emptyMap(),
    val stageOutcomes: List<StageOutcome> = emptyList(),
    val simulationResult: SimulationResult? = null,
    val reviewModeStageIndex: Int? = null,
    val gamificationProfile: GamificationProfile = GamificationProfile(),
    val lastRunReward: RunGamificationReward? = null,
    val isBadgeCabinetOpen: Boolean = false,
    val isThemeDialogOpen: Boolean = false,
    val widgetPinNotice: String? = null,
    val selectedHomeTab: Int = 1,
    val weakSpotTerms: List<BiologyTerm> = emptyList(),
    val weakSpotClearedCount: Int = 0,
    val weakSpotFeedback: String? = null,
    val weakSpotCompleted: Boolean = false,
    val mockExamTerms: List<BiologyTerm> = emptyList(),
    val mockExamAnswers: Map<String, String> = emptyMap(),
    val mockExamElapsedSec: Int = 0,
    val mockExamSummary: MockExamSummary? = null,
    val hasLoadedProfile: Boolean = false,
    val isIntroVideoOpen: Boolean = false
)

data class MockExamTopicResult(
    val topicName: String,
    val correct: Int,
    val total: Int,
    val suggestedVideoId: String
)

data class MockExamSummary(
    val totalQuestions: Int,
    val correctCount: Int,
    val elapsedSeconds: Int,
    val xpEarned: Int,
    val timedOut: Boolean,
    val topicResults: List<MockExamTopicResult>,
    val wrongQuestionIds: List<String>
)
