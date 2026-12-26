package com.example.engine

import com.example.types.CloningOutcomeTier
import com.example.types.GamificationBadge
import com.example.types.GamificationProfile
import com.example.types.ResearcherRank
import com.example.types.RunGamificationReward
import com.example.types.SimulationResult
import com.example.types.WerbachDimension
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/**
 * Implements Werbach & Hunter's Gamification Pyramid (Dynamics -> Mechanics -> Components)
 * locally across cloning simulation runs, including daily streaks and earned-state badges.
 */
object GamificationEngine {

    val ranks: List<ResearcherRank> = listOf(
        ResearcherRank(level = 1, title = "Lab Stajyeri", minXp = 0, nextLevelXp = 200),
        ResearcherRank(level = 2, title = "Hücre Teknisyeni", minXp = 200, nextLevelXp = 450),
        ResearcherRank(level = 3, title = "SCNT Araştırmacısı", minXp = 450, nextLevelXp = 800),
        ResearcherRank(level = 4, title = "Kıdemli Embriyolog", minXp = 800, nextLevelXp = 1250),
        ResearcherRank(level = 5, title = "Baş Genetik Mimarı", minXp = 1250, nextLevelXp = null)
    )

    val badges: List<GamificationBadge> = listOf(
        GamificationBadge(
            id = "badge_first_gate",
            title = "İlk Denemede Bilgi Şampiyonu",
            description = "1. aşamadaki 5 bilgi sorusunu tek seferde hatasız tamamla.",
            xpReward = 60,
            dimension = WerbachDimension.MECHANICS,
            targetCount = 1
        ),
        GamificationBadge(
            id = "badge_micro_learner",
            title = "Öğrenerek Pekiştiren Araştırmacı",
            description = "Yanlış cevaptan sonra öğrenme kartıyla kavramı pekiştir.",
            xpReward = 40,
            dimension = WerbachDimension.DYNAMICS,
            targetCount = 1
        ),
        GamificationBadge(
            id = "badge_zero_bottleneck",
            title = "Hatasız Laboratuvar Lideri",
            description = "Kritik adımlara takılmadan 4 laboratuvar aşamasını tamamla.",
            xpReward = 80,
            dimension = WerbachDimension.MECHANICS,
            targetCount = 1
        ),
        GamificationBadge(
            id = "badge_first_lamb",
            title = "İlk Sağlıklı Klon Üreticisi",
            description = "İlk sağlıklı klon kuzu doğumunu başarıyla gerçekleştir.",
            xpReward = 100,
            dimension = WerbachDimension.COMPONENTS,
            targetCount = 1
        ),
        GamificationBadge(
            id = "badge_streak_two",
            title = "Üst Üste Çifte Klon Başarısı",
            description = "Üst üste 2 turda sağlıklı klon kuzu başarısı elde et.",
            xpReward = 120,
            dimension = WerbachDimension.MECHANICS,
            targetCount = 2
        ),
        GamificationBadge(
            id = "badge_triple_lamb",
            title = "Üç Sağlıklı Klon Mimarı",
            description = "Toplam 3 sağlıklı klon kuzu dünyaya getir.",
            xpReward = 160,
            dimension = WerbachDimension.DYNAMICS,
            targetCount = 3
        ),
        GamificationBadge(
            id = "badge_elite_score",
            title = "Üstün Doğruluk Ustası (88+)",
            description = "Tek bir simülasyon turunda 88+ bileşik puan yakala.",
            xpReward = 140,
            dimension = WerbachDimension.COMPONENTS,
            targetCount = 88
        ),
        GamificationBadge(
            id = "badge_daily_streak_3",
            title = "3 Günlük Kesintisiz Seri Sahibi",
            description = "Üst üste 3 gün klonlama çalışması yaparak serini koru.",
            xpReward = 130,
            dimension = WerbachDimension.DYNAMICS,
            targetCount = 3
        ),
        GamificationBadge(
            id = "badge_veteran_5",
            title = "5 Turluk Kıdemli Bilim İnsanı",
            description = "Toplam 5 klonlama simülasyonu tamamla.",
            xpReward = 150,
            dimension = WerbachDimension.DYNAMICS,
            targetCount = 5
        ),
        GamificationBadge(
            id = "badge_matching_master",
            title = "A/B/C Koyun Eşleştirme Ustası",
            description = "Eşleştirme mini oyununda 8 kavramın tamamını doğru eşleştir.",
            xpReward = 70,
            dimension = WerbachDimension.MECHANICS,
            targetCount = 8
        ),
        GamificationBadge(
            id = "badge_video_scholar",
            title = "14 Video İzleme Şampiyonu",
            description = "KlonLab’daki 14 Türkçe sesli anlatım videosunun tamamını bitir.",
            xpReward = 140,
            dimension = WerbachDimension.DYNAMICS,
            targetCount = 14
        ),
        GamificationBadge(
            id = "badge_exam_star",
            title = "Süreli Deneme Yıldızı (8+)",
            description = "10 soruluk süreli deneme sınavında en az 8 doğru yap.",
            xpReward = 120,
            dimension = WerbachDimension.COMPONENTS,
            targetCount = 8
        )
    )

    fun dateKeysFor(timeMillis: Long = System.currentTimeMillis()): Pair<String, String> {
        val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val cal = Calendar.getInstance()
        cal.time = Date(timeMillis)
        val todayKey = formatter.format(cal.time)
        cal.add(Calendar.DAY_OF_YEAR, -1)
        val yesterdayKey = formatter.format(cal.time)
        return todayKey to yesterdayKey
    }

    fun applyDailyStreak(
        profile: GamificationProfile,
        todayKey: String,
        yesterdayKey: String
    ): GamificationProfile {
        if (todayKey.isBlank()) return profile
        return when (profile.lastActiveDate) {
            todayKey -> {
                val safeCurrent = profile.currentDailyStreak.coerceAtLeast(1)
                profile.copy(
                    currentDailyStreak = safeCurrent,
                    bestDailyStreak = maxOf(profile.bestDailyStreak, safeCurrent)
                )
            }
            yesterdayKey -> {
                val nextStreak = profile.currentDailyStreak.coerceAtLeast(1) + 1
                profile.copy(
                    currentDailyStreak = nextStreak,
                    bestDailyStreak = maxOf(profile.bestDailyStreak, nextStreak),
                    lastActiveDate = todayKey
                )
            }
            else -> {
                profile.copy(
                    currentDailyStreak = 1,
                    bestDailyStreak = maxOf(profile.bestDailyStreak, 1),
                    lastActiveDate = todayKey
                )
            }
        }
    }

    fun rankForXp(xp: Int): ResearcherRank {
        return ranks.lastOrNull { xp >= it.minXp } ?: ranks.first()
    }

    fun rankProgressFraction(xp: Int): Float {
        val rank = rankForXp(xp)
        val nextXp = rank.nextLevelXp ?: return 1f
        val span = (nextXp - rank.minXp).coerceAtLeast(1)
        return ((xp - rank.minXp).toFloat() / span).coerceIn(0f, 1f)
    }

    fun badgeProgress(badge: GamificationBadge, profile: GamificationProfile): Pair<Int, Int> {
        val current = when (badge.id) {
            "badge_first_gate" -> profile.perfectGateRuns.coerceAtMost(1)
            "badge_micro_learner" -> profile.remediatedMasteryCount.coerceAtMost(1)
            "badge_zero_bottleneck" -> profile.bottleneckFreeRuns.coerceAtMost(1)
            "badge_first_lamb" -> profile.healthyBirthCount.coerceAtMost(1)
            "badge_streak_two" -> profile.bestBirthStreak.coerceAtMost(2)
            "badge_triple_lamb" -> profile.healthyBirthCount.coerceAtMost(3)
            "badge_elite_score" -> profile.bestCompositeScore.coerceAtMost(88)
            "badge_daily_streak_3" -> profile.bestDailyStreak.coerceAtMost(3)
            "badge_veteran_5" -> profile.totalRuns.coerceAtMost(5)
            "badge_matching_master" -> profile.bestMatchingScore.coerceAtMost(8)
            "badge_video_scholar" -> profile.watchedVideoIds.size.coerceAtMost(14)
            "badge_exam_star" -> profile.bestMockExamScore.coerceAtMost(8)
            else -> 0
        }
        return current to badge.targetCount
    }

    private fun isBadgeCriteriaMet(badge: GamificationBadge, profile: GamificationProfile): Boolean {
        val (cur, target) = badgeProgress(badge, profile)
        return cur >= target
    }

    fun evaluateRunAndApply(
        currentProfile: GamificationProfile,
        result: SimulationResult,
        firstTryCorrectCount: Int,
        remediatedCount: Int,
        todayKey: String = "",
        yesterdayKey: String = ""
    ): Pair<GamificationProfile, RunGamificationReward> {
        val prevRank = rankForXp(currentProfile.totalXp)
        val isHealthy = result.outcomeTier == CloningOutcomeTier.HEALTHY_CLONED_LAMB
        val isComplication = result.outcomeTier == CloningOutcomeTier.LATE_GESTATION_COMPLICATION

        val gateXp = (result.breakdown.knowledgeScoreRaw / 8).coerceAtLeast(20)
        val labXp = (result.breakdown.compositeScore * 1.1f).toInt().coerceAtLeast(15)
        val birthBonusXp = when {
            isHealthy -> 75
            isComplication -> 30
            else -> 10
        }
        val baseXpEarned = gateXp + labXp + birthBonusXp

        val streakAwareProfile = if (todayKey.isNotBlank()) {
            applyDailyStreak(currentProfile, todayKey, yesterdayKey)
        } else {
            currentProfile
        }

        val newStreak = if (isHealthy) streakAwareProfile.currentBirthStreak + 1 else 0
        val updatedStatsProfile = streakAwareProfile.copy(
            totalRuns = streakAwareProfile.totalRuns + 1,
            healthyBirthCount = streakAwareProfile.healthyBirthCount + if (isHealthy) 1 else 0,
            currentBirthStreak = newStreak,
            bestBirthStreak = maxOf(streakAwareProfile.bestBirthStreak, newStreak),
            perfectGateRuns = streakAwareProfile.perfectGateRuns + if (firstTryCorrectCount >= 5) 1 else 0,
            bottleneckFreeRuns = streakAwareProfile.bottleneckFreeRuns + if (result.breakdown.bottleneckCount == 0) 1 else 0,
            remediatedMasteryCount = streakAwareProfile.remediatedMasteryCount + remediatedCount,
            bestCompositeScore = maxOf(streakAwareProfile.bestCompositeScore, result.breakdown.compositeScore.toInt())
        )

        val newlyUnlocked = badges.filter { badge ->
            badge.id !in currentProfile.unlockedBadgeIds && isBadgeCriteriaMet(badge, updatedStatsProfile)
        }
        val badgeBonusXpEarned = newlyUnlocked.sumOf { it.xpReward }
        val totalXpEarned = baseXpEarned + badgeBonusXpEarned
        val finalProfile = updatedStatsProfile.copy(
            totalXp = streakAwareProfile.totalXp + totalXpEarned,
            unlockedBadgeIds = currentProfile.unlockedBadgeIds + newlyUnlocked.map { it.id }
        )

        val newRank = rankForXp(finalProfile.totalXp)
        val nextGoalHint = computeNextGoalHint(finalProfile, newRank)

        return finalProfile to RunGamificationReward(
            baseXpEarned = baseXpEarned,
            badgeBonusXpEarned = badgeBonusXpEarned,
            totalXpEarned = totalXpEarned,
            newlyUnlockedBadges = newlyUnlocked,
            previousRank = prevRank,
            currentRank = newRank,
            leveledUp = newRank.level > prevRank.level,
            nextGoalHint = nextGoalHint
        )
    }

    fun computeNextGoalHint(profile: GamificationProfile, rank: ResearcherRank): String {
        val nextBadge = badges.firstOrNull { it.id !in profile.unlockedBadgeIds }
        val nextRankXp = rank.nextLevelXp
        return when {
            nextBadge != null -> {
                val (cur, target) = badgeProgress(nextBadge, profile)
                "Sıradaki Rozet: ${nextBadge.title} ($cur/$target)"
            }
            nextRankXp != null -> {
                val remaining = (nextRankXp - profile.totalXp).coerceAtLeast(1)
                "Sonraki Seviye için $remaining Puan kaldı"
            }
            else -> "Tüm rozetler ve en yüksek unvan kazanıldı!"
        }
    }
}
