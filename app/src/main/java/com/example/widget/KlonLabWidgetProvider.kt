package com.example.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Build
import android.widget.RemoteViews
import androidx.compose.ui.graphics.toArgb
import com.example.MainActivity
import com.example.R
import com.example.engine.GamificationEngine
import com.example.types.GamificationProfile
import com.example.ui.theme.AppThemeId
import com.example.ui.theme.paletteForTheme

data class WidgetSnapshot(
    val totalXp: Int = 0,
    val dailyStreak: Int = 0,
    val unlockedBadges: Int = 0,
    val totalBadges: Int = GamificationEngine.badges.size,
    val healthyBirths: Int = 0,
    val bestScore: Int = 0,
    val themeId: String = AppThemeId.KLONLAB_COBALT.name
)

class KlonLabWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        val snapshot = readSnapshot(context)
        appWidgetIds.forEach { widgetId ->
            appWidgetManager.updateAppWidget(widgetId, buildRemoteViews(context, snapshot))
        }
    }

    companion object {
        private const val PREFS_NAME = "klonlab_widget_snapshot"
        private const val KEY_TOTAL_XP = "total_xp"
        private const val KEY_DAILY_STREAK = "daily_streak"
        private const val KEY_UNLOCKED_BADGES = "unlocked_badges"
        private const val KEY_HEALTHY_BIRTHS = "healthy_births"
        private const val KEY_BEST_SCORE = "best_score"
        private const val KEY_THEME_ID = "theme_id"

        fun syncSnapshotAndUpdate(context: Context, profile: GamificationProfile) {
            val appCtx = context.applicationContext
            appCtx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
                .putInt(KEY_TOTAL_XP, profile.totalXp)
                .putInt(KEY_DAILY_STREAK, profile.currentDailyStreak)
                .putInt(KEY_UNLOCKED_BADGES, profile.unlockedBadgeIds.size)
                .putInt(KEY_HEALTHY_BIRTHS, profile.healthyBirthCount)
                .putInt(KEY_BEST_SCORE, profile.bestCompositeScore)
                .putString(KEY_THEME_ID, profile.selectedThemeId)
                .apply()
            updateAllWidgets(appCtx)
        }

        fun readSnapshot(context: Context): WidgetSnapshot {
            val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            return WidgetSnapshot(
                totalXp = prefs.getInt(KEY_TOTAL_XP, 0),
                dailyStreak = prefs.getInt(KEY_DAILY_STREAK, 0),
                unlockedBadges = prefs.getInt(KEY_UNLOCKED_BADGES, 0),
                totalBadges = GamificationEngine.badges.size,
                healthyBirths = prefs.getInt(KEY_HEALTHY_BIRTHS, 0),
                bestScore = prefs.getInt(KEY_BEST_SCORE, 0),
                themeId = prefs.getString(KEY_THEME_ID, AppThemeId.KLONLAB_COBALT.name)
                    ?: AppThemeId.KLONLAB_COBALT.name
            )
        }

        fun updateAllWidgets(context: Context) {
            val appCtx = context.applicationContext
            val manager = AppWidgetManager.getInstance(appCtx) ?: return
            val component = ComponentName(appCtx, KlonLabWidgetProvider::class.java)
            val ids = manager.getAppWidgetIds(component)
            if (ids != null && ids.isNotEmpty()) {
                val snapshot = readSnapshot(appCtx)
                val views = buildRemoteViews(appCtx, snapshot)
                ids.forEach { widgetId ->
                    manager.updateAppWidget(widgetId, views)
                }
            }
        }

        fun buildRemoteViews(context: Context, snapshot: WidgetSnapshot): RemoteViews {
            val palette = paletteForTheme(AppThemeId.fromId(snapshot.themeId))
            val rank = GamificationEngine.rankForXp(snapshot.totalXp)
            val views = RemoteViews(context.packageName, R.layout.widget_klonlab)

            // Dynamic theme surface & tile tints
            views.setInt(R.id.widget_bg_shape, "setColorFilter", palette.cardSurface.toArgb())
            views.setInt(R.id.widget_pill_bg, "setColorFilter", palette.primary.toArgb())
            views.setInt(R.id.widget_tile_streak_bg, "setColorFilter", palette.secondaryContainer.toArgb())
            views.setInt(R.id.widget_tile_badges_bg, "setColorFilter", palette.primaryContainer.toArgb())
            views.setInt(R.id.widget_tile_clones_bg, "setColorFilter", palette.tertiaryContainer.toArgb())
            views.setInt(R.id.widget_tile_score_bg, "setColorFilter", palette.frostSurface.toArgb())

            // Text colors
            views.setTextColor(R.id.widget_brand_title, palette.textPrimary.toArgb())
            views.setTextColor(R.id.widget_rank_subtitle, palette.textSecondary.toArgb())
            views.setTextColor(R.id.widget_points_badge, palette.onPrimary.toArgb())

            views.setTextColor(R.id.widget_streak_label, palette.secondary.toArgb())
            views.setTextColor(R.id.widget_streak_value, palette.textPrimary.toArgb())

            views.setTextColor(R.id.widget_badges_label, palette.primary.toArgb())
            views.setTextColor(R.id.widget_badges_value, palette.textPrimary.toArgb())

            views.setTextColor(R.id.widget_clones_label, palette.tertiary.toArgb())
            views.setTextColor(R.id.widget_clones_value, palette.textPrimary.toArgb())

            views.setTextColor(R.id.widget_score_label, palette.textSecondary.toArgb())
            views.setTextColor(R.id.widget_score_value, palette.primary.toArgb())

            views.setTextColor(R.id.widget_footer_hint, palette.primary.toArgb())

            // Values
            views.setTextViewText(R.id.widget_rank_subtitle, "Sv. ${rank.level} • ${rank.title}")
            views.setTextViewText(R.id.widget_points_badge, "${snapshot.totalXp} Puan")
            views.setTextViewText(R.id.widget_streak_value, "${snapshot.dailyStreak} Gün")
            views.setTextViewText(R.id.widget_badges_value, "${snapshot.unlockedBadges} / ${snapshot.totalBadges}")
            views.setTextViewText(R.id.widget_clones_value, "${snapshot.healthyBirths} Kuzu")
            views.setTextViewText(R.id.widget_score_value, "%${snapshot.bestScore.coerceAtMost(99)}")

            val launchIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val pendingIntent = PendingIntent.getActivity(
                context,
                0,
                launchIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_root, pendingIntent)

            return views
        }

        fun requestPinWidget(context: Context): String {
            return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val manager = AppWidgetManager.getInstance(context)
                if (manager != null && manager.isRequestPinAppWidgetSupported) {
                    val provider = ComponentName(context, KlonLabWidgetProvider::class.java)
                    val requested = manager.requestPinAppWidget(provider, null, null)
                    if (requested) {
                        "Ana ekranına 4x3 KlonLab widget'ı ekleme isteği gönderildi."
                    } else {
                        "Ana ekranına uzun basıp Widget'lar bölümünden \"KlonLab (4x3)\" widget'ını ekleyebilirsin."
                    }
                } else {
                    "Bu başlatıcı otomatik eklemeyi desteklemiyor; ana ekrana uzun basıp Widget'lar menüsünden \"KlonLab\" seçebilirsin."
                }
            } else {
                "Ana ekranına uzun basıp Widget'lar menüsünden \"KlonLab (4x3)\" widget'ını sürükleyip ekleyebilirsin."
            }
        }
    }
}
