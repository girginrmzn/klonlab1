package com.example.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.CloneWorkshopResult
import com.example.ui.theme.LabMonoStyle
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Full-screen animated SCNT cell fusion ceremony displayed right after pressing
 * "Klonu Üret & Sonucu Gör".
 */
@Composable
fun CloneFusionAnimationOverlay(
    result: CloneWorkshopResult,
    onAnimationComplete: () -> Unit
) {
    val progress = remember { Animatable(0f) }

    LaunchedEffect(result) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 2200, easing = LinearEasing)
        )
        onAnimationComplete()
    }

    val p = progress.value
    val stepText = when {
        p < 0.38f -> "1/3  Çekirdek sitoplazmaya aktarılıyor..."
        p < 0.72f -> "2/3  Elektrik kıvılcımı uygulanıyor..."
        result.succeeded -> "3/3  Hücre bölünmesi başladı! Sonuç hazır!"
        else -> "3/3  Uyum kontrolü tamamlandı..."
    }
    val burstColor = if (result.succeeded) Color(0xFF10B981) else Color(0xFFEF4444)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xE8070E1C))
            .testTag("clone_fusion_animation_overlay"),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            color = Color(0xFF0E182B),
            shape = RoundedCornerShape(28.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .border(1.5.dp, burstColor.copy(alpha = 0.65f), RoundedCornerShape(28.dp))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "SCNT BİRLEŞTİRME SİMÜLASYONU",
                    style = LabMonoStyle,
                    color = Color(0xFF38BDF8),
                    fontWeight = FontWeight.Bold
                )

                // Animated Canvas showing Cytoplasm + Nucleus merging with electric sparks
                Box(
                    modifier = Modifier
                        .size(220.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .background(
                            Brush.radialGradient(
                                colors = listOf(Color(0xFF172540), Color(0xFF0A1120))
                            )
                        )
                        .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(22.dp))
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val cx = size.width * 0.5f
                        val cy = size.height * 0.5f
                        val mergeT = FastOutSlowInEasing.transform((p / 0.45f).coerceIn(0f, 1f))
                        val sparkT = ((p - 0.38f) / 0.34f).coerceIn(0f, 1f)
                        val waveT = ((p - 0.62f) / 0.38f).coerceIn(0f, 1f)

                        val startOffset = size.width * 0.28f
                        val leftX = cx - startOffset * (1f - mergeT)
                        val rightX = cx + startOffset * (1f - mergeT)

                        // Left: Cytoplasm egg sphere
                        drawCircle(
                            color = result.cytoplasm.species.accentColor.copy(alpha = 0.26f),
                            radius = 40.dp.toPx() * (1f + 0.12f * waveT),
                            center = Offset(leftX, cy)
                        )
                        drawCircle(
                            color = result.cytoplasm.species.accentColor,
                            radius = 36.dp.toPx() * (1f + 0.12f * waveT),
                            center = Offset(leftX, cy),
                            style = Stroke(width = 3.dp.toPx())
                        )

                        // Right: Donor Nucleus sphere (shrinks inside cytoplasm as it merges)
                        val nucRadius = (24.dp.toPx() * (1f - 0.35f * mergeT))
                        drawCircle(
                            color = result.donorCell.coatColor.copy(alpha = 0.9f),
                            radius = nucRadius,
                            center = Offset(rightX, cy)
                        )
                        drawCircle(
                            color = Color(0xFFFBBF24),
                            radius = nucRadius,
                            center = Offset(rightX, cy),
                            style = Stroke(width = 2.5.dp.toPx())
                        )

                        // Phase 2: Electric activation spark rays
                        if (sparkT > 0f && sparkT < 1f) {
                            val rayCount = 8
                            for (i in 0 until rayCount) {
                                val angle = (i * (2.0 * PI / rayCount)) + sparkT * 1.4
                                val inner = 16.dp.toPx()
                                val outer = inner + 42.dp.toPx() * sparkT
                                val sx = cx + inner * cos(angle).toFloat()
                                val sy = cy + inner * sin(angle).toFloat()
                                val ex = cx + outer * cos(angle).toFloat()
                                val ey = cy + outer * sin(angle).toFloat()
                                val sparkPath = Path().apply {
                                    moveTo(sx, sy)
                                    val mx = (sx + ex) * 0.5f + 6.dp.toPx() * sin(angle * 3).toFloat()
                                    val my = (sy + ey) * 0.5f - 6.dp.toPx() * cos(angle * 3).toFloat()
                                    lineTo(mx, my)
                                    lineTo(ex, ey)
                                }
                                drawPath(
                                    path = sparkPath,
                                    color = Color(0xFFFDE047).copy(alpha = (1f - sparkT).coerceIn(0f, 1f)),
                                    style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round)
                                )
                            }
                        }

                        // Phase 3: Expanding concentric shockwave / result ring
                        if (waveT > 0f) {
                            drawCircle(
                                color = burstColor.copy(alpha = (1f - waveT) * 0.9f),
                                radius = 40.dp.toPx() + 56.dp.toPx() * waveT,
                                center = Offset(cx, cy),
                                style = Stroke(width = 4.dp.toPx())
                            )
                            drawCircle(
                                color = burstColor.copy(alpha = 0.25f * waveT),
                                radius = 38.dp.toPx(),
                                center = Offset(cx, cy)
                            )
                        }
                    }
                }

                Text(
                    text = stepText,
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                LinearProgressIndicator(
                    progress = { p },
                    color = if (p > 0.65f) burstColor else Color(0xFF38BDF8),
                    trackColor = Color.White.copy(alpha = 0.16f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(6.dp))
                )

                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "${result.cytoplasm.title} + ${result.donorCell.title}",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.72f),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
