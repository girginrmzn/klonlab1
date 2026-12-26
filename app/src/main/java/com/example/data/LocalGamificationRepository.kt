package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.types.GamificationProfile
import com.example.ui.theme.AppThemeId
import com.example.widget.KlonLabWidgetProvider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map

private val Context.klonLabDataStore: DataStore<Preferences> by preferencesDataStore(name = "klonlab_gamification")

interface GamificationRepository {
    val profileFlow: Flow<GamificationProfile>
    suspend fun saveProfile(profile: GamificationProfile)
    suspend fun clearProfile()
}

class DataStoreGamificationRepository(
    context: Context
) : GamificationRepository {

    private val appContext = context.applicationContext

    private object Keys {
        val TOTAL_XP = intPreferencesKey("total_xp")
        val TOTAL_RUNS = intPreferencesKey("total_runs")
        val HEALTHY_BIRTHS = intPreferencesKey("healthy_births")
        val CURRENT_STREAK = intPreferencesKey("current_birth_streak")
        val BEST_STREAK = intPreferencesKey("best_birth_streak")
        val CURRENT_DAILY_STREAK = intPreferencesKey("current_daily_streak")
        val BEST_DAILY_STREAK = intPreferencesKey("best_daily_streak")
        val LAST_ACTIVE_DATE = stringPreferencesKey("last_active_date")
        val PERFECT_GATES = intPreferencesKey("perfect_gate_runs")
        val BOTTLENECK_FREE = intPreferencesKey("bottleneck_free_runs")
        val REMEDIATED_COUNT = intPreferencesKey("remediated_mastery_count")
        val BEST_SCORE = intPreferencesKey("best_composite_score")
        val UNLOCKED_BADGES = stringSetPreferencesKey("unlocked_badge_ids")
        val QUESTION_HISTORY_DATE = stringPreferencesKey("question_history_date")
        val SEEN_QUESTIONS_TODAY = stringPreferencesKey("seen_questions_today")
        val LAST_RUN_QUESTIONS = stringPreferencesKey("last_run_questions")
        val SELECTED_THEME_ID = stringPreferencesKey("selected_theme_id")
        val WATCHED_VIDEOS = stringSetPreferencesKey("watched_video_ids")
        val WEAK_QUESTIONS = stringPreferencesKey("weak_question_ids")
        val MATCHING_WINS = intPreferencesKey("matching_wins")
        val BEST_MATCHING_SCORE = intPreferencesKey("best_matching_score")
        val MOCK_EXAMS_COMPLETED = intPreferencesKey("mock_exams_completed")
        val BEST_MOCK_EXAM_SCORE = intPreferencesKey("best_mock_exam_score")
        val HAS_SEEN_INTRO_VIDEO = booleanPreferencesKey("intro_walkthrough_v2_seen")
        val LIKED_REELS = stringSetPreferencesKey("liked_reel_ids")
        val SAVED_REELS = stringSetPreferencesKey("saved_reel_ids")
    }

    override val profileFlow: Flow<GamificationProfile> = appContext.klonLabDataStore.data.map { prefs ->
        val seenRaw = prefs[Keys.SEEN_QUESTIONS_TODAY].orEmpty()
        val lastRaw = prefs[Keys.LAST_RUN_QUESTIONS].orEmpty()
        val weakRaw = prefs[Keys.WEAK_QUESTIONS].orEmpty()
        GamificationProfile(
            totalXp = prefs[Keys.TOTAL_XP] ?: 0,
            totalRuns = prefs[Keys.TOTAL_RUNS] ?: 0,
            healthyBirthCount = prefs[Keys.HEALTHY_BIRTHS] ?: 0,
            currentBirthStreak = prefs[Keys.CURRENT_STREAK] ?: 0,
            bestBirthStreak = prefs[Keys.BEST_STREAK] ?: 0,
            currentDailyStreak = prefs[Keys.CURRENT_DAILY_STREAK] ?: 0,
            bestDailyStreak = prefs[Keys.BEST_DAILY_STREAK] ?: 0,
            lastActiveDate = prefs[Keys.LAST_ACTIVE_DATE] ?: "",
            perfectGateRuns = prefs[Keys.PERFECT_GATES] ?: 0,
            bottleneckFreeRuns = prefs[Keys.BOTTLENECK_FREE] ?: 0,
            remediatedMasteryCount = prefs[Keys.REMEDIATED_COUNT] ?: 0,
            bestCompositeScore = prefs[Keys.BEST_SCORE] ?: 0,
            unlockedBadgeIds = prefs[Keys.UNLOCKED_BADGES] ?: emptySet(),
            questionHistoryDate = prefs[Keys.QUESTION_HISTORY_DATE] ?: "",
            seenQuestionIdsToday = seenRaw.split(",").filter { it.isNotBlank() },
            lastRunQuestionIds = lastRaw.split(",").filter { it.isNotBlank() },
            selectedThemeId = prefs[Keys.SELECTED_THEME_ID] ?: AppThemeId.KLONLAB_COBALT.name,
            watchedVideoIds = prefs[Keys.WATCHED_VIDEOS] ?: emptySet(),
            weakQuestionIds = weakRaw.split(",").filter { it.isNotBlank() },
            matchingWins = prefs[Keys.MATCHING_WINS] ?: 0,
            bestMatchingScore = prefs[Keys.BEST_MATCHING_SCORE] ?: 0,
            mockExamsCompleted = prefs[Keys.MOCK_EXAMS_COMPLETED] ?: 0,
            bestMockExamScore = prefs[Keys.BEST_MOCK_EXAM_SCORE] ?: 0,
            hasSeenIntroVideo = prefs[Keys.HAS_SEEN_INTRO_VIDEO] ?: false,
            likedReelIds = prefs[Keys.LIKED_REELS] ?: emptySet(),
            savedReelIds = prefs[Keys.SAVED_REELS] ?: emptySet()
        )
    }

    override suspend fun saveProfile(profile: GamificationProfile) {
        appContext.klonLabDataStore.edit { prefs ->
            prefs[Keys.TOTAL_XP] = profile.totalXp
            prefs[Keys.TOTAL_RUNS] = profile.totalRuns
            prefs[Keys.HEALTHY_BIRTHS] = profile.healthyBirthCount
            prefs[Keys.CURRENT_STREAK] = profile.currentBirthStreak
            prefs[Keys.BEST_STREAK] = profile.bestBirthStreak
            prefs[Keys.CURRENT_DAILY_STREAK] = profile.currentDailyStreak
            prefs[Keys.BEST_DAILY_STREAK] = profile.bestDailyStreak
            prefs[Keys.LAST_ACTIVE_DATE] = profile.lastActiveDate
            prefs[Keys.PERFECT_GATES] = profile.perfectGateRuns
            prefs[Keys.BOTTLENECK_FREE] = profile.bottleneckFreeRuns
            prefs[Keys.REMEDIATED_COUNT] = profile.remediatedMasteryCount
            prefs[Keys.BEST_SCORE] = profile.bestCompositeScore
            prefs[Keys.UNLOCKED_BADGES] = profile.unlockedBadgeIds
            prefs[Keys.QUESTION_HISTORY_DATE] = profile.questionHistoryDate
            prefs[Keys.SEEN_QUESTIONS_TODAY] = profile.seenQuestionIdsToday.joinToString(",")
            prefs[Keys.LAST_RUN_QUESTIONS] = profile.lastRunQuestionIds.joinToString(",")
            prefs[Keys.SELECTED_THEME_ID] = profile.selectedThemeId
            prefs[Keys.WATCHED_VIDEOS] = profile.watchedVideoIds
            prefs[Keys.WEAK_QUESTIONS] = profile.weakQuestionIds.joinToString(",")
            prefs[Keys.MATCHING_WINS] = profile.matchingWins
            prefs[Keys.BEST_MATCHING_SCORE] = profile.bestMatchingScore
            prefs[Keys.MOCK_EXAMS_COMPLETED] = profile.mockExamsCompleted
            prefs[Keys.BEST_MOCK_EXAM_SCORE] = profile.bestMockExamScore
            prefs[Keys.HAS_SEEN_INTRO_VIDEO] = profile.hasSeenIntroVideo
            prefs[Keys.LIKED_REELS] = profile.likedReelIds
            prefs[Keys.SAVED_REELS] = profile.savedReelIds
        }
        KlonLabWidgetProvider.syncSnapshotAndUpdate(appContext, profile)
    }

    override suspend fun clearProfile() {
        val currentTheme = appContext.getSharedPreferences("klonlab_widget_snapshot", Context.MODE_PRIVATE)
            .getString("theme_id", AppThemeId.KLONLAB_COBALT.name)
            ?: AppThemeId.KLONLAB_COBALT.name
        appContext.klonLabDataStore.edit { prefs ->
            prefs.clear()
            prefs[Keys.SELECTED_THEME_ID] = currentTheme
        }
        KlonLabWidgetProvider.syncSnapshotAndUpdate(
            appContext,
            GamificationProfile(selectedThemeId = currentTheme)
        )
    }
}

class InMemoryGamificationRepository(
    initial: GamificationProfile = GamificationProfile()
) : GamificationRepository {
    private val state = MutableStateFlow(initial)
    override val profileFlow: Flow<GamificationProfile> = state.asStateFlow()

    override suspend fun saveProfile(profile: GamificationProfile) {
        state.value = profile
    }

    override suspend fun clearProfile() {
        state.value = GamificationProfile(selectedThemeId = state.value.selectedThemeId)
    }
}
