package com.example.components

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

internal data class VideoCanvasPalette(
    val bgTop: Color,
    val bgBottom: Color,
    val primary: Color,
    val secondary: Color,
    val accent: Color,
    val success: Color,
    val danger: Color,
    val card: Color,
    val ink: Color,
    val muted: Color
)

internal fun DrawScope.drawCenteredLabel(
    measurer: TextMeasurer,
    text: String,
    center: Offset,
    color: Color,
    fontSizeSp: Float = 11f,
    bold: Boolean = true
) {
    val result = measurer.measure(
        text = text,
        style = TextStyle(
            color = color,
            fontSize = fontSizeSp.sp,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Medium
        )
    )
    drawText(
        textLayoutResult = result,
        topLeft = Offset(center.x - result.size.width / 2f, center.y - result.size.height / 2f)
    )
}

internal fun DrawScope.drawTagPill(
    measurer: TextMeasurer,
    text: String,
    center: Offset,
    bgColor: Color,
    textColor: Color,
    fontSizeSp: Float = 10f
) {
    val result = measurer.measure(
        text = text,
        style = TextStyle(color = textColor, fontSize = fontSizeSp.sp, fontWeight = FontWeight.Bold)
    )
    val padX = 12f
    val padY = 6f
    val w = result.size.width + padX * 2f
    val h = result.size.height + padY * 2f
    drawRoundRect(
        color = bgColor,
        topLeft = Offset(center.x - w / 2f, center.y - h / 2f),
        size = Size(w, h),
        cornerRadius = CornerRadius(h / 2f, h / 2f)
    )
    drawText(
        textLayoutResult = result,
        topLeft = Offset(center.x - result.size.width / 2f, center.y - result.size.height / 2f)
    )
}

internal fun DrawScope.drawFlowArrow(
    start: Offset,
    end: Offset,
    color: Color,
    strokeWidth: Float = 5f
) {
    drawLine(color = color, start = start, end = end, strokeWidth = strokeWidth, cap = StrokeCap.Round)
    val angle = kotlin.math.atan2((end.y - start.y).toDouble(), (end.x - start.x).toDouble())
    val headLen = 16f
    val left = Offset(
        (end.x - headLen * cos(angle - 0.55)).toFloat(),
        (end.y - headLen * sin(angle - 0.55)).toFloat()
    )
    val right = Offset(
        (end.x - headLen * cos(angle + 0.55)).toFloat(),
        (end.y - headLen * sin(angle + 0.55)).toFloat()
    )
    val path = Path().apply {
        moveTo(left.x, left.y)
        lineTo(end.x, end.y)
        lineTo(right.x, right.y)
    }
    drawPath(path, color = color, style = Stroke(width = strokeWidth, cap = StrokeCap.Round, join = StrokeJoin.Round))
}

internal fun DrawScope.drawSheepBadge(
    measurer: TextMeasurer,
    center: Offset,
    radius: Float,
    woolColor: Color,
    faceColor: Color,
    letter: String,
    subtitle: String,
    borderColor: Color,
    textColor: Color
) {
    // Fluffy wool cloud
    for (i in 0..6) {
        val a = (i * 2.0 * PI / 7.0).toFloat()
        drawCircle(
            color = woolColor,
            radius = radius * 0.48f,
            center = Offset(center.x + cos(a) * radius * 0.42f, center.y - radius * 0.08f + sin(a) * radius * 0.34f)
        )
    }
    drawCircle(
        color = borderColor.copy(alpha = 0.45f),
        radius = radius * 0.88f,
        center = Offset(center.x, center.y - radius * 0.06f),
        style = Stroke(width = 3f)
    )
    // Ears
    drawOval(
        color = faceColor,
        topLeft = Offset(center.x - radius * 0.62f, center.y - radius * 0.24f),
        size = Size(radius * 0.34f, radius * 0.16f)
    )
    drawOval(
        color = faceColor,
        topLeft = Offset(center.x + radius * 0.28f, center.y - radius * 0.24f),
        size = Size(radius * 0.34f, radius * 0.16f)
    )
    // Face
    drawOval(
        color = faceColor,
        topLeft = Offset(center.x - radius * 0.34f, center.y - radius * 0.26f),
        size = Size(radius * 0.68f, radius * 0.56f)
    )
    val eyeColor = if (faceColor.red + faceColor.green + faceColor.blue < 1.2f) Color.White else Color(0xFF1F2937)
    drawCircle(eyeColor, radius * 0.06f, Offset(center.x - radius * 0.12f, center.y - radius * 0.05f))
    drawCircle(eyeColor, radius * 0.06f, Offset(center.x + radius * 0.12f, center.y - radius * 0.05f))

    // Role letter chip
    drawTagPill(
        measurer = measurer,
        text = letter,
        center = Offset(center.x, center.y - radius * 0.88f),
        bgColor = borderColor,
        textColor = Color.White,
        fontSizeSp = 11f
    )
    drawCenteredLabel(
        measurer = measurer,
        text = subtitle,
        center = Offset(center.x, center.y + radius * 0.72f),
        color = textColor,
        fontSizeSp = 10f
    )
}

internal fun DrawScope.drawDnaHelixHorizontal(
    startX: Float,
    endX: Float,
    centerY: Float,
    amp: Float,
    phase: Float,
    c1: Color,
    c2: Color
) {
    val steps = 20
    val stepX = (endX - startX) / steps
    for (i in 0..steps) {
        val x = startX + i * stepX
        val theta = i * 0.55f + phase
        val y1 = centerY + sin(theta) * amp
        val y2 = centerY - sin(theta) * amp
        drawLine(c1.copy(alpha = 0.45f), Offset(x, y1), Offset(x, y2), strokeWidth = 3f)
        drawCircle(c1, 6f, Offset(x, y1))
        drawCircle(c2, 6f, Offset(x, y2))
    }
}

internal fun DrawScope.drawCellGraphic(
    center: Offset,
    radius: Float,
    membraneColor: Color,
    cytoplasmColor: Color,
    nucleusColor: Color?,
    pulse: Float,
    showMitochondria: Boolean = true,
    mitoColor: Color = Color(0xFFF59E0B)
) {
    drawCircle(color = cytoplasmColor, radius = radius, center = center)
    drawCircle(color = membraneColor, radius = radius, center = center, style = Stroke(width = 5f))
    if (showMitochondria) {
        for (i in 0..3) {
            val a = i * (PI / 2f).toFloat() + 0.55f + pulse * 0.25f
            val mc = Offset(center.x + cos(a) * radius * 0.58f, center.y + sin(a) * radius * 0.58f)
            drawOval(
                color = mitoColor.copy(alpha = 0.85f),
                topLeft = Offset(mc.x - 10f, mc.y - 6f),
                size = Size(20f, 12f)
            )
        }
    }
    if (nucleusColor != null) {
        val nr = radius * (0.34f + sin(pulse * 2f * PI.toFloat()) * 0.02f)
        drawCircle(color = nucleusColor, radius = nr, center = center)
        drawCircle(color = Color.White.copy(alpha = 0.45f), radius = nr * 0.45f, center = Offset(center.x - nr * 0.2f, center.y - nr * 0.2f))
    }
}

internal fun DrawScope.drawAnalogyCardFrame(
    topLeft: Offset,
    boxSize: Size,
    bg: Color,
    border: Color
) {
    drawRoundRect(
        color = bg,
        topLeft = topLeft,
        size = boxSize,
        cornerRadius = CornerRadius(24f, 24f)
    )
    drawRoundRect(
        color = border,
        topLeft = topLeft,
        size = boxSize,
        cornerRadius = CornerRadius(24f, 24f),
        style = Stroke(width = 3.5f)
    )
}
