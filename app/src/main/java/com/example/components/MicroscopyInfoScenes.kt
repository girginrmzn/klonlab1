package com.example.components

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import com.example.ui.theme.KlonLabPalette
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

internal fun DrawScope.drawTermsCellAnatomyScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cy = size.height * 0.45f
    val col1 = size.width * 0.20f
    val col2 = size.width * 0.52f
    val col3 = size.width * 0.82f

    // Column dividers
    drawLine(p.border.copy(alpha = 0.6f), Offset(size.width * 0.36f, 16f), Offset(size.width * 0.36f, size.height - 16f), 1.5f)
    drawLine(p.border.copy(alpha = 0.6f), Offset(size.width * 0.68f, 16f), Offset(size.width * 0.68f, size.height - 16f), 1.5f)

    // Zone 1: Cell + Nucleus + DNA helix
    val r1 = size.minDimension * 0.23f
    drawCircle(p.tertiaryContainer, r1, Offset(col1, cy))
    drawCircle(p.primary, r1, Offset(col1, cy), style = Stroke(3f))
    drawCircle(p.secondaryContainer, r1 * 0.52f + sin(pulse * PI.toFloat() * 2f) * 2f, Offset(col1, cy))
    drawCircle(p.secondary, r1 * 0.52f, Offset(col1, cy), style = Stroke(2.2f))
    drawDnaHelix(Offset(col1, cy - 12f), 24f, 13f, p.primary, p.secondary, p.border, pulse * 6.28f)
    drawDiagramPill(measurer, "Çekirdek & DNA", Offset(col1, size.height * 0.83f), p.secondaryContainer, p.secondary, p.textPrimary, 9.5f)

    // Zone 2: Somatic Cell (2n chromosome pairs)
    val r2 = size.minDimension * 0.21f
    drawCircle(p.primaryContainer, r2, Offset(col2, cy))
    drawCircle(p.primary, r2, Offset(col2, cy), style = Stroke(3f))
    drawLine(p.primary, Offset(col2 - 9f, cy - 12f), Offset(col2 - 9f, cy + 12f), 4.5f, StrokeCap.Round)
    drawLine(p.primary, Offset(col2 - 2f, cy - 12f), Offset(col2 - 2f, cy + 12f), 4.5f, StrokeCap.Round)
    drawLine(p.secondary, Offset(col2 + 6f, cy - 10f), Offset(col2 + 6f, cy + 10f), 4.5f, StrokeCap.Round)
    drawLine(p.secondary, Offset(col2 + 13f, cy - 10f), Offset(col2 + 13f, cy + 10f), 4.5f, StrokeCap.Round)
    drawDiagramPill(measurer, "Somatik (2n)", Offset(col2, size.height * 0.83f), p.primaryContainer, p.primary, p.textPrimary, 9.5f)

    // Zone 3: Egg Cell (n single chromosome)
    val r3 = size.minDimension * 0.21f
    drawCircle(p.tertiaryContainer, r3, Offset(col3, cy))
    drawCircle(p.tertiary, r3, Offset(col3, cy), style = Stroke(3f))
    val bob = sin(pulse * PI.toFloat() * 2f) * 2.5f
    drawLine(p.tertiary, Offset(col3 - 4f, cy - 11f + bob), Offset(col3 - 4f, cy + 11f + bob), 5f, StrokeCap.Round)
    drawLine(p.secondary, Offset(col3 + 6f, cy - 9f + bob), Offset(col3 + 6f, cy + 9f + bob), 5f, StrokeCap.Round)
    drawDiagramPill(measurer, "Üreme (n)", Offset(col3, size.height * 0.83f), p.tertiaryContainer, p.tertiary, p.textPrimary, 9.5f)
}

internal fun DrawScope.drawTermsScntToolsScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cy = size.height * 0.44f
    val col1 = size.width * 0.19f
    val col2 = size.width * 0.50f
    val col3 = size.width * 0.81f

    drawLine(p.border.copy(alpha = 0.6f), Offset(size.width * 0.34f, 16f), Offset(size.width * 0.34f, size.height - 16f), 1.5f)
    drawLine(p.border.copy(alpha = 0.6f), Offset(size.width * 0.66f, 16f), Offset(size.width * 0.66f, size.height - 16f), 1.5f)

    // 1. Enucleation mini animation
    val r = size.minDimension * 0.18f
    drawCircle(p.tertiaryContainer, r, Offset(col1 + 10f, cy))
    drawCircle(p.primary, r, Offset(col1 + 10f, cy), style = Stroke(2.5f))
    drawLine(p.textPrimary, Offset(col1 - 36f, cy), Offset(col1 + 4f, cy), 3.5f, StrokeCap.Round)
    val pullX = (col1 + 4f) - pulse * 26f
    drawCircle(p.alert, 7.5f, Offset(pullX, cy))
    drawDiagramPill(measurer, "Enükleasyon", Offset(col1, size.height * 0.83f), p.cardSurface, p.alert, p.alert, 9.5f)

    // 2. G0 Resting Pause Ring
    val ringR = size.minDimension * 0.18f
    drawCircle(p.border, ringR, Offset(col2, cy), style = Stroke(6f))
    drawArc(
        color = p.secondary,
        startAngle = -90f,
        sweepAngle = 220f,
        useCenter = false,
        topLeft = Offset(col2 - ringR, cy - ringR),
        size = Size(ringR * 2, ringR * 2),
        style = Stroke(6f, cap = StrokeCap.Round)
    )
    drawCircle(p.secondary, 10f + sin(pulse * PI.toFloat() * 2f) * 2f, Offset(col2, cy))
    drawDiagramPill(measurer, "G0 Dinlenme", Offset(col2, size.height * 0.83f), p.secondaryContainer, p.secondary, p.textPrimary, 9.5f)

    // 3. Surrogate Uterus Arc
    val path = Path().apply {
        moveTo(col3 - 26f, cy + 12f)
        quadraticTo(col3, cy - 28f, col3 + 26f, cy + 12f)
    }
    drawPath(path, p.alert.copy(alpha = 0.25f), style = Stroke(11f, cap = StrokeCap.Round))
    drawPath(path, p.primary, style = Stroke(2.5f, cap = StrokeCap.Round))
    drawCircle(p.secondary, 7f, Offset(col3, cy + 2f - pulse * 8f))
    drawDiagramPill(measurer, "Taşıyıcı Rahim", Offset(col3, size.height * 0.83f), p.primaryContainer, p.primary, p.textPrimary, 9.5f)
}

internal fun DrawScope.drawStageFusionTimelineScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val stepY = size.height * 0.45f
    val x1 = size.width * 0.18f
    val x2 = size.width * 0.50f
    val x3 = size.width * 0.82f

    // Highlight active phase smoothly (0 -> 1 -> 2)
    val activeIdx = (pulse * 3f).toInt().coerceIn(0, 2)

    // Phase 1: Transfer (B nucleus -> empty A egg)
    val r1 = size.minDimension * 0.17f
    drawCircle(p.tertiaryContainer, r1, Offset(x1 + 10f, stepY))
    drawCircle(p.tertiary, r1, Offset(x1 + 10f, stepY), style = Stroke(if (activeIdx == 0) 3.5f else 2f))
    val movingX = (x1 - 24f) + pulse * 30f
    drawCircle(p.secondary, 8f, Offset(movingX, stepY))
    drawDiagramPill(measurer, "1. Aktarım", Offset(x1, size.height * 0.84f), if (activeIdx == 0) p.secondaryContainer else p.cardSurface, p.secondary, p.textPrimary, 9.5f)

    drawArrowLine(Offset(x1 + r1 + 14f, stepY), Offset(x2 - r1 - 14f, stepY), p.primary, 2.5f)

    // Phase 2: Electrofusion pulse
    val zapR = size.minDimension * 0.18f
    drawCircle(p.primaryContainer, zapR, Offset(x2, stepY))
    drawCircle(p.primary, zapR, Offset(x2, stepY), style = Stroke(if (activeIdx == 1) 4f else 2f))
    val wave = 0.6f + 0.5f * sin(pulse * PI.toFloat() * 4f)
    drawCircle(p.secondary.copy(alpha = 0.45f), zapR * (0.95f + wave * 0.25f), Offset(x2, stepY), style = Stroke(2f))
    drawCircle(p.secondary, 9f, Offset(x2, stepY))
    drawDiagramPill(measurer, "2. Elektrik", Offset(x2, size.height * 0.84f), if (activeIdx == 1) p.primaryContainer else p.cardSurface, p.primary, p.textPrimary, 9.5f)

    drawArrowLine(Offset(x2 + r1 + 14f, stepY), Offset(x3 - r1 - 14f, stepY), p.secondary, 2.5f)

    // Phase 3: Mitotic embryo cluster
    val clusterR = size.minDimension * 0.19f
    drawCircle(p.tertiaryContainer, clusterR, Offset(x3, stepY))
    drawCircle(p.primary, clusterR, Offset(x3, stepY), style = Stroke(if (activeIdx == 2) 3.5f else 2f))
    for (i in 0 until 6) {
        val ang = (i * 60f + pulse * 45f) * (PI / 180.0)
        val cx = x3 + (cos(ang) * 9f).toFloat()
        val cy = stepY + (sin(ang) * 9f).toFloat()
        drawCircle(p.secondary, 5.5f, Offset(cx, cy))
    }
    drawDiagramPill(measurer, "3. Embriyo", Offset(x3, size.height * 0.84f), if (activeIdx == 2) p.tertiaryContainer else p.cardSurface, p.tertiary, p.textPrimary, 9.5f)
}

internal fun DrawScope.drawStageSurrogateBirthScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cy = size.height * 0.44f
    val leftX = size.width * 0.22f
    val midX = size.width * 0.52f
    val rightX = size.width * 0.82f

    // 1. Uterus C implantation
    val wall = Path().apply {
        moveTo(leftX - 30f, cy + 16f)
        quadraticTo(leftX, cy - 26f, leftX + 30f, cy + 16f)
    }
    drawPath(wall, p.alert.copy(alpha = 0.25f), style = Stroke(12f, cap = StrokeCap.Round))
    drawPath(wall, p.primary, style = Stroke(2.5f, cap = StrokeCap.Round))
    drawCircle(p.secondary, 8f, Offset(leftX, cy + 2f))
    drawDiagramPill(measurer, "C Rahmi", Offset(leftX, size.height * 0.84f), p.primaryContainer, p.primary, p.textPrimary, 9.5f)

    drawArrowLine(Offset(leftX + 34f, cy), Offset(midX - 32f, cy), p.primary, 3f)

    // 2. 148-day gestation orbit
    val orbitR = size.minDimension * 0.17f
    drawCircle(p.border, orbitR, Offset(midX, cy), style = Stroke(6f))
    drawArc(
        color = p.primary,
        startAngle = -90f,
        sweepAngle = (pulse * 360f).coerceAtLeast(24f),
        useCenter = false,
        topLeft = Offset(midX - orbitR, cy - orbitR),
        size = Size(orbitR * 2, orbitR * 2),
        style = Stroke(6f, cap = StrokeCap.Round)
    )
    drawCircle(p.secondary, 6f, Offset(midX, cy))
    drawDiagramPill(measurer, "148 Gün", Offset(midX, size.height * 0.84f), p.cardSurface, p.primary, p.textPrimary, 9.5f)

    drawArrowLine(Offset(midX + 32f, cy), Offset(rightX - 34f, cy), p.secondary, 3f)

    // 3. Cloned Lamb (B DNA %99)
    drawMiniSheep(Offset(rightX, cy), 1.0f, p.cardSurface, p.secondary, p.primary, p.cardSurface)
    drawDiagramPill(measurer, "%99 B Klonu", Offset(rightX, size.height * 0.84f), p.secondaryContainer, p.secondary, p.textPrimary, 9.5f)
}

internal fun DrawScope.drawStageBoxesWorkflowScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cy = size.height * 0.44f
    val xs = listOf(
        size.width * 0.13f,
        size.width * 0.37f,
        size.width * 0.63f,
        size.width * 0.87f
    )
    val boxSize = 44f
    val activeIdx = (pulse * 4f).toInt().coerceIn(0, 3)

    // Connectors between boxes 1 -> 2 -> 3 -> 4
    for (i in 0 until 3) {
        val startX = xs[i] + boxSize * 0.56f
        val endX = xs[i + 1] - boxSize * 0.56f
        drawArrowLine(
            start = Offset(startX, cy),
            end = Offset(endX, cy),
            color = if (i == activeIdx) p.secondary else p.primary.copy(alpha = 0.65f),
            strokeWidth = 2.8f
        )
    }

    // Box 1: Sheep A (Enucleated Egg)
    val b1Bg = if (activeIdx == 0) p.tertiaryContainer else p.cardSurface
    drawRoundRect(b1Bg, Offset(xs[0] - boxSize / 2f, cy - boxSize / 2f), Size(boxSize, boxSize), CornerRadius(12f, 12f))
    drawRoundRect(p.tertiary, Offset(xs[0] - boxSize / 2f, cy - boxSize / 2f), Size(boxSize, boxSize), CornerRadius(12f, 12f), style = Stroke(if (activeIdx == 0) 3.5f else 2f))
    drawCircle(p.tertiary.copy(alpha = 0.25f), 11f, Offset(xs[0], cy))
    drawCircle(p.tertiary, 11f, Offset(xs[0], cy), style = Stroke(2.2f))
    drawCircle(p.cardSurface, 4f, Offset(xs[0], cy), style = Stroke(1.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(3f, 3f))))
    drawDiagramPill(measurer, "1. A Yumurta", Offset(xs[0], size.height * 0.83f), p.tertiaryContainer, p.tertiary, p.textPrimary, 8.8f)

    // Box 2: Sheep B (Donor Nucleus)
    val b2Bg = if (activeIdx == 1) p.secondaryContainer else p.cardSurface
    drawRoundRect(b2Bg, Offset(xs[1] - boxSize / 2f, cy - boxSize / 2f), Size(boxSize, boxSize), CornerRadius(12f, 12f))
    drawRoundRect(p.secondary, Offset(xs[1] - boxSize / 2f, cy - boxSize / 2f), Size(boxSize, boxSize), CornerRadius(12f, 12f), style = Stroke(if (activeIdx == 1) 3.5f else 2f))
    drawCircle(p.secondary.copy(alpha = 0.25f), 11f, Offset(xs[1], cy))
    drawCircle(p.secondary, 6f, Offset(xs[1], cy))
    drawDiagramPill(measurer, "2. B Hücre", Offset(xs[1], size.height * 0.83f), p.secondaryContainer, p.secondary, p.textPrimary, 8.8f)

    // Box 3: Lab (Fusion + Embryo)
    val b3Bg = if (activeIdx == 2) p.primaryContainer else p.cardSurface
    drawRoundRect(b3Bg, Offset(xs[2] - boxSize / 2f, cy - boxSize / 2f), Size(boxSize, boxSize), CornerRadius(12f, 12f))
    drawRoundRect(p.primary, Offset(xs[2] - boxSize / 2f, cy - boxSize / 2f), Size(boxSize, boxSize), CornerRadius(12f, 12f), style = Stroke(if (activeIdx == 2) 3.5f else 2f))
    for (k in 0 until 4) {
        val ang = (k * 90f + pulse * 60f) * (PI / 180.0)
        drawCircle(p.primary, 4.2f, Offset(xs[2] + (cos(ang) * 6.5f).toFloat(), cy + (sin(ang) * 6.5f).toFloat()))
    }
    drawDiagramPill(measurer, "3. Lab", Offset(xs[2], size.height * 0.83f), p.primaryContainer, p.primary, p.textPrimary, 8.8f)

    // Box 4: Sheep C (Surrogate & Birth)
    val b4Bg = if (activeIdx == 3) p.tertiaryContainer else p.cardSurface
    drawRoundRect(b4Bg, Offset(xs[3] - boxSize / 2f, cy - boxSize / 2f), Size(boxSize, boxSize), CornerRadius(12f, 12f))
    drawRoundRect(p.success, Offset(xs[3] - boxSize / 2f, cy - boxSize / 2f), Size(boxSize, boxSize), CornerRadius(12f, 12f), style = Stroke(if (activeIdx == 3) 3.5f else 2f))
    val arcWall = Path().apply {
        moveTo(xs[3] - 12f, cy + 7f)
        quadraticTo(xs[3], cy - 12f, xs[3] + 12f, cy + 7f)
    }
    drawPath(arcWall, p.success, style = Stroke(2.5f, cap = StrokeCap.Round))
    drawCircle(p.secondary, 4.5f, Offset(xs[3], cy + 2f))
    drawDiagramPill(measurer, "4. C Taşıyıcı", Offset(xs[3], size.height * 0.83f), p.primaryContainer, p.success, p.textPrimary, 8.8f)

    // Top animated progress highlight pill
    drawDiagramPill(measurer, "4 Kutuluk SCNT Akışı", Offset(size.width * 0.50f, size.height * 0.14f), p.cardSurface, p.primary, p.textPrimary, 9.5f)
}
