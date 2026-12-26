package com.example.components

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.ui.theme.KlonLabPalette
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

internal fun DrawScope.drawDiagramPill(
    measurer: TextMeasurer,
    text: String,
    center: Offset,
    bgColor: Color,
    borderColor: Color,
    textColor: Color,
    fontSizeSp: Float = 10.5f
) {
    val style = TextStyle(
        color = textColor,
        fontSize = fontSizeSp.sp,
        fontWeight = FontWeight.Bold
    )
    val layout = measurer.measure(text, style = style)
    val padX = 14f
    val padY = 6f
    val pillW = layout.size.width + padX * 2f
    val pillH = layout.size.height + padY * 2f
    val topLeft = Offset(
        x = (center.x - pillW / 2f).coerceIn(4f, (size.width - pillW - 4f).coerceAtLeast(4f)),
        y = (center.y - pillH / 2f).coerceIn(4f, (size.height - pillH - 4f).coerceAtLeast(4f))
    )
    drawRoundRect(
        color = bgColor,
        topLeft = topLeft,
        size = Size(pillW, pillH),
        cornerRadius = CornerRadius(pillH / 2f, pillH / 2f)
    )
    drawRoundRect(
        color = borderColor,
        topLeft = topLeft,
        size = Size(pillW, pillH),
        cornerRadius = CornerRadius(pillH / 2f, pillH / 2f),
        style = Stroke(width = 2f)
    )
    drawText(
        textLayoutResult = layout,
        topLeft = Offset(topLeft.x + padX, topLeft.y + padY)
    )
}

internal fun DrawScope.drawArrowLine(
    start: Offset,
    end: Offset,
    color: Color,
    strokeWidth: Float = 4f,
    dashed: Boolean = false
) {
    drawLine(
        color = color,
        start = start,
        end = end,
        strokeWidth = strokeWidth,
        cap = StrokeCap.Round,
        pathEffect = if (dashed) PathEffect.dashPathEffect(floatArrayOf(8f, 6f)) else null
    )
    val angle = kotlin.math.atan2((end.y - start.y).toDouble(), (end.x - start.x).toDouble())
    val headLen = 11f
    val leftAngle = angle + Math.toRadians(150.0)
    val rightAngle = angle - Math.toRadians(150.0)
    drawLine(
        color = color,
        start = end,
        end = Offset(
            end.x + (cos(leftAngle) * headLen).toFloat(),
            end.y + (sin(leftAngle) * headLen).toFloat()
        ),
        strokeWidth = strokeWidth,
        cap = StrokeCap.Round
    )
    drawLine(
        color = color,
        start = end,
        end = Offset(
            end.x + (cos(rightAngle) * headLen).toFloat(),
            end.y + (sin(rightAngle) * headLen).toFloat()
        ),
        strokeWidth = strokeWidth,
        cap = StrokeCap.Round
    )
}

internal fun DrawScope.drawMiniSheep(
    center: Offset,
    scale: Float,
    woolColor: Color,
    faceColor: Color,
    outlineColor: Color,
    eyeColor: Color
) {
    val w = 36f * scale
    val h = 24f * scale
    drawLine(faceColor, Offset(center.x - w * 0.25f, center.y + h * 0.2f), Offset(center.x - w * 0.25f, center.y + h * 0.65f), strokeWidth = 3f * scale, cap = StrokeCap.Round)
    drawLine(faceColor, Offset(center.x + w * 0.15f, center.y + h * 0.2f), Offset(center.x + w * 0.15f, center.y + h * 0.65f), strokeWidth = 3f * scale, cap = StrokeCap.Round)
    drawOval(
        color = woolColor,
        topLeft = Offset(center.x - w * 0.5f, center.y - h * 0.45f),
        size = Size(w * 0.85f, h * 0.85f)
    )
    drawOval(
        color = outlineColor,
        topLeft = Offset(center.x - w * 0.5f, center.y - h * 0.45f),
        size = Size(w * 0.85f, h * 0.85f),
        style = Stroke(width = 2f)
    )
    val headCenter = Offset(center.x + w * 0.42f, center.y - h * 0.15f)
    drawCircle(color = faceColor, radius = 8f * scale, center = headCenter)
    drawCircle(color = eyeColor, radius = 2f * scale, center = Offset(headCenter.x + 2.5f * scale, headCenter.y - 1.5f * scale))
}

internal fun DrawScope.drawDnaHelix(
    topCenter: Offset,
    height: Float,
    width: Float,
    colorA: Color,
    colorB: Color,
    rungColor: Color,
    phase: Float
) {
    val steps = 8
    val stepY = height / steps
    for (i in 0 until steps) {
        val y1 = topCenter.y + i * stepY
        val y2 = y1 + stepY
        val t1 = (i.toFloat() / steps) * 2f * PI.toFloat() + phase
        val t2 = ((i + 1).toFloat() / steps) * 2f * PI.toFloat() + phase
        val x1A = topCenter.x + sin(t1) * width * 0.5f
        val x1B = topCenter.x - sin(t1) * width * 0.5f
        val x2A = topCenter.x + sin(t2) * width * 0.5f
        val x2B = topCenter.x - sin(t2) * width * 0.5f

        drawLine(rungColor, Offset(x1A, y1), Offset(x1B, y1), strokeWidth = 2.5f)
        drawLine(colorA, Offset(x1A, y1), Offset(x2A, y2), strokeWidth = 4f, cap = StrokeCap.Round)
        drawLine(colorB, Offset(x1B, y1), Offset(x2B, y2), strokeWidth = 4f, cap = StrokeCap.Round)
    }
}

internal fun DrawScope.drawCloningOverviewScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cy = size.height * 0.48f
    val leftX = size.width * 0.22f
    val midX = size.width * 0.50f
    val rightX = size.width * 0.78f

    drawMiniSheep(Offset(leftX, cy), 1.15f, p.cardSurface, p.primary, p.primary, p.cardSurface)
    drawDiagramPill(measurer, "Ana Canlı", Offset(leftX, size.height * 0.80f), p.primaryContainer, p.primary, p.textPrimary)

    drawCircle(p.secondaryContainer, radius = 28f + sin(pulse * PI.toFloat() * 2f) * 3f, center = Offset(midX, cy))
    drawCircle(p.secondary, radius = 28f, center = Offset(midX, cy), style = Stroke(2.5f))
    drawDnaHelix(Offset(midX, cy - 18f), 36f, 20f, p.primary, p.secondary, p.border, pulse * 6.28f)
    drawDiagramPill(measurer, "Genetik Bilgi", Offset(midX, size.height * 0.17f), p.secondaryContainer, p.secondary, p.textPrimary)

    drawMiniSheep(Offset(rightX, cy), 1.05f, p.cardSurface, p.tertiary, p.tertiary, p.cardSurface)
    drawDiagramPill(measurer, "Kopya Birey", Offset(rightX, size.height * 0.80f), p.tertiaryContainer, p.tertiary, p.textPrimary)

    drawArrowLine(Offset(leftX + 34f, cy), Offset(midX - 32f, cy), p.primary)
    drawArrowLine(Offset(midX + 32f, cy), Offset(rightX - 34f, cy), p.secondary)
}

internal fun DrawScope.drawDollyMammaryScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cy = size.height * 0.46f
    drawMiniSheep(Offset(size.width * 0.18f, cy), 1.1f, p.cardSurface, p.textPrimary, p.primary, p.cardSurface)
    drawDiagramPill(measurer, "Yetişkin Koyun", Offset(size.width * 0.18f, size.height * 0.80f), p.primaryContainer, p.primary, p.textPrimary)

    val cellCenter = Offset(size.width * 0.50f, cy)
    drawCircle(p.secondaryContainer, radius = 26f, center = cellCenter)
    drawCircle(p.secondary, radius = 26f, center = cellCenter, style = Stroke(3f))
    drawCircle(p.primary, radius = 11f + sin(pulse * PI.toFloat() * 2f) * 1.5f, center = cellCenter)
    drawDiagramPill(measurer, "Vücut Hücresi", Offset(size.width * 0.50f, size.height * 0.16f), p.secondaryContainer, p.secondary, p.textPrimary)

    drawMiniSheep(Offset(size.width * 0.82f, cy), 0.9f, p.cardSurface, p.secondary, p.primary, p.cardSurface)
    drawDiagramPill(measurer, "Dolly (1996)", Offset(size.width * 0.82f, size.height * 0.80f), p.tertiaryContainer, p.primary, p.textPrimary)

    drawArrowLine(Offset(size.width * 0.28f, cy), Offset(size.width * 0.42f, cy), p.primary)
    drawArrowLine(Offset(size.width * 0.58f, cy), Offset(size.width * 0.72f, cy), p.secondary)
}

internal fun DrawScope.drawDnaNucleusScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cx = size.width * 0.34f
    val cy = size.height * 0.52f
    val cellR = size.minDimension * 0.34f
    drawCircle(p.tertiaryContainer, radius = cellR, center = Offset(cx, cy))
    drawCircle(p.primary, radius = cellR, center = Offset(cx, cy), style = Stroke(3f))
    val nucR = cellR * 0.50f
    drawCircle(p.secondaryContainer, radius = nucR, center = Offset(cx, cy))
    drawCircle(p.secondary, radius = nucR, center = Offset(cx, cy), style = Stroke(2.5f))
    drawDiagramPill(measurer, "Hücre", Offset(cx, size.height * 0.13f), p.cardSurface, p.primary, p.textPrimary)
    drawDiagramPill(measurer, "Çekirdek", Offset(cx, size.height * 0.88f), p.secondaryContainer, p.secondary, p.textPrimary)

    val zoomCenter = Offset(size.width * 0.72f, cy)
    drawRoundRect(
        color = p.cardSurface,
        topLeft = Offset(zoomCenter.x - 52f, cy - 42f),
        size = Size(104f, 84f),
        cornerRadius = CornerRadius(16f, 16f)
    )
    drawRoundRect(
        color = p.primary.copy(alpha = 0.45f),
        topLeft = Offset(zoomCenter.x - 52f, cy - 42f),
        size = Size(104f, 84f),
        cornerRadius = CornerRadius(16f, 16f),
        style = Stroke(2f)
    )
    drawArrowLine(Offset(cx + nucR, cy), Offset(zoomCenter.x - 54f, cy), p.secondary)
    drawDnaHelix(Offset(zoomCenter.x, cy - 28f), 54f, 28f, p.primary, p.secondary, p.border, pulse * 6.28f)
    drawDiagramPill(measurer, "Kalıtsal Yapı", Offset(zoomCenter.x, size.height * 0.88f), p.primaryContainer, p.primary, p.textPrimary)
}

internal fun DrawScope.drawSomaticVsGermScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cy = size.height * 0.48f
    val leftX = size.width * 0.28f
    val rightX = size.width * 0.72f
    val r = size.minDimension * 0.25f

    drawLine(p.border, Offset(size.width * 0.5f, 14f), Offset(size.width * 0.5f, size.height - 14f), strokeWidth = 2f)

    drawCircle(p.primaryContainer, radius = r, center = Offset(leftX, cy))
    drawCircle(p.primary, radius = r, center = Offset(leftX, cy), style = Stroke(3f))
    drawCircle(p.primary, radius = r * 0.44f, center = Offset(leftX, cy))
    drawDiagramPill(measurer, "2n Kromozom", Offset(leftX, size.height * 0.16f), p.primaryContainer, p.primary, p.textPrimary)
    drawDiagramPill(measurer, "Somatik Hücre", Offset(leftX, size.height * 0.83f), p.cardSurface, p.primary, p.textPrimary)

    val pulseR = r * (0.94f + sin(pulse * PI.toFloat() * 2f) * 0.04f)
    drawCircle(p.secondaryContainer, radius = pulseR, center = Offset(rightX, cy))
    drawCircle(p.secondary, radius = pulseR, center = Offset(rightX, cy), style = Stroke(3f))
    drawCircle(p.secondary, radius = r * 0.36f, center = Offset(rightX, cy))
    drawDiagramPill(measurer, "n Kromozom", Offset(rightX, size.height * 0.16f), p.secondaryContainer, p.secondary, p.textPrimary)
    drawDiagramPill(measurer, "Üreme Hücresi", Offset(rightX, size.height * 0.83f), p.cardSurface, p.secondary, p.textPrimary)
}

internal fun DrawScope.drawNuclearTransferScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cy = size.height * 0.50f
    val leftX = size.width * 0.24f
    val rightX = size.width * 0.72f
    val rEgg = size.minDimension * 0.28f

    drawCircle(p.tertiaryContainer, radius = rEgg, center = Offset(rightX, cy))
    drawCircle(p.tertiary, radius = rEgg, center = Offset(rightX, cy), style = Stroke(3f))
    drawCircle(p.cardSurface, radius = rEgg * 0.36f, center = Offset(rightX, cy), style = Stroke(2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 4f))))

    val travelX = leftX + (rightX - leftX) * (0.15f + 0.65f * pulse)
    drawCircle(p.secondaryContainer, radius = 24f, center = Offset(leftX, cy))
    drawCircle(p.secondary, radius = 24f, center = Offset(leftX, cy), style = Stroke(2.5f))
    drawCircle(p.secondary, radius = 11f, center = Offset(travelX, cy))
    drawArrowLine(Offset(leftX + 26f, cy), Offset(rightX - rEgg - 8f, cy), p.primary)

    drawDiagramPill(measurer, "Verici Çekirdek", Offset(leftX, size.height * 0.16f), p.secondaryContainer, p.secondary, p.textPrimary)
    drawDiagramPill(measurer, "Çekirdeksiz Yumurta", Offset(rightX, size.height * 0.16f), p.tertiaryContainer, p.tertiary, p.textPrimary)
    drawDiagramPill(measurer, "Hücre Aktarımı", Offset(size.width * 0.48f, size.height * 0.85f), p.primaryContainer, p.primary, p.textPrimary)
}

internal fun DrawScope.drawEmbryoDivisionScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cy = size.height * 0.48f
    val xs = listOf(size.width * 0.16f, size.width * 0.42f, size.width * 0.74f)

    drawCircle(p.tertiaryContainer, radius = 20f, center = Offset(xs[0], cy))
    drawCircle(p.primary, radius = 20f, center = Offset(xs[0], cy), style = Stroke(2.5f))
    drawCircle(p.primary, radius = 7f, center = Offset(xs[0], cy))

    drawCircle(p.primaryContainer, radius = 13f, center = Offset(xs[1] - 11f, cy))
    drawCircle(p.primary, radius = 13f, center = Offset(xs[1] - 11f, cy), style = Stroke(2f))
    drawCircle(p.primaryContainer, radius = 13f, center = Offset(xs[1] + 11f, cy))
    drawCircle(p.primary, radius = 13f, center = Offset(xs[1] + 11f, cy), style = Stroke(2f))

    val clusterR = 26f + sin(pulse * PI.toFloat() * 2f) * 2f
    drawCircle(p.tertiaryContainer, radius = clusterR, center = Offset(xs[2], cy))
    drawCircle(p.primary, radius = clusterR, center = Offset(xs[2], cy), style = Stroke(2.5f))
    for (i in 0 until 6) {
        val ang = i * 60.0 * PI / 180.0
        val mx = xs[2] + (cos(ang) * 11f).toFloat()
        val my = cy + (sin(ang) * 11f).toFloat()
        drawCircle(p.secondary.copy(alpha = 0.85f), radius = 7f, center = Offset(mx, my))
    }

    drawArrowLine(Offset(xs[0] + 24f, cy), Offset(xs[1] - 28f, cy), p.primary, strokeWidth = 3f)
    drawArrowLine(Offset(xs[1] + 28f, cy), Offset(xs[2] - 32f, cy), p.secondary, strokeWidth = 3f)

    drawDiagramPill(measurer, "1 Hücre", Offset(xs[0], size.height * 0.83f), p.cardSurface, p.primary, p.textPrimary)
    drawDiagramPill(measurer, "Mitoz Bölünme", Offset(xs[1], size.height * 0.83f), p.cardSurface, p.primary, p.textPrimary)
    drawDiagramPill(measurer, "Çok Hücreli Embriyo", Offset(xs[2], size.height * 0.83f), p.secondaryContainer, p.secondary, p.textPrimary)
}

internal fun DrawScope.drawIdenticalTwinsScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cy = size.height * 0.50f
    val leftX = size.width * 0.22f
    val topY = size.height * 0.28f
    val botY = size.height * 0.72f
    val rightX = size.width * 0.74f

    drawCircle(p.primaryContainer, radius = 22f, center = Offset(leftX, cy))
    drawCircle(p.primary, radius = 22f, center = Offset(leftX, cy), style = Stroke(3f))
    drawCircle(p.secondary, radius = 8f, center = Offset(leftX, cy))
    drawDiagramPill(measurer, "Tek Zigot", Offset(leftX, size.height * 0.85f), p.cardSurface, p.primary, p.textPrimary)

    drawArrowLine(Offset(leftX + 24f, cy - 8f), Offset(rightX - 42f, topY), p.primary, strokeWidth = 3f)
    drawArrowLine(Offset(leftX + 24f, cy + 8f), Offset(rightX - 42f, botY), p.primary, strokeWidth = 3f)

    val glow = 16f + sin(pulse * PI.toFloat() * 2f) * 2f
    drawCircle(p.secondaryContainer, radius = glow, center = Offset(rightX - 18f, topY))
    drawCircle(p.secondary, radius = 14f, center = Offset(rightX - 18f, topY), style = Stroke(2.5f))
    drawDiagramPill(measurer, "1. İkiz Birey", Offset(rightX + 20f, topY), p.tertiaryContainer, p.primary, p.textPrimary)

    drawCircle(p.secondaryContainer, radius = glow, center = Offset(rightX - 18f, botY))
    drawCircle(p.secondary, radius = 14f, center = Offset(rightX - 18f, botY), style = Stroke(2.5f))
    drawDiagramPill(measurer, "2. İkiz Birey", Offset(rightX + 20f, botY), p.tertiaryContainer, p.primary, p.textPrimary)
}

internal fun DrawScope.drawTherapeuticVsReproductiveScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val topY = size.height * 0.28f
    val botY = size.height * 0.72f
    val leftX = size.width * 0.20f
    val rightX = size.width * 0.68f

    drawCircle(p.primaryContainer, radius = 20f, center = Offset(leftX, size.height * 0.50f))
    drawCircle(p.primary, radius = 20f, center = Offset(leftX, size.height * 0.50f), style = Stroke(2.5f))
    drawDiagramPill(measurer, "Erken Embriyo", Offset(leftX, size.height * 0.84f), p.cardSurface, p.primary, p.textPrimary)

    drawArrowLine(Offset(leftX + 22f, size.height * 0.44f), Offset(rightX - 46f, topY), p.tertiary, strokeWidth = 3f)
    drawRoundRect(p.tertiaryContainer, Offset(rightX - 42f, topY - 18f), Size(28f, 28f), CornerRadius(8f, 8f))
    drawRoundRect(p.tertiary, Offset(rightX - 42f, topY - 18f), Size(28f, 28f), CornerRadius(8f, 8f), style = Stroke(2f))
    drawDiagramPill(measurer, "Yol A: Hücre / Doku", Offset(rightX + 34f, topY), p.tertiaryContainer, p.tertiary, p.textPrimary)

    drawArrowLine(Offset(leftX + 22f, size.height * 0.56f), Offset(rightX - 46f, botY), p.secondary, strokeWidth = 3f)
    drawMiniSheep(Offset(rightX - 28f, botY), 0.78f + sin(pulse * PI.toFloat()) * 0.04f, p.cardSurface, p.secondary, p.primary, p.cardSurface)
    drawDiagramPill(measurer, "Yol B: Yeni Birey", Offset(rightX + 34f, botY), p.secondaryContainer, p.secondary, p.textPrimary)
}

internal fun DrawScope.drawMitochondrialDnaScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cx = size.width * 0.36f
    val cy = size.height * 0.50f
    val cellR = size.minDimension * 0.35f

    drawCircle(p.tertiaryContainer, radius = cellR, center = Offset(cx, cy))
    drawCircle(p.tertiary, radius = cellR, center = Offset(cx, cy), style = Stroke(3f))

    drawCircle(p.secondary, radius = cellR * 0.36f, center = Offset(cx, cy))

    val mitoOffsets = listOf(
        Offset(cx - cellR * 0.58f, cy - cellR * 0.32f),
        Offset(cx + cellR * 0.55f, cy + cellR * 0.28f),
        Offset(cx - cellR * 0.48f, cy + cellR * 0.45f)
    )
    mitoOffsets.forEach { pos ->
        drawOval(
            color = p.primary,
            topLeft = Offset(pos.x - 9f, pos.y - 5f),
            size = Size(18f, 10f)
        )
    }

    val labelX = size.width * 0.76f
    drawArrowLine(Offset(cx + cellR * 0.36f, cy - 8f), Offset(labelX - 58f, size.height * 0.30f), p.secondary, strokeWidth = 2.5f)
    drawDiagramPill(measurer, "Çekirdek DNA", Offset(labelX, size.height * 0.30f), p.secondaryContainer, p.secondary, p.textPrimary)

    val pulseOffset = sin(pulse * PI.toFloat() * 2f) * 2f
    drawArrowLine(Offset(cx + cellR * 0.62f, cy + cellR * 0.28f + pulseOffset), Offset(labelX - 66f, size.height * 0.70f), p.primary, strokeWidth = 2.5f)
    drawDiagramPill(measurer, "Mitokondri (Sitoplazma)", Offset(labelX - 6f, size.height * 0.70f), p.primaryContainer, p.primary, p.textPrimary)
}

internal fun DrawScope.drawEnvironmentPhenotypeScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cy = size.height * 0.52f
    drawDiagramPill(measurer, "Benzer DNA", Offset(size.width * 0.18f, cy), p.secondaryContainer, p.secondary, p.textPrimary)

    drawArrowLine(Offset(size.width * 0.31f, cy - 8f), Offset(size.width * 0.48f, size.height * 0.28f), p.primary, strokeWidth = 3f)
    drawArrowLine(Offset(size.width * 0.31f, cy + 8f), Offset(size.width * 0.48f, size.height * 0.74f), p.tertiary, strokeWidth = 3f)

    drawCircle(p.secondary.copy(alpha = 0.85f), radius = 11f + sin(pulse * PI.toFloat() * 2f) * 1.5f, center = Offset(size.width * 0.54f, size.height * 0.28f))
    drawDiagramPill(measurer, "Gelişim Koşulu A", Offset(size.width * 0.78f, size.height * 0.28f), p.cardSurface, p.secondary, p.textPrimary)

    drawCircle(p.tertiary.copy(alpha = 0.85f), radius = 11f, center = Offset(size.width * 0.54f, size.height * 0.74f))
    drawDiagramPill(measurer, "Gelişim Koşulu B", Offset(size.width * 0.78f, size.height * 0.74f), p.cardSurface, p.tertiary, p.textPrimary)

    drawDiagramPill(measurer, "Dış Özellikler (Fenotip)", Offset(size.width * 0.50f, size.height * 0.90f), p.primaryContainer, p.primary, p.textPrimary, fontSizeSp = 9.5f)
}

internal fun DrawScope.drawGeneticDiversityRiskScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val leftX = size.width * 0.25f
    val rightX = size.width * 0.75f
    drawLine(p.border, Offset(size.width * 0.5f, 12f), Offset(size.width * 0.5f, size.height - 12f), strokeWidth = 2f)

    for (i in 0..2) {
        val sx = leftX - 36f + i * 36f
        drawCircle(p.primaryContainer, radius = 13f, center = Offset(sx, size.height * 0.48f))
        drawCircle(p.alert.copy(alpha = 0.7f + 0.2f * sin(pulse * PI.toFloat() * 2f)), radius = 13f, center = Offset(sx, size.height * 0.48f), style = Stroke(2.5f))
    }
    drawDiagramPill(measurer, "Tek Tip Genetik", Offset(leftX, size.height * 0.18f), p.primaryContainer, p.primary, p.textPrimary)
    drawDiagramPill(measurer, "Ortak Risk", Offset(leftX, size.height * 0.82f), p.cardSurface, p.alert, p.alert)

    val colors = listOf(p.primary, p.secondary, p.success)
    for (i in 0..2) {
        val sx = rightX - 36f + i * 36f
        drawCircle(colors[i].copy(alpha = 0.22f), radius = 13f, center = Offset(sx, size.height * 0.48f))
        drawCircle(colors[i], radius = 13f, center = Offset(sx, size.height * 0.48f), style = Stroke(2.5f))
    }
    drawDiagramPill(measurer, "Çeşitli Genetik", Offset(rightX, size.height * 0.18f), p.tertiaryContainer, p.success, p.success)
    drawDiagramPill(measurer, "Yüksek Uyum", Offset(rightX, size.height * 0.82f), p.cardSurface, p.success, p.success)
}

internal fun DrawScope.drawCloningVsEngineeringScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val topY = size.height * 0.30f
    val botY = size.height * 0.72f
    drawLine(p.border, Offset(18f, size.height * 0.50f), Offset(size.width - 18f, size.height * 0.50f), strokeWidth = 2f)

    drawDiagramPill(measurer, "DNA [A-T-G-C]", Offset(size.width * 0.24f, topY), p.primaryContainer, p.primary, p.textPrimary)
    drawArrowLine(Offset(size.width * 0.40f, topY), Offset(size.width * 0.54f, topY), p.primary, strokeWidth = 3f)
    drawDiagramPill(measurer, "Aynı Kopya [A-T-G-C]", Offset(size.width * 0.74f, topY), p.cardSurface, p.primary, p.textPrimary)

    drawDiagramPill(measurer, "DNA [A-T-G-C]", Offset(size.width * 0.24f, botY), p.secondaryContainer, p.secondary, p.textPrimary)
    drawArrowLine(Offset(size.width * 0.40f, botY), Offset(size.width * 0.54f, botY), p.secondary, strokeWidth = 3f)
    val glowAlpha = 0.7f + 0.3f * sin(pulse * PI.toFloat() * 2f)
    drawDiagramPill(measurer, "Değişen Gen [A-X-G-C]", Offset(size.width * 0.74f, botY), p.secondaryContainer.copy(alpha = glowAlpha), p.secondary, p.textPrimary)
}

internal fun DrawScope.drawEthicsConservationScene(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cx = size.width * 0.50f
    val cy = size.height * 0.48f

    val tilt = sin(pulse * PI.toFloat() * 2f) * 5f
    drawLine(p.primary, Offset(cx, cy - 28f), Offset(cx, cy + 28f), strokeWidth = 4f, cap = StrokeCap.Round)
    drawLine(p.secondary, Offset(cx - 72f, cy - 10f + tilt), Offset(cx + 72f, cy - 10f - tilt), strokeWidth = 4f, cap = StrokeCap.Round)

    drawDiagramPill(measurer, "Bilim & Teknoloji", Offset(size.width * 0.24f, size.height * 0.24f), p.primaryContainer, p.primary, p.textPrimary)
    drawDiagramPill(measurer, "Toplum & Yaşam Alanı", Offset(size.width * 0.76f, size.height * 0.24f), p.secondaryContainer, p.secondary, p.textPrimary)
    drawDiagramPill(measurer, "Etik & Koruma Dengesi", Offset(cx, size.height * 0.82f), p.tertiaryContainer, p.primary, p.textPrimary)
}
