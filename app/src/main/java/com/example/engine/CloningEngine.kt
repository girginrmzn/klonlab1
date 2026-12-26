package com.example.engine

import com.example.data.CloningCurriculum
import com.example.types.CloningOutcomeTier
import com.example.types.CloningStage
import com.example.types.DecisionRecord
import com.example.types.ScoreBreakdown
import com.example.types.SimulationResult
import com.example.types.StageOutcome
import kotlin.random.Random

class CloningEngine(
    private val random: Random = Random.Default
) {

    fun evaluateStage(
        stage: CloningStage,
        stageIndex: Int,
        decisions: List<DecisionRecord>,
        knowledgeScoreRaw: Int
    ): StageOutcome {
        val knowledgeCoefficient = (knowledgeScoreRaw / 500f).coerceIn(0f, 1f)
        val stageChoiceScore = decisions.map { it.selectedOption.choicePoints }
            .average()
            .toFloat()
            .coerceIn(0f, 99f)

        val avgLuckMin = decisions.map { it.selectedOption.luckVarianceMin }.average().toFloat()
        val avgLuckMax = decisions.map { it.selectedOption.luckVarianceMax }.average().toFloat()
        val luckMultiplier = avgLuckMin + random.nextFloat() * (avgLuckMax - avgLuckMin)
        val luckNormalized = (((luckMultiplier - 0.70f) / (1.18f - 0.70f)) * 100f).coerceIn(0f, 99f)

        val viabilitySum = decisions.sumOf { it.selectedOption.viabilityDelta.toDouble() }.toFloat()
        val bottleneckTriggered = decisions.any { it.selectedOption.isBottleneckError }

        // Good knowledge + solid choices buffer against moderate biological bad luck
        val compensationBuffer = if (!bottleneckTriggered && stageChoiceScore >= 80f) {
            knowledgeCoefficient * 0.08f
        } else {
            knowledgeCoefficient * 0.03f
        }

        val bottleneckPenalty = if (bottleneckTriggered) 0.22f else 0f
        val luckImpact = (luckMultiplier - 1.0f) * 0.85f

        val rawSurvival = 0.62f + viabilitySum + luckImpact + compensationBuffer - bottleneckPenalty
        val survivalProbability = if (bottleneckTriggered) {
            rawSurvival.coerceIn(0.12f, 0.64f)
        } else {
            // Biological processes never reach 100% certainty in real life -> max 99%
            rawSurvival.coerceIn(0.20f, 0.99f)
        }

        val survivedStage = survivalProbability >= 0.48f

        val chanceEventSummary = buildChanceNarrative(
            stageIndex = stageIndex,
            luckMultiplier = luckMultiplier,
            bottleneckTriggered = bottleneckTriggered,
            survivalProbability = survivalProbability
        )

        val biologicalFeedback = buildBiologicalFeedback(
            decisions = decisions,
            bottleneckTriggered = bottleneckTriggered,
            survivedStage = survivedStage
        )

        return StageOutcome(
            stageIndex = stageIndex,
            stageTitle = stage.title,
            roleTag = stage.roleTag,
            stageChoiceScore = stageChoiceScore,
            luckMultiplier = luckMultiplier,
            luckScoreNormalized = luckNormalized,
            survivalProbability = survivalProbability,
            survivedStage = survivedStage,
            bottleneckTriggered = bottleneckTriggered,
            chanceEventSummary = chanceEventSummary,
            biologicalFeedback = biologicalFeedback,
            decisions = decisions
        )
    }

    fun computeFinalResult(
        knowledgeScoreRaw: Int,
        stageOutcomes: List<StageOutcome>
    ): SimulationResult {
        val knowledgeCoefficient = (knowledgeScoreRaw / 500f).coerceIn(0f, 1f)
        val knowledgePoints = knowledgeCoefficient * 25f

        val choiceQualityAverage = if (stageOutcomes.isNotEmpty()) {
            stageOutcomes.map { it.stageChoiceScore }.average().toFloat().coerceIn(0f, 99f)
        } else 0f
        val choicePoints = (choiceQualityAverage / 100f) * 55f

        val luckAverageMultiplier = if (stageOutcomes.isNotEmpty()) {
            stageOutcomes.map { it.luckMultiplier }.average().toFloat()
        } else 1f
        val luckPoints = (((luckAverageMultiplier - 0.72f) / (1.16f - 0.72f)) * 16f + 4f)
            .coerceIn(2f, 20f)

        val bottleneckCount = stageOutcomes.count { it.bottleneckTriggered }

        val compensationBonus = if (knowledgeCoefficient >= 0.85f && choiceQualityAverage >= 82f && bottleneckCount == 0) {
            4.5f
        } else if (knowledgeCoefficient >= 0.75f && choiceQualityAverage >= 70f) {
            2.0f
        } else 0f

        // Real-world cloning accuracy is never 100% -> hard ceiling at 99
        val compositeScore = (
            knowledgePoints +
                choicePoints +
                luckPoints +
                compensationBonus -
                (bottleneckCount * 6.5f)
            ).coerceIn(0f, 99f)

        val earlyStages = stageOutcomes.take(3)
        val earlyMinSurvival = earlyStages.minOfOrNull { it.survivalProbability } ?: 0f
        val earlyAvgSurvival = if (earlyStages.isNotEmpty()) {
            earlyStages.map { it.survivalProbability }.average().toFloat()
        } else 0f
        val surrogateOutcome = stageOutcomes.getOrNull(3)

        val outcomeTier = when {
            earlyMinSurvival < 0.42f || earlyAvgSurvival < 0.48f || (compositeScore < 46f && surrogateOutcome?.bottleneckTriggered != true) ->
                CloningOutcomeTier.EARLY_EMBRYONIC_ARREST

            surrogateOutcome == null || surrogateOutcome.survivalProbability < 0.50f ||
                (surrogateOutcome.bottleneckTriggered && compositeScore < 68f) ->
                CloningOutcomeTier.IMPLANTATION_FAILURE

            compositeScore < 72f || bottleneckCount >= 1 || stageOutcomes.any { !it.survivedStage } ->
                CloningOutcomeTier.LATE_GESTATION_COMPLICATION

            else ->
                CloningOutcomeTier.HEALTHY_CLONED_LAMB
        }

        val breakdown = ScoreBreakdown(
            knowledgeScoreRaw = knowledgeScoreRaw,
            knowledgeCoefficient = knowledgeCoefficient,
            knowledgePoints = knowledgePoints,
            choiceQualityAverage = choiceQualityAverage,
            choicePoints = choicePoints,
            luckAverageMultiplier = luckAverageMultiplier,
            luckPoints = luckPoints,
            bottleneckCount = bottleneckCount,
            compensationBonus = compensationBonus,
            compositeScore = compositeScore
        )

        val geneticIdentityNote =
            "Genetik Kimlik Notu: Oluşan embriyo ve kuzu, çekirdek DNA'sı bakımından maksimum %99 oranında B KOYUNUNUN genetik kopyasıdır. " +
                "Gerçek hayatta hiçbir klonlama %100 doğrulukla sonuçlanmaz; çünkü A koyununun yumurta sitoplazmasından gelen az miktardaki mitokondriyal DNA ve çevresel koşullar küçük farklılıklar yaratabilir. C koyunu ise yalnızca embriyonun gelişeceği rahim ortamını sağlar."

        val lessons = buildKeyLessons(stageOutcomes, knowledgeCoefficient, outcomeTier)

        return SimulationResult(
            outcomeTier = outcomeTier,
            breakdown = breakdown,
            stageOutcomes = stageOutcomes,
            geneticIdentityNote = geneticIdentityNote,
            keyLessons = lessons
        )
    }

    private fun buildChanceNarrative(
        stageIndex: Int,
        luckMultiplier: Float,
        bottleneckTriggered: Boolean,
        survivalProbability: Float
    ): String {
        val luckTag = when {
            luckMultiplier >= 1.07f -> "Şans Faktörü Lehte (×${"%.2f".format(luckMultiplier)})"
            luckMultiplier >= 0.94f -> "Biyolojik Koşullar Dengeli (×${"%.2f".format(luckMultiplier)})"
            else -> "Zorlu Biyolojik Koşullar (×${"%.2f".format(luckMultiplier)})"
        }
        val stageContext = when (stageIndex) {
            0 -> if (luckMultiplier >= 1.0f) {
                "Yumurta sitoplazmasının enerji rezervi güçlüydü ve işlem sırasında hücre zarı korundu."
            } else {
                "Mikropipet temasında hafif hücre stresi ve değişken enerji düzeyi gözlendi."
            }
            1 -> if (luckMultiplier >= 1.0f) {
                "Aktarılan vücut hücresi çekirdeği embriyonik duruma sıfırlanmaya yüksek uyum sağladı."
            } else {
                "Çekirdeğin yeniden programlanması sırasında doğal biyolojik dirençle karşılaşıldı."
            }
            2 -> if (luckMultiplier >= 1.0f) {
                "Elektrik uyarısıyla kaynaşma yüksek verimle gerçekleşti ve embriyo bölünmeleri düzenli ilerledi."
            } else {
                "Çok hücreli evreye geçerken erken bölünme yavaşlaması riski görüldü."
            }
            else -> if (luckMultiplier >= 1.0f) {
                "Rahim içi damarlanma ve embriyonun tutunması biyolojik şansın desteğiyle güçlendi."
            } else {
                "Embriyonun rahim duvarına tutunma sürecinde hassasiyet yaşandı."
            }
        }
        val bottleneckWarning = if (bottleneckTriggered) {
            " Kritik adım hatası hayatta kalma ihtimalini %${(survivalProbability * 100).toInt().coerceAtMost(99)} düzeyine çekti."
        } else ""
        return "$luckTag: $stageContext$bottleneckWarning"
    }

    private fun buildBiologicalFeedback(
        decisions: List<DecisionRecord>,
        bottleneckTriggered: Boolean,
        survivedStage: Boolean
    ): String {
        val highlights = decisions.joinToString(" ") { it.selectedOption.consequenceNote }
        return when {
            bottleneckTriggered -> "Dikkat — Kritik Adım Etkisi: $highlights"
            survivedStage -> "Aşama Başarıyla Geçildi: $highlights"
            else -> "Yüksek Risk Oluştu: $highlights"
        }
    }

    private fun buildKeyLessons(
        outcomes: List<StageOutcome>,
        knowledgeCoefficient: Float,
        tier: CloningOutcomeTier
    ): List<String> {
        val list = mutableListOf<String>()
        if (knowledgeCoefficient >= 0.90f) {
            list += "1. Aşama (Bilgi Kapısı) puanın çok yüksek olduğu için laboratuvardaki doğal şans dalgalanmalarına karşı güçlü bir koruma sağladın."
        } else {
            list += "Ara öğrenme kartları temel kavramları pekiştirdi; 5 sorunun tamamını ilk denemede bilmek başarı katsayını yükseltir."
        }

        outcomes.filter { it.bottleneckTriggered }.forEach { failed ->
            list += "${failed.stageTitle} aşamasında kritik biyolojik adım hatası oluştu; doğru seçenekle başarı ihtimali hızla artar."
        }

        if (outcomes.none { it.bottleneckTriggered }) {
            list += "Tüm kritik biyolojik adımları (olgun yumurta, G0 dinlenme evresi, taşıyıcı rahim uyumu) bilimsel doğrulukla geçtin."
        }

        list += "Gerçek biyolojide hiçbir klonlama %100 kesinlik ve birebir aynılık vermez; en yüksek doğruluk düzeyi %99 ile sınırlıdır."

        if (tier != CloningOutcomeTier.HEALTHY_CLONED_LAMB) {
            list += "İpucu: Tam olgun yumurta, G0 dinlenme evresi, dengeli besin ortamı ve döngüsü uyumlu taşıyıcı anne seçimi en yüksek sonucu verir."
        }
        return list
    }

    companion object {
        fun totalStagesCount(): Int = CloningCurriculum.stages.size
        fun totalTermsCount(): Int = CloningCurriculum.criticalTerms.size
    }
}
