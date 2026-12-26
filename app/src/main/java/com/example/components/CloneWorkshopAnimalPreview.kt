package com.example.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.ClonedSpecies

/**
 * Custom Canvas portrait renderer giving each of the 8 cloned animal species a crisp,
 * unmistakable visual badge & coat-color preview inside Klon Atölyesi.
 */
@Composable
fun CloneAnimalPortrait(
    species: ClonedSpecies,
    coatColor: Color,
    accentColor: Color,
    size: Dp = 84.dp,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        species.accentColor.copy(alpha = 0.28f),
                        Color(0xFF0F172A)
                    )
                )
            )
            .border(2.dp, species.accentColor.copy(alpha = 0.7f), CircleShape)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            val cx = w * 0.5f
            val cy = h * 0.54f
            val r = w * 0.27f

            when (species) {
                ClonedSpecies.SHEEP -> {
                    // Fluffy wool cloud behind head
                    val woolPositions = listOf(
                        Offset(cx - r * 0.7f, cy - r * 0.65f),
                        Offset(cx, cy - r * 0.85f),
                        Offset(cx + r * 0.7f, cy - r * 0.65f),
                        Offset(cx - r * 0.9f, cy - r * 0.1f),
                        Offset(cx + r * 0.9f, cy - r * 0.1f)
                    )
                    woolPositions.forEach { p ->
                        drawCircle(color = Color(0xFFF3F4F6), radius = r * 0.44f, center = p)
                    }
                    // Ears
                    drawOval(color = coatColor, topLeft = Offset(cx - r * 1.45f, cy - r * 0.35f), size = Size(r * 0.7f, r * 0.38f))
                    drawOval(color = coatColor, topLeft = Offset(cx + r * 0.75f, cy - r * 0.35f), size = Size(r * 0.7f, r * 0.38f))
                    // Face
                    drawOval(color = coatColor, topLeft = Offset(cx - r * 0.78f, cy - r * 0.62f), size = Size(r * 1.56f, r * 1.55f))
                    drawOval(color = Color(0xFF1F2937).copy(alpha = 0.28f), topLeft = Offset(cx - r * 0.78f, cy - r * 0.62f), size = Size(r * 1.56f, r * 1.55f), style = Stroke(2.dp.toPx()))
                    // Eyes
                    val eyeColor = if (coatColor == Color(0xFF374151)) Color.White else Color(0xFF111827)
                    drawCircle(color = eyeColor, radius = r * 0.11f, center = Offset(cx - r * 0.30f, cy - r * 0.05f))
                    drawCircle(color = eyeColor, radius = r * 0.11f, center = Offset(cx + r * 0.30f, cy - r * 0.05f))
                    // Nose
                    drawCircle(color = accentColor.copy(alpha = 0.85f), radius = r * 0.12f, center = Offset(cx, cy + r * 0.38f))
                }
                ClonedSpecies.FROG -> {
                    // Bulging top eyes
                    drawCircle(color = coatColor, radius = r * 0.45f, center = Offset(cx - r * 0.62f, cy - r * 0.68f))
                    drawCircle(color = coatColor, radius = r * 0.45f, center = Offset(cx + r * 0.62f, cy - r * 0.68f))
                    drawCircle(color = Color(0xFFFEF08A), radius = r * 0.24f, center = Offset(cx - r * 0.62f, cy - r * 0.68f))
                    drawCircle(color = Color(0xFFFEF08A), radius = r * 0.24f, center = Offset(cx + r * 0.62f, cy - r * 0.68f))
                    drawCircle(color = Color(0xFF111827), radius = r * 0.12f, center = Offset(cx - r * 0.62f, cy - r * 0.68f))
                    drawCircle(color = Color(0xFF111827), radius = r * 0.12f, center = Offset(cx + r * 0.62f, cy - r * 0.68f))
                    // Wide frog head
                    drawOval(color = coatColor, topLeft = Offset(cx - r * 1.15f, cy - r * 0.62f), size = Size(r * 2.3f, r * 1.38f))
                    // Lighter throat
                    drawOval(color = accentColor.copy(alpha = 0.45f), topLeft = Offset(cx - r * 0.6f, cy + r * 0.15f), size = Size(r * 1.2f, r * 0.55f))
                    // Smile arc
                    drawLine(color = Color(0xFF052E16), start = Offset(cx - r * 0.65f, cy + r * 0.08f), end = Offset(cx + r * 0.65f, cy + r * 0.08f), strokeWidth = 2.5.dp.toPx())
                }
                ClonedSpecies.CAT -> {
                    // Pointed ears
                    drawCircle(color = coatColor, radius = r * 0.36f, center = Offset(cx - r * 0.65f, cy - r * 0.68f))
                    drawCircle(color = coatColor, radius = r * 0.36f, center = Offset(cx + r * 0.65f, cy - r * 0.68f))
                    drawCircle(color = coatColor, radius = r * 0.92f, center = Offset(cx, cy))
                    // Calico patch (X-inactivation cue!)
                    drawCircle(color = accentColor, radius = r * 0.42f, center = Offset(cx - r * 0.42f, cy - r * 0.25f))
                    drawCircle(color = Color(0xFFFDE68A), radius = r * 0.20f, center = Offset(cx - r * 0.30f, cy - r * 0.05f))
                    drawCircle(color = Color(0xFF10B981), radius = r * 0.14f, center = Offset(cx + r * 0.32f, cy - r * 0.05f))
                    drawCircle(color = Color(0xFF111827), radius = r * 0.08f, center = Offset(cx - r * 0.30f, cy - r * 0.05f))
                    drawCircle(color = Color(0xFF111827), radius = r * 0.08f, center = Offset(cx + r * 0.32f, cy - r * 0.05f))
                    // Nose + whiskers
                    drawCircle(color = Color(0xFFFB7185), radius = r * 0.11f, center = Offset(cx, cy + r * 0.26f))
                    drawLine(color = Color.White, start = Offset(cx - r * 0.45f, cy + r * 0.25f), end = Offset(cx - r * 1.1f, cy + r * 0.15f), strokeWidth = 1.5.dp.toPx())
                    drawLine(color = Color.White, start = Offset(cx + r * 0.45f, cy + r * 0.25f), end = Offset(cx + r * 1.1f, cy + r * 0.15f), strokeWidth = 1.5.dp.toPx())
                }
                ClonedSpecies.COW -> {
                    // Wide ears + horns
                    drawOval(color = coatColor, topLeft = Offset(cx - r * 1.45f, cy - r * 0.45f), size = Size(r * 0.72f, r * 0.36f))
                    drawOval(color = coatColor, topLeft = Offset(cx + r * 0.73f, cy - r * 0.45f), size = Size(r * 0.72f, r * 0.36f))
                    drawRoundRect(color = coatColor, topLeft = Offset(cx - r * 0.85f, cy - r * 0.65f), size = Size(r * 1.7f, r * 1.48f), cornerRadius = CornerRadius(r * 0.55f, r * 0.55f))
                    // Cow spots
                    drawCircle(color = accentColor, radius = r * 0.35f, center = Offset(cx - r * 0.42f, cy - r * 0.25f))
                    // Pink muzzle
                    drawOval(color = Color(0xFFFBCFE8), topLeft = Offset(cx - r * 0.62f, cy + r * 0.18f), size = Size(r * 1.24f, r * 0.62f))
                    drawCircle(color = Color(0xFF111827), radius = r * 0.11f, center = Offset(cx - r * 0.34f, cy - r * 0.15f))
                    drawCircle(color = Color(0xFF111827), radius = r * 0.11f, center = Offset(cx + r * 0.34f, cy - r * 0.15f))
                }
                ClonedSpecies.MOUSE -> {
                    // Huge round mouse ears
                    drawCircle(color = coatColor, radius = r * 0.55f, center = Offset(cx - r * 0.78f, cy - r * 0.68f))
                    drawCircle(color = coatColor, radius = r * 0.55f, center = Offset(cx + r * 0.78f, cy - r * 0.68f))
                    drawCircle(color = accentColor, radius = r * 0.32f, center = Offset(cx - r * 0.78f, cy - r * 0.68f))
                    drawCircle(color = accentColor, radius = r * 0.32f, center = Offset(cx + r * 0.78f, cy - r * 0.68f))
                    drawCircle(color = coatColor, radius = r * 0.85f, center = Offset(cx, cy + r * 0.05f))
                    drawCircle(color = Color(0xFFEF4444), radius = r * 0.12f, center = Offset(cx - r * 0.28f, cy - r * 0.05f))
                    drawCircle(color = Color(0xFFEF4444), radius = r * 0.12f, center = Offset(cx + r * 0.28f, cy - r * 0.05f))
                    drawCircle(color = accentColor, radius = r * 0.13f, center = Offset(cx, cy + r * 0.32f))
                }
                ClonedSpecies.HORSE -> {
                    // Mane tuft
                    drawOval(color = accentColor, topLeft = Offset(cx - r * 0.36f, cy - r * 1.15f), size = Size(r * 0.72f, r * 0.85f))
                    // Long snout face
                    drawRoundRect(color = coatColor, topLeft = Offset(cx - r * 0.65f, cy - r * 0.72f), size = Size(r * 1.3f, r * 1.65f), cornerRadius = CornerRadius(r * 0.5f, r * 0.5f))
                    // Blaze stripe
                    drawRoundRect(color = Color(0xFFF3F4F6).copy(alpha = 0.82f), topLeft = Offset(cx - r * 0.16f, cy - r * 0.48f), size = Size(r * 0.32f, r * 0.9f), cornerRadius = CornerRadius(r * 0.15f, r * 0.15f))
                    drawCircle(color = Color(0xFF111827), radius = r * 0.10f, center = Offset(cx - r * 0.34f, cy - r * 0.18f))
                    drawCircle(color = Color(0xFF111827), radius = r * 0.10f, center = Offset(cx + r * 0.34f, cy - r * 0.18f))
                }
                ClonedSpecies.DOG -> {
                    // Floppy Afghan-style long ears
                    drawOval(color = accentColor, topLeft = Offset(cx - r * 1.25f, cy - r * 0.52f), size = Size(r * 0.65f, r * 1.55f))
                    drawOval(color = accentColor, topLeft = Offset(cx + r * 0.60f, cy - r * 0.52f), size = Size(r * 0.65f, r * 1.55f))
                    drawCircle(color = coatColor, radius = r * 0.85f, center = Offset(cx, cy - r * 0.05f))
                    drawCircle(color = Color(0xFF111827), radius = r * 0.11f, center = Offset(cx - r * 0.28f, cy - r * 0.15f))
                    drawCircle(color = Color(0xFF111827), radius = r * 0.11f, center = Offset(cx + r * 0.28f, cy - r * 0.15f))
                    drawOval(color = Color(0xFF111827), topLeft = Offset(cx - r * 0.18f, cy + r * 0.15f), size = Size(r * 0.36f, r * 0.24f))
                }
                ClonedSpecies.MONKEY -> {
                    // Side round ears
                    drawCircle(color = coatColor, radius = r * 0.42f, center = Offset(cx - r * 0.92f, cy - r * 0.05f))
                    drawCircle(color = coatColor, radius = r * 0.42f, center = Offset(cx + r * 0.92f, cy - r * 0.05f))
                    drawCircle(color = accentColor, radius = r * 0.24f, center = Offset(cx - r * 0.92f, cy - r * 0.05f))
                    drawCircle(color = accentColor, radius = r * 0.24f, center = Offset(cx + r * 0.92f, cy - r * 0.05f))
                    drawCircle(color = coatColor, radius = r * 0.88f, center = Offset(cx, cy))
                    // Pale inner face heart
                    drawOval(color = accentColor, topLeft = Offset(cx - r * 0.62f, cy - r * 0.32f), size = Size(r * 1.24f, r * 0.95f))
                    drawCircle(color = Color(0xFF111827), radius = r * 0.10f, center = Offset(cx - r * 0.26f, cy - r * 0.05f))
                    drawCircle(color = Color(0xFF111827), radius = r * 0.10f, center = Offset(cx + r * 0.26f, cy - r * 0.05f))
                }
            }
        }
    }
}
