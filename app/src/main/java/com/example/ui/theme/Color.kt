package com.example.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

enum class AppThemeId(
    val displayName: String,
    val subtitle: String,
    val isDark: Boolean
) {
    KLONLAB_COBALT(
        displayName = "KlonLab Kobalt",
        subtitle = "Mevcut beyaz ve kobalt mavi laboratuvar teması",
        isDark = false
    ),
    OCEAN_DEPTHS(
        displayName = "Ocean Depths",
        subtitle = "Derin okyanus laciverti, deniz köpüğü ve koyu teal",
        isDark = true
    ),
    BOTANICAL_GARDEN(
        displayName = "Botanical Garden",
        subtitle = "Sıcak krem, orman yeşili ve adaçayı tonları",
        isDark = false
    ),
    TECH_INNOVATION(
        displayName = "Tech Innovation",
        subtitle = "Koyu grafit, elektrik mavi ve neon camgöbeği",
        isDark = true
    ),
    SUNSET_CORAL(
        displayName = "Gün Batımı",
        subtitle = "Sıcak fildişi, mercan kırmızısı ve mürdüm tonları",
        isDark = false
    ),
    ARCTIC_AURORA(
        displayName = "Kutup Işığı",
        subtitle = "Gece laciverti, kuzey ışığı yeşili ve lila",
        isDark = true
    ),
    ROYAL_LAVENDER(
        displayName = "Lavanta Lab",
        subtitle = "Açık sis lavantası, çivit moru ve fuşya vurgular",
        isDark = false
    );

    companion object {
        fun fromId(id: String?): AppThemeId {
            return entries.firstOrNull { it.name == id } ?: KLONLAB_COBALT
        }
    }
}

data class QuizTileTone(
    val accent: Color,
    val container: Color,
    val border: Color
)

data class KlonLabPalette(
    val id: AppThemeId,
    val isDark: Boolean,
    val background: Color,
    val frostSurface: Color,
    val cardSurface: Color,
    val chamber: Color,
    val border: Color,
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val secondary: Color,
    val secondaryContainer: Color,
    val onSecondary: Color,
    val tertiary: Color,
    val tertiaryContainer: Color,
    val success: Color,
    val alert: Color,
    val alertContainer: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val scrimDark: Color,
    val quizTileTones: List<QuizTileTone>
)

val KlonLabCobaltPalette = KlonLabPalette(
    id = AppThemeId.KLONLAB_COBALT,
    isDark = false,
    background = Color(0xFFF8FBFF),
    frostSurface = Color(0xFFF0F5FD),
    cardSurface = Color(0xFFFFFFFF),
    chamber = Color(0xFFE7F0FD),
    border = Color(0xFFC9DDF5),
    primary = Color(0xFF1A56DB),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDBEAFE),
    secondary = Color(0xFFD97706),
    secondaryContainer = Color(0xFFFEF3C7),
    onSecondary = Color(0xFFFFFFFF),
    tertiary = Color(0xFF0284C7),
    tertiaryContainer = Color(0xFFE0F2FE),
    success = Color(0xFF2563EB),
    alert = Color(0xFFDC2626),
    alertContainer = Color(0xFFFEE2E2),
    textPrimary = Color(0xFF0F1D36),
    textSecondary = Color(0xFF475E7B),
    scrimDark = Color(0xFF0A192F),
    quizTileTones = listOf(
        QuizTileTone(accent = Color(0xFF1D4ED8), container = Color(0xFFEAF1FE), border = Color(0xFF93B8F7)),
        QuizTileTone(accent = Color(0xFFC26800), container = Color(0xFFFEF3DC), border = Color(0xFFF0C16F)),
        QuizTileTone(accent = Color(0xFF6D28D9), container = Color(0xFFF2EBFE), border = Color(0xFFC3A3F5)),
        QuizTileTone(accent = Color(0xFF0F766E), container = Color(0xFFE6F6F4), border = Color(0xFF7CCAC2))
    )
)

val OceanDepthsPalette = KlonLabPalette(
    id = AppThemeId.OCEAN_DEPTHS,
    isDark = true,
    background = Color(0xFF1A2332),
    frostSurface = Color(0xFF1F2B3D),
    cardSurface = Color(0xFF243247),
    chamber = Color(0xFF2A3B54),
    border = Color(0xFF39506E),
    primary = Color(0xFF44B5B5),
    onPrimary = Color(0xFF0E1B24),
    primaryContainer = Color(0xFF1E4352),
    secondary = Color(0xFFA8DADC),
    secondaryContainer = Color(0xFF25424D),
    onSecondary = Color(0xFF0F1E2A),
    tertiary = Color(0xFF5AD2CC),
    tertiaryContainer = Color(0xFF1E3C49),
    success = Color(0xFF4CC9B8),
    alert = Color(0xFFF87171),
    alertContainer = Color(0xFF452028),
    textPrimary = Color(0xFFF1FAEE),
    textSecondary = Color(0xFFB5C7D3),
    scrimDark = Color(0xFF0C141F),
    quizTileTones = listOf(
        QuizTileTone(accent = Color(0xFF38C6C6), container = Color(0xFF17373F), border = Color(0xFF2D8C8F)),
        QuizTileTone(accent = Color(0xFFF4A261), container = Color(0xFF3A2B26), border = Color(0xFFA96D3E)),
        QuizTileTone(accent = Color(0xFF9A9BFF), container = Color(0xFF272A47), border = Color(0xFF6567B8)),
        QuizTileTone(accent = Color(0xFF8CE0A8), container = Color(0xFF1D3730), border = Color(0xFF4D9A6A))
    )
)

val BotanicalGardenPalette = KlonLabPalette(
    id = AppThemeId.BOTANICAL_GARDEN,
    isDark = false,
    background = Color(0xFFF9F7F2),
    frostSurface = Color(0xFFF2EFE7),
    cardSurface = Color(0xFFFFFFFF),
    chamber = Color(0xFFE9E4D8),
    border = Color(0xFFD5CEBE),
    primary = Color(0xFF2D4A3E),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDCE8E1),
    secondary = Color(0xFFC26145),
    secondaryContainer = Color(0xFFF8E3DB),
    onSecondary = Color(0xFFFFFFFF),
    tertiary = Color(0xFF5B7D55),
    tertiaryContainer = Color(0xFFE3ECE0),
    success = Color(0xFF2E6F51),
    alert = Color(0xFFC53030),
    alertContainer = Color(0xFFFEE2E2),
    textPrimary = Color(0xFF1D2D25),
    textSecondary = Color(0xFF506359),
    scrimDark = Color(0xFF16241D),
    quizTileTones = listOf(
        QuizTileTone(accent = Color(0xFF1E5A45), container = Color(0xFFE3F0EA), border = Color(0xFF86B8A3)),
        QuizTileTone(accent = Color(0xFFB84A32), container = Color(0xFFFCEAE5), border = Color(0xFFE19C8C)),
        QuizTileTone(accent = Color(0xFF7A3E65), container = Color(0xFFF6EAF2), border = Color(0xFFC995B6)),
        QuizTileTone(accent = Color(0xFF9C6B10), container = Color(0xFFFBF1DC), border = Color(0xFFDCC07C))
    )
)

val TechInnovationPalette = KlonLabPalette(
    id = AppThemeId.TECH_INNOVATION,
    isDark = true,
    background = Color(0xFF1E1E1E),
    frostSurface = Color(0xFF24262B),
    cardSurface = Color(0xFF2A2D34),
    chamber = Color(0xFF323742),
    border = Color(0xFF424A59),
    primary = Color(0xFF3D8BFF),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF18345E),
    secondary = Color(0xFF00E5FF),
    secondaryContainer = Color(0xFF113947),
    onSecondary = Color(0xFF0A141A),
    tertiary = Color(0xFF69A7FF),
    tertiaryContainer = Color(0xFF1D3252),
    success = Color(0xFF00E5FF),
    alert = Color(0xFFFF5A5A),
    alertContainer = Color(0xFF471E22),
    textPrimary = Color(0xFFFFFFFF),
    textSecondary = Color(0xFFB8C2D4),
    scrimDark = Color(0xFF111317),
    quizTileTones = listOf(
        QuizTileTone(accent = Color(0xFF4A90FF), container = Color(0xFF182C4A), border = Color(0xFF3568B8)),
        QuizTileTone(accent = Color(0xFF00E5FF), container = Color(0xFF10343E), border = Color(0xFF0A9DB0)),
        QuizTileTone(accent = Color(0xFFB388FF), container = Color(0xFF2B2042), border = Color(0xFF7D5AB8)),
        QuizTileTone(accent = Color(0xFFFFB74D), container = Color(0xFF382A16), border = Color(0xFFB87D28))
    )
)

val SunsetCoralPalette = KlonLabPalette(
    id = AppThemeId.SUNSET_CORAL,
    isDark = false,
    background = Color(0xFFFFF8F3),
    frostSurface = Color(0xFFFDEEE5),
    cardSurface = Color(0xFFFFFFFF),
    chamber = Color(0xFFFCE3D4),
    border = Color(0xFFEDCBB7),
    primary = Color(0xFFC84B31),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFCE1DA),
    secondary = Color(0xFF6B2D5C),
    secondaryContainer = Color(0xFFF4E2EE),
    onSecondary = Color(0xFFFFFFFF),
    tertiary = Color(0xFFD97706),
    tertiaryContainer = Color(0xFFFEF0D6),
    success = Color(0xFF0E7490),
    alert = Color(0xFFB91C1C),
    alertContainer = Color(0xFFFEE2E2),
    textPrimary = Color(0xFF2D1914),
    textSecondary = Color(0xFF6E4E45),
    scrimDark = Color(0xFF1F100C),
    quizTileTones = listOf(
        QuizTileTone(accent = Color(0xFFC84B31), container = Color(0xFFFCE8E3), border = Color(0xFFE69F90)),
        QuizTileTone(accent = Color(0xFF7B2D7A), container = Color(0xFFF5E6F5), border = Color(0xFFCFA0CE)),
        QuizTileTone(accent = Color(0xFF0E7490), container = Color(0xFFE3F4F8), border = Color(0xFF7EC1D1)),
        QuizTileTone(accent = Color(0xFFB45309), container = Color(0xFFFEF1D8), border = Color(0xFFE7BA6B))
    )
)

val ArcticAuroraPalette = KlonLabPalette(
    id = AppThemeId.ARCTIC_AURORA,
    isDark = true,
    background = Color(0xFF0F172A),
    frostSurface = Color(0xFF162038),
    cardSurface = Color(0xFF1C2944),
    chamber = Color(0xFF233354),
    border = Color(0xFF334970),
    primary = Color(0xFF2DD4BF),
    onPrimary = Color(0xFF062522),
    primaryContainer = Color(0xFF123B3F),
    secondary = Color(0xFFA78BFA),
    secondaryContainer = Color(0xFF2A244A),
    onSecondary = Color(0xFF160F2E),
    tertiary = Color(0xFF38BDF8),
    tertiaryContainer = Color(0xFF13334B),
    success = Color(0xFF34D399),
    alert = Color(0xFFFB7185),
    alertContainer = Color(0xFF471F2C),
    textPrimary = Color(0xFFF1F5F9),
    textSecondary = Color(0xFFAEBDD1),
    scrimDark = Color(0xFF070B14),
    quizTileTones = listOf(
        QuizTileTone(accent = Color(0xFF34D399), container = Color(0xFF133834), border = Color(0xFF2C9C79)),
        QuizTileTone(accent = Color(0xFFA78BFA), container = Color(0xFF292148), border = Color(0xFF7B61C4)),
        QuizTileTone(accent = Color(0xFF38BDF8), container = Color(0xFF123047), border = Color(0xFF2B8FC0)),
        QuizTileTone(accent = Color(0xFFFB7185), container = Color(0xFF411F2E), border = Color(0xFFBF4F65))
    )
)

val RoyalLavenderPalette = KlonLabPalette(
    id = AppThemeId.ROYAL_LAVENDER,
    isDark = false,
    background = Color(0xFFF7F5FC),
    frostSurface = Color(0xFFEEEAF7),
    cardSurface = Color(0xFFFFFFFF),
    chamber = Color(0xFFE4DEF4),
    border = Color(0xFFCFC6E8),
    primary = Color(0xFF4F46E5),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE5E4FC),
    secondary = Color(0xFFBE185D),
    secondaryContainer = Color(0xFFFCE2EE),
    onSecondary = Color(0xFFFFFFFF),
    tertiary = Color(0xFF0D9488),
    tertiaryContainer = Color(0xFFDEF5F2),
    success = Color(0xFF0F766E),
    alert = Color(0xFFDC2626),
    alertContainer = Color(0xFFFEE2E2),
    textPrimary = Color(0xFF1E1938),
    textSecondary = Color(0xFF564F78),
    scrimDark = Color(0xFF120E24),
    quizTileTones = listOf(
        QuizTileTone(accent = Color(0xFF4F46E5), container = Color(0xFFECEBFE), border = Color(0xFFA4A0F3)),
        QuizTileTone(accent = Color(0xFFBE185D), container = Color(0xFFFCE7F1), border = Color(0xFFE397BA)),
        QuizTileTone(accent = Color(0xFF0F766E), container = Color(0xFFE2F5F2), border = Color(0xFF7BC8BE)),
        QuizTileTone(accent = Color(0xFFB45309), container = Color(0xFFFEF2DA), border = Color(0xFFE6BB6F))
    )
)

fun paletteForTheme(themeId: AppThemeId): KlonLabPalette = when (themeId) {
    AppThemeId.KLONLAB_COBALT -> KlonLabCobaltPalette
    AppThemeId.OCEAN_DEPTHS -> OceanDepthsPalette
    AppThemeId.BOTANICAL_GARDEN -> BotanicalGardenPalette
    AppThemeId.TECH_INNOVATION -> TechInnovationPalette
    AppThemeId.SUNSET_CORAL -> SunsetCoralPalette
    AppThemeId.ARCTIC_AURORA -> ArcticAuroraPalette
    AppThemeId.ROYAL_LAVENDER -> RoyalLavenderPalette
}

val LocalKlonLabPalette = staticCompositionLocalOf { KlonLabCobaltPalette }

val LabWhiteBackground: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.background

val LabFrostSurface: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.frostSurface

val PureWhiteCard: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.cardSurface

val PaleSkyChamber: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.chamber

val IceBlueBorder: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.border

val CobaltBluePrimary: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.primary

val OnCobaltBlue: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.onPrimary

val CobaltBlueContainer: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.primaryContainer

val GeneticAmberSecondary: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.secondary

val GeneticAmberContainer: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.secondaryContainer

val OnGeneticAmber: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.onSecondary

val SkyAzureTertiary: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.tertiary

val SkyAzureContainer: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.tertiaryContainer

val SapphireSuccess: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.success

val BioAlertCrimson: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.alert

val BioAlertContainer: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.alertContainer

val InkNavyTextPrimary: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.textPrimary

val SlateBlueTextSecondary: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.textSecondary

val ImageScrimDark: Color
    @Composable @ReadOnlyComposable get() = LocalKlonLabPalette.current.scrimDark
