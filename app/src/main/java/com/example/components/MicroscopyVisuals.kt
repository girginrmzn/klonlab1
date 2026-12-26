package com.example.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.rememberTextMeasurer
import com.example.types.VisualDiagramType
import com.example.ui.theme.KlonLabPalette
import com.example.ui.theme.LocalKlonLabPalette
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun BioluminescentLabBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val palette = LocalKlonLabPalette.current
    val transition = rememberInfiniteTransition(label = "lab_bg")
    val drift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 12000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "particle_drift"
    )

    Box(modifier = modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        palette.cardSurface,
                        palette.background,
                        palette.frostSurface
                    )
                )
            )

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(palette.primary.copy(alpha = 0.08f), Color.Transparent),
                    center = Offset(size.width * 0.16f, size.height * (0.14f + drift * 0.04f)),
                    radius = size.width * 0.60f
                ),
                center = Offset(size.width * 0.16f, size.height * (0.14f + drift * 0.04f)),
                radius = size.width * 0.60f
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(palette.tertiary.copy(alpha = 0.08f), Color.Transparent),
                    center = Offset(size.width * 0.85f, size.height * (0.76f - drift * 0.05f)),
                    radius = size.width * 0.56f
                ),
                center = Offset(size.width * 0.85f, size.height * (0.76f - drift * 0.05f)),
                radius = size.width * 0.56f
            )

            val step = 64f
            val gridColor = palette.border.copy(alpha = 0.48f)
            var x = 0f
            while (x < size.width) {
                drawLine(gridColor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1f)
                x += step
            }
            var y = 0f
            while (y < size.height) {
                drawLine(gridColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1f)
                y += step
            }

            val particleCoords = listOf(
                0.15f to 0.25f, 0.78f to 0.18f, 0.45f to 0.52f,
                0.22f to 0.78f, 0.84f to 0.62f, 0.62f to 0.86f
            )
            particleCoords.forEachIndexed { idx, (px, py) ->
                val offsetWave = sin((drift + idx * 0.2f) * PI.toFloat() * 2f) * 14f
                val cx = size.width * px + offsetWave
                val cy = size.height * py - offsetWave * 0.6f
                val tint = if (idx % 2 == 0) palette.primary else palette.tertiary
                drawCircle(
                    color = tint.copy(alpha = 0.12f),
                    radius = 5f + (idx % 3) * 3f,
                    center = Offset(cx, cy)
                )
            }
        }
        content()
    }
}

@Composable
fun BiologicalSchematicCanvas(
    diagramType: VisualDiagramType,
    modifier: Modifier = Modifier
) {
    val palette = LocalKlonLabPalette.current
    val transition = rememberInfiniteTransition(label = "schematic_anim")
    val pulse by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse"
    )
    val textMeasurer = rememberTextMeasurer()

    Canvas(modifier = modifier) {
        when (diagramType) {
            VisualDiagramType.CLONING_OVERVIEW -> drawCloningOverviewScene(textMeasurer, pulse, palette)
            VisualDiagramType.DOLLY_MAMMARY -> drawDollyMammaryScene(textMeasurer, pulse, palette)
            VisualDiagramType.DNA_NUCLEUS -> drawDnaNucleusScene(textMeasurer, pulse, palette)
            VisualDiagramType.SOMATIC_VS_GERM -> drawSomaticVsGermScene(textMeasurer, pulse, palette)
            VisualDiagramType.ENUCLEATION,
            VisualDiagramType.SHEEP_A_OOCYTE -> drawEnucleationDiagram(textMeasurer, pulse, palette)
            VisualDiagramType.NUCLEAR_TRANSFER -> drawNuclearTransferScene(textMeasurer, pulse, palette)
            VisualDiagramType.G0_SYNCHRONIZATION,
            VisualDiagramType.SHEEP_B_SOMATIC -> drawG0SyncDiagram(textMeasurer, pulse, palette)
            VisualDiagramType.ELECTROFUSION_ACTIVATION,
            VisualDiagramType.LAB_CULTURE -> drawElectrofusionDiagram(textMeasurer, pulse, palette)
            VisualDiagramType.EMBRYO_DIVISION -> drawEmbryoDivisionScene(textMeasurer, pulse, palette)
            VisualDiagramType.IDENTICAL_TWINS -> drawIdenticalTwinsScene(textMeasurer, pulse, palette)
            VisualDiagramType.THERAPEUTIC_VS_REPRODUCTIVE -> drawTherapeuticVsReproductiveScene(textMeasurer, pulse, palette)
            VisualDiagramType.MITOCHONDRIAL_DNA -> drawMitochondrialDnaScene(textMeasurer, pulse, palette)
            VisualDiagramType.ENVIRONMENT_PHENOTYPE -> drawEnvironmentPhenotypeScene(textMeasurer, pulse, palette)
            VisualDiagramType.GENETIC_DIVERSITY_RISK -> drawGeneticDiversityRiskScene(textMeasurer, pulse, palette)
            VisualDiagramType.CLONING_VS_ENGINEERING -> drawCloningVsEngineeringScene(textMeasurer, pulse, palette)
            VisualDiagramType.ETHICS_CONSERVATION -> drawEthicsConservationScene(textMeasurer, pulse, palette)
            VisualDiagramType.SHEEP_C_SURROGATE -> drawImplantationDiagram(textMeasurer, pulse, palette)
            VisualDiagramType.GENETIC_INHERITANCE -> drawGeneticInheritanceDiagram(textMeasurer, pulse, palette)
            VisualDiagramType.TERMS_CELL_ANATOMY -> drawTermsCellAnatomyScene(textMeasurer, pulse, palette)
            VisualDiagramType.TERMS_SCNT_TOOLS -> drawTermsScntToolsScene(textMeasurer, pulse, palette)
            VisualDiagramType.STAGES_FUSION_TIMELINE -> drawStageFusionTimelineScene(textMeasurer, pulse, palette)
            VisualDiagramType.STAGES_BIRTH_OUTCOME -> drawStageSurrogateBirthScene(textMeasurer, pulse, palette)
            VisualDiagramType.STAGE_BOXES_WORKFLOW -> drawStageBoxesWorkflowScene(textMeasurer, pulse, palette)
        }
    }
}

private fun DrawScope.drawEnucleationDiagram(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cx = size.width * 0.62f
    val cy = size.height * 0.52f
    val cellRadius = size.minDimension * 0.34f

    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(p.tertiary.copy(alpha = 0.20f), Color.Transparent),
            center = Offset(cx, cy),
            radius = cellRadius * 1.4f
        ),
        center = Offset(cx, cy),
        radius = cellRadius * 1.4f
    )
    drawCircle(
        color = p.primary.copy(alpha = 0.82f),
        radius = cellRadius,
        center = Offset(cx, cy),
        style = Stroke(width = 4f)
    )
    drawCircle(
        color = p.tertiary.copy(alpha = 0.16f),
        radius = cellRadius * 0.88f,
        center = Offset(cx, cy)
    )

    for (i in 0 until 6) {
        val angle = (i * 60f + pulse * 20f) * (PI / 180.0)
        val mx = cx + cos(angle).toFloat() * cellRadius * 0.58f
        val my = cy + sin(angle).toFloat() * cellRadius * 0.58f
        drawCircle(color = p.success.copy(alpha = 0.65f), radius = 5f, center = Offset(mx, my))
    }

    val tipX = cx - cellRadius * 0.22f
    val pipettePath = Path().apply {
        moveTo(0f, cy - 15f)
        lineTo(tipX - 18f, cy - 6f)
        lineTo(tipX, cy - 5f)
        lineTo(tipX, cy + 5f)
        lineTo(tipX - 18f, cy + 6f)
        lineTo(0f, cy + 15f)
    }
    drawPath(
        path = pipettePath,
        color = p.textPrimary.copy(alpha = 0.72f),
        style = Stroke(width = 2.5f)
    )

    val extractedX = tipX - pulse * (cellRadius * 0.65f)
    drawCircle(
        color = p.alert.copy(alpha = 0.90f),
        radius = 11f,
        center = Offset(extractedX, cy)
    )
    drawCircle(
        color = p.primary.copy(alpha = 0.8f),
        radius = 14f,
        center = Offset(extractedX, cy),
        style = Stroke(width = 2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 4f)))
    )

    drawDiagramPill(measurer, "Mikropipet", Offset(size.width * 0.17f, size.height * 0.24f), p.cardSurface, p.primary, p.primary)
    drawDiagramPill(measurer, "Sitoplazma", Offset(cx + cellRadius * 0.55f, size.height * 0.16f), p.tertiaryContainer, p.tertiary, p.textPrimary)
    drawDiagramPill(measurer, "Yumurta Çekirdeği", Offset(size.width * 0.25f, size.height * 0.84f), p.cardSurface, p.alert, p.alert)
}

private fun DrawScope.drawG0SyncDiagram(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cx = size.width * 0.62f
    val cy = size.height * 0.54f
    val ringR = size.minDimension * 0.30f

    drawCircle(
        color = p.border,
        radius = ringR,
        center = Offset(cx, cy),
        style = Stroke(width = 9f)
    )
    drawArc(
        color = p.tertiary.copy(alpha = 0.85f),
        startAngle = -60f,
        sweepAngle = 250f,
        useCenter = false,
        topLeft = Offset(cx - ringR, cy - ringR),
        size = Size(ringR * 2, ringR * 2),
        style = Stroke(width = 9f, cap = StrokeCap.Round)
    )

    val g0Center = Offset(size.width * 0.24f, cy - ringR * 0.15f)
    drawArrowLine(
        start = Offset(cx - ringR * 0.82f, cy - ringR * 0.15f),
        end = Offset(g0Center.x + 22f, g0Center.y),
        color = p.secondary,
        strokeWidth = 4f
    )

    val glowRadius = 22f + sin(pulse * PI.toFloat() * 2f) * 4f
    drawCircle(color = p.secondary.copy(alpha = 0.22f), radius = glowRadius * 1.35f, center = g0Center)
    drawCircle(color = p.secondary, radius = 19f, center = g0Center)
    drawCircle(color = p.cardSurface, radius = 8f, center = g0Center)

    val activeAngle = (pulse * 250f - 60f) * (PI / 180.0)
    drawCircle(
        color = p.primary,
        radius = 7f,
        center = Offset(
            cx + cos(activeAngle).toFloat() * ringR,
            cy + sin(activeAngle).toFloat() * ringR
        )
    )

    drawDiagramPill(measurer, "Dinlenme (G0)", Offset(g0Center.x, size.height * 0.84f), p.secondaryContainer, p.secondary, p.textPrimary)
    drawDiagramPill(measurer, "Bölünme Döngüsü", Offset(cx + 12f, size.height * 0.15f), p.tertiaryContainer, p.primary, p.textPrimary)
}

private fun DrawScope.drawElectrofusionDiagram(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cy = size.height * 0.48f
    val leftCx = size.width * 0.26f
    val rightCx = size.width * 0.74f
    val rOocyte = size.minDimension * 0.24f
    val rSomatic = size.minDimension * 0.15f

    val waveAlpha = (1f - pulse).coerceIn(0.18f, 0.9f)
    for (i in 1..3) {
        val waveRadius = rOocyte * (0.65f + pulse * 0.45f * i)
        drawCircle(
            color = p.primary.copy(alpha = waveAlpha * 0.30f),
            radius = waveRadius,
            center = Offset(size.width * 0.5f, cy),
            style = Stroke(width = 2.5f)
        )
    }

    drawCircle(color = p.tertiary.copy(alpha = 0.18f), radius = rOocyte, center = Offset(leftCx, cy))
    drawCircle(color = p.tertiary, radius = rOocyte, center = Offset(leftCx, cy), style = Stroke(width = 3.5f))

    drawCircle(color = p.secondary.copy(alpha = 0.22f), radius = rSomatic, center = Offset(rightCx, cy))
    drawCircle(color = p.secondary, radius = rSomatic, center = Offset(rightCx, cy), style = Stroke(width = 3.5f))
    drawCircle(color = p.secondary, radius = rSomatic * 0.45f, center = Offset(rightCx, cy))

    drawArrowLine(Offset(leftCx + rOocyte + 4f, cy), Offset(rightCx - rSomatic - 4f, cy), p.primary, strokeWidth = 4f)

    drawDiagramPill(measurer, "Yumurta (A)", Offset(leftCx, size.height * 0.84f), p.tertiaryContainer, p.tertiary, p.textPrimary)
    drawDiagramPill(measurer, "Hücre Birleşimi", Offset(size.width * 0.50f, size.height * 0.16f), p.primaryContainer, p.primary, p.textPrimary)
    drawDiagramPill(measurer, "Vücut Hücresi (B)", Offset(rightCx, size.height * 0.84f), p.secondaryContainer, p.secondary, p.textPrimary)
}

private fun DrawScope.drawImplantationDiagram(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cx = size.width * 0.5f
    val baseY = size.height * 0.78f

    val wallPath = Path().apply {
        moveTo(size.width * 0.12f, baseY - 18f)
        quadraticTo(cx, size.height * 0.44f, size.width * 0.88f, baseY - 18f)
    }
    drawPath(
        path = wallPath,
        color = p.alert.copy(alpha = 0.26f),
        style = Stroke(width = 16f, cap = StrokeCap.Round)
    )
    drawPath(
        path = wallPath,
        color = p.primary.copy(alpha = 0.72f),
        style = Stroke(width = 3.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f)))
    )

    val embryoY = size.height * (0.28f + 0.16f * sin(pulse * PI.toFloat()))
    val blastRadius = size.minDimension * 0.15f
    drawCircle(color = p.primary.copy(alpha = 0.18f), radius = blastRadius, center = Offset(cx, embryoY))
    drawCircle(color = p.primary, radius = blastRadius, center = Offset(cx, embryoY), style = Stroke(width = 3f))
    drawCircle(color = p.secondary, radius = blastRadius * 0.42f, center = Offset(cx - blastRadius * 0.18f, embryoY + blastRadius * 0.1f))

    drawDiagramPill(measurer, "Embriyo", Offset(size.width * 0.22f, size.height * 0.24f), p.primaryContainer, p.primary, p.textPrimary)
    drawDiagramPill(measurer, "Taşıyıcı Anne Rahmi (C)", Offset(cx, size.height * 0.86f), p.cardSurface, p.primary, p.textPrimary)
}

private fun DrawScope.drawGeneticInheritanceDiagram(measurer: TextMeasurer, pulse: Float, p: KlonLabPalette) {
    val cyTop = size.height * 0.26f
    val cyBot = size.height * 0.74f
    val ax = size.width * 0.18f
    val bx = size.width * 0.50f
    val cx = size.width * 0.82f
    val nodeR = 19f

    drawLine(
        color = p.tertiary.copy(alpha = 0.55f),
        start = Offset(ax, cyTop + nodeR),
        end = Offset(bx - 16f, cyBot - nodeR),
        strokeWidth = 3f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
    )
    drawLine(
        color = p.secondary,
        start = Offset(bx, cyTop + nodeR),
        end = Offset(bx, cyBot - nodeR),
        strokeWidth = 5.5f + sin(pulse * PI.toFloat() * 2f) * 1.5f,
        cap = StrokeCap.Round
    )
    drawLine(
        color = p.primary.copy(alpha = 0.55f),
        start = Offset(cx, cyTop + nodeR),
        end = Offset(bx + 16f, cyBot - nodeR),
        strokeWidth = 3f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
    )

    drawCircle(color = p.tertiary.copy(alpha = 0.20f), radius = nodeR, center = Offset(ax, cyTop))
    drawCircle(color = p.tertiary, radius = nodeR, center = Offset(ax, cyTop), style = Stroke(width = 3f))
    drawDiagramPill(measurer, "A: Yumurta", Offset(ax, size.height * 0.10f), p.tertiaryContainer, p.tertiary, p.textPrimary, fontSizeSp = 9.5f)

    drawCircle(color = p.secondary.copy(alpha = 0.28f), radius = nodeR * 1.25f, center = Offset(bx, cyTop))
    drawCircle(color = p.secondary, radius = nodeR, center = Offset(bx, cyTop))
    drawDiagramPill(measurer, "B: Vücut Hücresi", Offset(bx, size.height * 0.10f), p.secondaryContainer, p.secondary, p.textPrimary, fontSizeSp = 9.5f)

    drawCircle(color = p.primary.copy(alpha = 0.20f), radius = nodeR, center = Offset(cx, cyTop))
    drawCircle(color = p.primary, radius = nodeR, center = Offset(cx, cyTop), style = Stroke(width = 3f))
    drawDiagramPill(measurer, "C: Taşıyıcı", Offset(cx, size.height * 0.10f), p.primaryContainer, p.primary, p.textPrimary, fontSizeSp = 9.5f)

    drawMiniSheep(Offset(bx, cyBot), 0.92f, p.cardSurface, p.secondary, p.primary, p.cardSurface)
    drawDiagramPill(measurer, "Klon Kuzu", Offset(bx, size.height * 0.91f), p.secondaryContainer, p.secondary, p.textPrimary, fontSizeSp = 9.5f)
}
