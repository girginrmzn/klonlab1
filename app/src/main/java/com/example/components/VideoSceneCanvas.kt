package com.example.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.rememberTextMeasurer
import com.example.types.VideoScene
import com.example.types.VideoVisualSceneType
import com.example.ui.theme.CobaltBluePrimary
import com.example.ui.theme.GeneticAmberSecondary
import com.example.ui.theme.InkNavyTextPrimary
import com.example.ui.theme.PaleSkyChamber
import com.example.ui.theme.PureWhiteCard
import com.example.ui.theme.SapphireSuccess
import com.example.ui.theme.SkyAzureTertiary
import com.example.ui.theme.SlateBlueTextSecondary
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun VideoSceneCanvas(
    scene: VideoScene,
    isPlaying: Boolean,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "video_scene_anim")
    val animPhase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "video_anim_phase"
    )
    val kenBurnsScale by transition.animateFloat(
        initialValue = 1.02f,
        targetValue = 1.11f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 9000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "video_ken_burns"
    )

    val phase = if (isPlaying) animPhase else 0.35f
    val measurer = rememberTextMeasurer()

    val palette = VideoCanvasPalette(
        bgTop = PaleSkyChamber,
        bgBottom = PureWhiteCard,
        primary = CobaltBluePrimary,
        secondary = GeneticAmberSecondary,
        accent = SkyAzureTertiary,
        success = SapphireSuccess,
        danger = Color(0xFFDC2626),
        card = PureWhiteCard.copy(alpha = 0.94f),
        ink = InkNavyTextPrimary,
        muted = SlateBlueTextSecondary
    )

    Box(modifier = modifier.fillMaxSize()) {
        if (scene.photoRes != null) {
            Image(
                painter = painterResource(id = scene.photoRes),
                contentDescription = scene.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        val s = if (isPlaying) kenBurnsScale else 1.04f
                        scaleX = s
                        scaleY = s
                    }
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                palette.bgTop.copy(alpha = 0.78f),
                                palette.bgTop.copy(alpha = 0.62f),
                                Color(0xFF0A1628).copy(alpha = 0.68f)
                            )
                        )
                    )
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(palette.bgTop, palette.bgBottom)))
            )
        }

        Canvas(modifier = Modifier.fillMaxSize()) {
            drawVideoSceneContent(scene.sceneType, measurer, phase, palette, hasPhoto = scene.photoRes != null)
        }
    }
}

private fun DrawScope.drawVideoSceneContent(
    sceneType: VideoVisualSceneType,
    measurer: TextMeasurer,
    p: Float,
    pal: VideoCanvasPalette,
    hasPhoto: Boolean
) {
    val w = size.width
    val h = size.height
    val cy = h * 0.46f
    val ink = if (hasPhoto) Color.White else pal.ink
    val cardBg = if (hasPhoto) Color(0xCC0F1E36) else pal.card

    when (sceneType) {
        VideoVisualSceneType.DOLLY_INTRO_1996 -> {
            drawTagPill(measurer, "1996 • İSKOÇYA", Offset(w * 0.5f, h * 0.22f), pal.secondary, Color.White, 12f)
            drawDnaHelixHorizontal(w * 0.12f, w * 0.88f, cy, 24f, p * 2f * PI.toFloat(), pal.accent, pal.secondary)
            drawSheepBadge(
                measurer, Offset(w * 0.5f, h * 0.63f), radius = h * 0.16f,
                woolColor = Color(0xFFF8FAFC), faceColor = Color(0xFFF1F5F9),
                letter = "DOLLY", subtitle = "İlk Yetişkin Hücre Klonu",
                borderColor = pal.primary, textColor = ink
            )
        }

        VideoVisualSceneType.DOLLY_THREE_SHEEP -> {
            val r = (h * 0.135f).coerceAtMost(w * 0.088f)
            drawSheepBadge(measurer, Offset(w * 0.18f, cy), r, Color(0xFFF8FAFC), Color(0xFF1E293B), "A • MUTFAK", "Yumurta", pal.accent, ink)
            drawFlowArrow(Offset(w * 0.29f, cy), Offset(w * 0.39f, cy), pal.accent)
            drawSheepBadge(measurer, Offset(w * 0.50f, cy), r, Color(0xFFF8FAFC), Color(0xFFE2E8F0), "B • TARİF", "Çekirdek DNA", pal.secondary, ink)
            drawFlowArrow(Offset(w * 0.61f, cy), Offset(w * 0.71f, cy), pal.secondary)
            drawSheepBadge(measurer, Offset(w * 0.82f, cy), r, Color(0xFFF8FAFC), Color(0xFF334155), "C • FIRIN", "Taşıyıcı", pal.primary, ink)
            drawTagPill(measurer, "DNA B'DEN  •  YUMURTA A'DAN  •  RAHİM C'DEN", Offset(w * 0.5f, h * 0.79f), pal.primary, Color.White, 10f)
        }

        VideoVisualSceneType.DOLLY_MAMMARY_G0, VideoVisualSceneType.SHEEP_B_PAUSE_G0 -> {
            val cellCenter = Offset(w * 0.35f, cy)
            val rad = h * 0.20f
            drawCellGraphic(cellCenter, rad, pal.secondary, cardBg, pal.secondary.copy(alpha = 0.85f), p, showMitochondria = false)
            drawTagPill(measurer, "2n VÜCUT", Offset(cellCenter.x, cellCenter.y + rad + 22f), pal.secondary, Color.White, 10f)

            // Pause button analogy on right
            val pCenter = Offset(w * 0.72f, cy)
            drawCircle(color = pal.primary.copy(alpha = 0.15f + 0.15f * sin(p * 2f * PI.toFloat())), radius = rad * 0.95f, center = pCenter)
            drawCircle(color = pal.primary, radius = rad * 0.72f, center = pCenter)
            drawRoundRect(Color.White, Offset(pCenter.x - 20f, pCenter.y - 26f), Size(14f, 52f), CornerRadius(6f, 6f))
            drawRoundRect(Color.White, Offset(pCenter.x + 6f, pCenter.y - 26f), Size(14f, 52f), CornerRadius(6f, 6f))
            drawTagPill(measurer, "G0 DURAKLATMA", Offset(pCenter.x, pCenter.y + rad + 22f), pal.primary, Color.White, 10f)
            drawFlowArrow(Offset(cellCenter.x + rad + 14f, cy), Offset(pCenter.x - rad * 0.9f, cy), pal.secondary)
        }

        VideoVisualSceneType.DOLLY_ENUCLEATION_PIPE, VideoVisualSceneType.SHEEP_A_EMPTY_NOTEBOOK -> {
            val eggCenter = Offset(w * 0.44f, cy)
            val eggR = h * 0.22f
            drawCellGraphic(eggCenter, eggR, pal.accent, cardBg, null, p, showMitochondria = true, mitoColor = pal.secondary)
            val extractOffset = p * w * 0.26f
            val pulledCenter = Offset(eggCenter.x + eggR * 0.3f + extractOffset, cy)
            // Micropipette shaft
            drawRoundRect(Color(0xFF94A3B8), Offset(pulledCenter.x + 12f, cy - 9f), Size(w * 0.4f, 18f), CornerRadius(8f, 8f))
            drawCircle(color = pal.danger, radius = eggR * 0.26f, center = pulledCenter)
            drawTagPill(measurer, "ESKİ ÇEKİRDEK ÇIKARILIR", Offset(w * 0.5f, h * 0.80f), pal.danger, Color.White, 10f)
            drawCenteredLabel(measurer, "Sitoplazma + mtDNA kalır", Offset(eggCenter.x, eggCenter.y - eggR - 20f), ink, 10.5f)
        }

        VideoVisualSceneType.DOLLY_FUSION_SPARK, VideoVisualSceneType.LAB_JUMP_START -> {
            val eggCenter = Offset(w * 0.48f, cy)
            val eggR = h * 0.22f
            val glowAlpha = 0.22f + 0.38f * sin(p * 4f * PI.toFloat()).coerceAtLeast(0f)
            drawCircle(pal.secondary.copy(alpha = glowAlpha), eggR * 1.28f, eggCenter)
            drawCellGraphic(eggCenter, eggR, pal.primary, cardBg, pal.secondary, p, mitoColor = pal.accent)
            // Electric lightning bolts
            val bolt = Path().apply {
                moveTo(w * 0.19f, cy - 48f)
                lineTo(w * 0.26f, cy - 6f)
                lineTo(w * 0.21f, cy - 2f)
                lineTo(w * 0.29f, cy + 44f)
            }
            drawPath(bolt, pal.secondary, style = Stroke(width = 8f, cap = StrokeCap.Round, join = StrokeJoin.Round))
            val bolt2 = Path().apply {
                moveTo(w * 0.81f, cy - 48f)
                lineTo(w * 0.74f, cy - 6f)
                lineTo(w * 0.79f, cy - 2f)
                lineTo(w * 0.71f, cy + 44f)
            }
            drawPath(bolt2, pal.secondary, style = Stroke(width = 8f, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawTagPill(measurer, "ELEKTRİK UYARISI = MARŞA BASMAK", Offset(w * 0.5f, h * 0.80f), pal.primary, Color.White, 10f)
        }

        VideoVisualSceneType.DOLLY_FUNNEL_277_1 -> {
            val barData = listOf(
                Triple("277 Deneme", 0.86f, pal.muted),
                Triple("29 Embriyo", 0.44f, pal.accent),
                Triple("1 Kuzu (Dolly)", 0.16f, pal.success)
            )
            barData.forEachIndexed { idx, (label, frac, color) ->
                val y = h * (0.24f + idx * 0.22f)
                val barW = (w * 0.72f) * frac * (0.85f + 0.15f * sin(p * 2f * PI.toFloat() - idx * 0.8f).coerceAtLeast(0f))
                drawRoundRect(
                    color = color,
                    topLeft = Offset(w * 0.5f - barW / 2f, y),
                    size = Size(barW, h * 0.12f),
                    cornerRadius = CornerRadius(14f, 14f)
                )
                drawTagPill(measurer, label, Offset(w * 0.5f, y + h * 0.06f), Color(0xCC0F172A), Color.White, 11f)
            }
            drawCenteredLabel(measurer, "Zorlu eleme: Başarı oranı düşük ama tarihi!", Offset(w * 0.5f, h * 0.84f), ink, 11f)
        }

        VideoVisualSceneType.DOLLY_BIRTH_IDENTITY -> {
            drawSheepBadge(measurer, Offset(w * 0.26f, cy), h * 0.16f, Color(0xFFF8FAFC), Color(0xFFE2E8F0), "B KOYUNU", "DNA Vericisi", pal.secondary, ink)
            drawTagPill(measurer, "%99 AYNI", Offset(w * 0.5f, cy - 18f), pal.success, Color.White, 11f)
            drawFlowArrow(Offset(w * 0.40f, cy + 8f), Offset(w * 0.60f, cy + 8f), pal.success, 6f)
            drawSheepBadge(measurer, Offset(w * 0.74f, cy), h * 0.16f, Color(0xFFF8FAFC), Color(0xFFE2E8F0), "KLON KUZU", "Dolly", pal.primary, ink)
            drawTagPill(measurer, "mtDNA (%1) → A YUMURTASINDAN", Offset(w * 0.5f, h * 0.80f), pal.accent, Color.White, 10f)
        }

        VideoVisualSceneType.DOLLY_TELOMERE_ETHICS -> {
            // Chromosome with shortening glowing telomere caps
            val leftX = w * 0.28f
            val rightX = w * 0.72f
            drawLine(pal.primary, Offset(leftX, cy - 30f), Offset(rightX, cy + 30f), 18f, StrokeCap.Round)
            drawLine(pal.primary, Offset(leftX, cy + 30f), Offset(rightX, cy - 30f), 18f, StrokeCap.Round)
            val capR = 13f + 4f * sin(p * 2f * PI.toFloat())
            drawCircle(pal.secondary, capR, Offset(leftX, cy - 30f))
            drawCircle(pal.secondary, capR, Offset(leftX, cy + 30f))
            drawCircle(pal.secondary, capR, Offset(rightX, cy - 30f))
            drawCircle(pal.secondary, capR, Offset(rightX, cy + 30f))
            drawTagPill(measurer, "TELOMER (KROMOZOM UCU)", Offset(w * 0.5f, h * 0.20f), pal.secondary, Color.White, 10.5f)
            drawTagPill(measurer, "BİLİM + ETİK SORUMLULUK", Offset(w * 0.5f, h * 0.80f), pal.primary, Color.White, 10.5f)
        }

        VideoVisualSceneType.SHEEP_A_KITCHEN -> {
            drawAnalogyCardFrame(Offset(w * 0.16f, h * 0.18f), Size(w * 0.68f, h * 0.54f), cardBg, pal.accent)
            drawCellGraphic(Offset(w * 0.5f, cy), h * 0.18f, pal.accent, pal.bgTop.copy(alpha = 0.65f), null, p, mitoColor = pal.secondary)
            drawTagPill(measurer, "DONANIMLI BOŞ MUTFAK = SİTOPLAZMA", Offset(w * 0.5f, h * 0.80f), pal.accent, Color.White, 10.5f)
        }

        VideoVisualSceneType.SHEEP_A_BATTERY_MTDNA -> {
            val bx = w * 0.30f
            drawAnalogyCardFrame(Offset(bx, h * 0.28f), Size(w * 0.36f, h * 0.34f), cardBg, pal.secondary)
            drawRoundRect(pal.secondary, Offset(bx + w * 0.36f, h * 0.39f), Size(16f, h * 0.12f), CornerRadius(6f, 6f))
            val fillFrac = 0.55f + 0.35f * sin(p * 2f * PI.toFloat()).coerceAtLeast(0f)
            drawRoundRect(pal.success, Offset(bx + 12f, h * 0.28f + 12f), Size((w * 0.36f - 24f) * fillFrac, h * 0.34f - 24f), CornerRadius(12f, 12f))
            drawCenteredLabel(measurer, "mtDNA", Offset(bx + w * 0.18f, h * 0.45f), Color.White, 14f)
            drawTagPill(measurer, "ENERJİ PİLİ = A KOYUNUNDAN GELİR", Offset(w * 0.5f, h * 0.79f), pal.secondary, Color.White, 10.5f)
        }

        VideoVisualSceneType.SHEEP_B_RECIPE_BOOK -> {
            drawAnalogyCardFrame(Offset(w * 0.24f, h * 0.17f), Size(w * 0.52f, h * 0.54f), cardBg, pal.secondary)
            drawLine(pal.secondary, Offset(w * 0.5f, h * 0.17f), Offset(w * 0.5f, h * 0.71f), 4f)
            for (i in 0..3) {
                val y = h * (0.28f + i * 0.09f)
                drawLine(pal.primary.copy(alpha = 0.65f), Offset(w * 0.29f, y), Offset(w * 0.45f, y), 5f, StrokeCap.Round)
                drawLine(pal.accent.copy(alpha = 0.65f), Offset(w * 0.55f, y), Offset(w * 0.71f, y), 5f, StrokeCap.Round)
            }
            drawTagPill(measurer, "ANA TARİF KİTABI = B KOYUNU DNA'SI", Offset(w * 0.5f, h * 0.80f), pal.secondary, Color.White, 10.5f)
        }

        VideoVisualSceneType.SHEEP_B_USB_CODE -> {
            val ux = w * 0.28f
            drawAnalogyCardFrame(Offset(ux, h * 0.28f), Size(w * 0.34f, h * 0.34f), cardBg, pal.primary)
            drawRoundRect(pal.accent, Offset(ux + w * 0.34f, h * 0.34f), Size(w * 0.12f, h * 0.22f), CornerRadius(8f, 8f))
            drawDnaHelixHorizontal(ux + 20f, ux + w * 0.34f - 20f, cy, 18f, p * 2f * PI.toFloat(), pal.primary, pal.secondary)
            drawTagPill(measurer, "TAM DNA DOSYASI (2n) TEK BELLEKTE", Offset(w * 0.5f, h * 0.79f), pal.primary, Color.White, 10.5f)
        }

        VideoVisualSceneType.LAB_SWAP_CHIP -> {
            val eggC = Offset(w * 0.64f, cy)
            drawCellGraphic(eggC, h * 0.21f, pal.accent, cardBg, null, p, mitoColor = pal.secondary)
            val movingX = w * (0.20f + 0.42f * p)
            drawCircle(pal.secondary, h * 0.085f, Offset(movingX, cy))
            drawCenteredLabel(measurer, "B", Offset(movingX, cy), Color.White, 12f)
            drawFlowArrow(Offset(w * 0.30f, cy), Offset(w * 0.48f, cy), pal.secondary)
            drawTagPill(measurer, "YENİ ÇEKİRDEK → BOŞ YUMURTA", Offset(w * 0.5f, h * 0.80f), pal.primary, Color.White, 10.5f)
        }

        VideoVisualSceneType.LAB_CELL_DIVISION -> {
            val stage = ((p * 3f).toInt()).coerceIn(0, 2)
            val rad = h * 0.085f
            val centers = when (stage) {
                0 -> listOf(Offset(w * 0.5f, cy))
                1 -> listOf(Offset(w * 0.42f, cy), Offset(w * 0.58f, cy))
                else -> listOf(
                    Offset(w * 0.42f, cy - rad * 0.9f), Offset(w * 0.58f, cy - rad * 0.9f),
                    Offset(w * 0.42f, cy + rad * 0.9f), Offset(w * 0.58f, cy + rad * 0.9f)
                )
            }
            drawCircle(pal.primary.copy(alpha = 0.22f), h * 0.24f, Offset(w * 0.5f, cy))
            centers.forEach { c ->
                drawCircle(pal.accent, rad, c)
                drawCircle(pal.primary, rad * 0.35f, c)
            }
            val label = when (stage) {
                0 -> "1 HÜCRE"
                1 -> "2 HÜCRE"
                else -> "4 → 8 → BLASTOSİST"
            }
            drawTagPill(measurer, label, Offset(w * 0.5f, h * 0.80f), pal.success, Color.White, 11f)
        }

        VideoVisualSceneType.SHEEP_C_GREENHOUSE -> {
            val house = Path().apply {
                moveTo(w * 0.25f, h * 0.68f)
                lineTo(w * 0.25f, h * 0.36f)
                lineTo(w * 0.50f, h * 0.16f)
                lineTo(w * 0.75f, h * 0.36f)
                lineTo(w * 0.75f, h * 0.68f)
                close()
            }
            drawPath(house, color = pal.success.copy(alpha = 0.16f))
            drawPath(house, color = pal.success, style = Stroke(width = 5f, join = StrokeJoin.Round))
            drawCircle(pal.secondary, h * 0.11f + sin(p * 2f * PI.toFloat()) * 4f, Offset(w * 0.5f, h * 0.48f))
            drawCenteredLabel(measurer, "Embriyo", Offset(w * 0.5f, h * 0.48f), Color.White, 10.5f)
            drawTagPill(measurer, "SICAK SERA = TAŞIYICI ANNE RAHMİ", Offset(w * 0.5f, h * 0.81f), pal.success, Color.White, 10.5f)
        }

        VideoVisualSceneType.SHEEP_C_NO_DNA -> {
            drawSheepBadge(measurer, Offset(w * 0.28f, cy), h * 0.16f, Color(0xFFF8FAFC), Color(0xFF334155), "C ANNE", "Rahim", pal.primary, ink)
            drawTagPill(measurer, "DNA VERMEZ", Offset(w * 0.5f, cy), pal.danger, Color.White, 11f)
            drawSheepBadge(measurer, Offset(w * 0.72f, cy), h * 0.16f, Color(0xFFF8FAFC), Color(0xFFE2E8F0), "YAVRU", "B'ye Benzer", pal.success, ink)
            drawTagPill(measurer, "SAKSI ÇİÇEĞİN TÜRÜNÜ DEĞİŞTİRMEZ", Offset(w * 0.5f, h * 0.80f), pal.secondary, Color.White, 10f)
        }

        VideoVisualSceneType.TERM_PHOTOCOPY -> {
            drawAnalogyCardFrame(Offset(w * 0.18f, h * 0.24f), Size(w * 0.24f, h * 0.42f), cardBg, pal.primary)
            drawCenteredLabel(measurer, "DNA", Offset(w * 0.30f, cy), pal.primary, 13f)
            drawFlowArrow(Offset(w * 0.44f, cy), Offset(w * 0.56f, cy), pal.secondary, 6f)
            drawAnalogyCardFrame(Offset(w * 0.58f, h * 0.24f), Size(w * 0.24f, h * 0.42f), cardBg, pal.success)
            drawCenteredLabel(measurer, "KLON", Offset(w * 0.70f, cy), pal.success, 13f)
            drawTagPill(measurer, "AYNI KALIP = FOTOKOPİ GİBİ KOPYA", Offset(w * 0.5f, h * 0.80f), pal.primary, Color.White, 10.5f)
        }

        VideoVisualSceneType.TERM_DNA_LIBRARY -> {
            drawAnalogyCardFrame(Offset(w * 0.20f, h * 0.20f), Size(w * 0.60f, h * 0.48f), cardBg, pal.primary)
            val cols = listOf(pal.primary, pal.secondary, pal.accent, pal.success)
            cols.forEachIndexed { idx, col ->
                val x = w * (0.28f + idx * 0.12f)
                drawRoundRect(col, Offset(x, h * 0.28f), Size(w * 0.08f, h * 0.32f), CornerRadius(8f, 8f))
            }
            drawTagPill(measurer, "ÇEKİRDEK = KÜTÜPHANE  •  DNA = KİTAPLAR", Offset(w * 0.5f, h * 0.80f), pal.primary, Color.White, 10f)
        }

        VideoVisualSceneType.TERM_TWINS_SPLIT -> {
            val sep = sin(p * PI.toFloat()) * w * 0.14f
            drawCircle(pal.accent, h * 0.16f, Offset(w * 0.5f - sep, cy))
            drawCircle(pal.primary, h * 0.16f, Offset(w * 0.5f + sep, cy))
            drawCenteredLabel(measurer, "DNA", Offset(w * 0.5f - sep, cy), Color.White, 12f)
            drawCenteredLabel(measurer, "DNA", Offset(w * 0.5f + sep, cy), Color.White, 12f)
            drawTagPill(measurer, "TEK ZİGOT → İKİ DOĞAL KLON", Offset(w * 0.5f, h * 0.80f), pal.success, Color.White, 10.5f)
        }

        VideoVisualSceneType.TERM_CAR_VS_SPARE_PARTS -> {
            drawAnalogyCardFrame(Offset(w * 0.08f, h * 0.22f), Size(w * 0.38f, h * 0.46f), cardBg, pal.primary)
            drawCenteredLabel(measurer, "ÜREME AMAÇLI", Offset(w * 0.27f, h * 0.36f), pal.primary, 11f)
            drawCenteredLabel(measurer, "Yeni Birey\n(Tam Araba)", Offset(w * 0.27f, h * 0.52f), ink, 11f, bold = false)

            drawAnalogyCardFrame(Offset(w * 0.54f, h * 0.22f), Size(w * 0.38f, h * 0.46f), cardBg, pal.success)
            drawCenteredLabel(measurer, "TERAPÖTİK", Offset(w * 0.73f, h * 0.36f), pal.success, 11f)
            drawCenteredLabel(measurer, "Kök Hücre / Doku\n(Yedek Parça)", Offset(w * 0.73f, h * 0.52f), ink, 11f, bold = false)
            drawTagPill(measurer, "HEDEF FARKLIDIR", Offset(w * 0.5f, h * 0.80f), pal.secondary, Color.White, 10.5f)
        }

        VideoVisualSceneType.TERM_EDIT_VS_COPY -> {
            drawAnalogyCardFrame(Offset(w * 0.08f, h * 0.22f), Size(w * 0.38f, h * 0.46f), cardBg, pal.accent)
            drawCenteredLabel(measurer, "KLONLAMA", Offset(w * 0.27f, h * 0.36f), pal.accent, 11f)
            drawCenteredLabel(measurer, "CTRL + C\nAynen Kopyala", Offset(w * 0.27f, h * 0.52f), ink, 11f, bold = false)

            drawAnalogyCardFrame(Offset(w * 0.54f, h * 0.22f), Size(w * 0.38f, h * 0.46f), cardBg, pal.secondary)
            drawCenteredLabel(measurer, "GEN MÜHENDİSLİĞİ", Offset(w * 0.73f, h * 0.36f), pal.secondary, 10.5f)
            drawCenteredLabel(measurer, "Düzenle & Ekle\nDNA Değiştir", Offset(w * 0.73f, h * 0.52f), ink, 11f, bold = false)
            drawTagPill(measurer, "KOPYALAMAK ≠ DEĞİŞTİRMEK", Offset(w * 0.5f, h * 0.80f), pal.primary, Color.White, 10.5f)
        }

        VideoVisualSceneType.TERM_ENVIRONMENT_SEEDS -> {
            // Left sunny tall plant, right shady shorter plant
            drawCircle(pal.secondary, 22f, Offset(w * 0.24f, h * 0.26f))
            drawLine(pal.success, Offset(w * 0.28f, h * 0.68f), Offset(w * 0.28f, h * 0.34f), 9f, StrokeCap.Round)
            drawCircle(pal.success, 24f, Offset(w * 0.28f, h * 0.34f))
            drawCenteredLabel(measurer, "Güneşli", Offset(w * 0.28f, h * 0.75f), ink, 10.5f)

            drawLine(pal.muted, Offset(w * 0.72f, h * 0.68f), Offset(w * 0.72f, h * 0.48f), 9f, StrokeCap.Round)
            drawCircle(pal.muted.copy(alpha = 0.7f), 17f, Offset(w * 0.72f, h * 0.48f))
            drawCenteredLabel(measurer, "Gölgeli", Offset(w * 0.72f, h * 0.75f), ink, 10.5f)
            drawTagPill(measurer, "AYNI DNA + FARKLI ORTAM = FARKLI SONUÇ", Offset(w * 0.5f, h * 0.84f), pal.primary, Color.White, 9.5f)
        }
    }
}
