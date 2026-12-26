package com.example.types

enum class WerbachDimension(val label: String) {
    DYNAMICS("Dinamik • İlerleme"),
    MECHANICS("Mekanik • Başarı"),
    COMPONENTS("Bileşen • Rozet")
}

data class GamificationBadge(
    val id: String,
    val title: String,
    val description: String,
    val xpReward: Int,
    val dimension: WerbachDimension,
    val targetCount: Int
)

data class ResearcherRank(
    val level: Int,
    val title: String,
    val minXp: Int,
    val nextLevelXp: Int?
)

data class GamificationProfile(
    val totalXp: Int = 0,
    val totalRuns: Int = 0,
    val healthyBirthCount: Int = 0,
    val currentBirthStreak: Int = 0,
    val bestBirthStreak: Int = 0,
    val currentDailyStreak: Int = 0,
    val bestDailyStreak: Int = 0,
    val lastActiveDate: String = "",
    val perfectGateRuns: Int = 0,
    val bottleneckFreeRuns: Int = 0,
    val remediatedMasteryCount: Int = 0,
    val bestCompositeScore: Int = 0,
    val unlockedBadgeIds: Set<String> = emptySet(),
    val questionHistoryDate: String = "",
    val seenQuestionIdsToday: List<String> = emptyList(),
    val lastRunQuestionIds: List<String> = emptyList(),
    val selectedThemeId: String = "KLONLAB_COBALT",
    val watchedVideoIds: Set<String> = emptySet(),
    val weakQuestionIds: List<String> = emptyList(),
    val matchingWins: Int = 0,
    val bestMatchingScore: Int = 0,
    val mockExamsCompleted: Int = 0,
    val bestMockExamScore: Int = 0,
    val hasSeenIntroVideo: Boolean = false,
    val likedReelIds: Set<String> = emptySet(),
    val savedReelIds: Set<String> = emptySet()
)

data class RunGamificationReward(
    val baseXpEarned: Int,
    val badgeBonusXpEarned: Int,
    val totalXpEarned: Int,
    val newlyUnlockedBadges: List<GamificationBadge>,
    val previousRank: ResearcherRank,
    val currentRank: ResearcherRank,
    val leveledUp: Boolean,
    val nextGoalHint: String
)
