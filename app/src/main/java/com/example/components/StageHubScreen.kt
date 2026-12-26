package com.example.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.HourglassTop
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.types.CloningStage
import com.example.types.StageOutcome
import com.example.types.VisualDiagramType
import com.example.ui.theme.CobaltBlueContainer
import com.example.ui.theme.CobaltBluePrimary
import com.example.ui.theme.GeneticAmberContainer
import com.example.ui.theme.GeneticAmberSecondary
import com.example.ui.theme.IceBlueBorder
import com.example.ui.theme.ImageScrimDark
import com.example.ui.theme.InkNavyTextPrimary
import com.example.ui.theme.LabFrostSurface
import com.example.ui.theme.LabMonoStyle
import com.example.ui.theme.OnCobaltBlue
import com.example.ui.theme.PaleSkyChamber
import com.example.ui.theme.PureWhiteCard
import com.example.ui.theme.SapphireSuccess
import com.example.ui.theme.SkyAzureTertiary
import com.example.ui.theme.SlateBlueTextSecondary
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun StageHubScreen(
    stages: List<CloningStage>,
    outcomes: List<StageOutcome>,
    onSelectStage: (Int) -> Unit,
    onStartGestationWait: () -> Unit,
    modifier: Modifier = Modifier
) {
    val outcomeByIndex = remember(outcomes) { outcomes.associateBy { it.stageIndex } }
    val completedCount = outcomeByIndex.size
    val allCompleted = completedCount == stages.size && stages.isNotEmpty()

    var entered by remember { mutableStateOf(false) }
    var inspectingStage by remember { mutableStateOf<Pair<Int, CloningStage>?>(null) }
    LaunchedEffect(Unit) { entered = true }

    val progressFraction by animateFloatAsState(
        targetValue = if (stages.isNotEmpty()) completedCount.toFloat() / stages.size else 0f,
        animationSpec = tween(durationMillis = 500, easing = FastOutSlowInEasing),
        label = "hub_progress_bar"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Hub Overview Card
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(22.dp),
            tonalElevation = 1.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, IceBlueBorder, RoundedCornerShape(22.dp))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "KLONLAMA GÖREV KUTULARI",
                        style = LabMonoStyle,
                        color = CobaltBluePrimary
                    )
                    Surface(
                        color = if (allCompleted) CobaltBluePrimary else CobaltBlueContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "$completedCount / ${stages.size}",
                            style = LabMonoStyle,
                            color = if (allCompleted) OnCobaltBlue else CobaltBluePrimary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Text(
                    text = "Her Aşamayı Seç ve Tamamla",
                    style = MaterialTheme.typography.headlineSmall,
                    color = InkNavyTextPrimary
                )
                Text(
                    text = "Kutucuklara dokunarak ilgili aşamadaki bilimsel kararları ver; tamamladığın aşama kutusu renk değiştirir.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SlateBlueTextSecondary
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(PaleSkyChamber)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(progressFraction)
                            .height(8.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (allCompleted) SapphireSuccess else CobaltBluePrimary)
                    )
                }
            }
        }

        // Visual Workflow Guide Card explaining the 4 boxes
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(22.dp),
            tonalElevation = 1.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, IceBlueBorder, RoundedCornerShape(22.dp))
                .testTag("stage_boxes_visual_guide_card")
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "AŞAMALAR GÖRSEL AKIŞI",
                    style = LabMonoStyle,
                    color = CobaltBluePrimary
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(148.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(PaleSkyChamber)
                        .border(1.dp, IceBlueBorder, RoundedCornerShape(16.dp))
                        .testTag("stage_boxes_visual_guide")
                ) {
                    BiologicalSchematicCanvas(
                        diagramType = VisualDiagramType.STAGE_BOXES_WORKFLOW,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Text(
                    text = "Her kutucuktaki 'Açıklama' düğmesine basarak görevi okuyabilir veya kutucuğa dokunup adımlara geçebilirsin.",
                    style = MaterialTheme.typography.bodySmall,
                    color = SlateBlueTextSecondary
                )
            }
        }

        // 2x2 Grid of Stage Boxes
        val chunkedRows = stages.mapIndexed { index, stage -> index to stage }.chunked(2)
        chunkedRows.forEachIndexed { rowIdx, rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowItems.forEachIndexed { colIdx, (stageIndex, stage) ->
                    val outcome = outcomeByIndex[stageIndex]
                    val animDelay = (rowIdx * 2 + colIdx) * 70

                    AnimatedVisibility(
                        visible = entered,
                        enter = fadeIn(tween(260, delayMillis = animDelay)) +
                            slideInVertically(
                                animationSpec = tween(280, delayMillis = animDelay, easing = FastOutSlowInEasing),
                                initialOffsetY = { it / 5 }
                            ),
                        modifier = Modifier.weight(1f)
                    ) {
                        StageHubBoxCard(
                            stageIndex = stageIndex,
                            stage = stage,
                            outcome = outcome,
                            onClick = { onSelectStage(stageIndex) },
                            onOpenInfo = { inspectingStage = stageIndex to stage }
                        )
                    }
                }
                if (rowItems.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }

        // Bottom CTA: Disabled info prompt until 4/4 complete, then primary Gestation CTA
        AnimatedContent(
            targetState = allCompleted,
            transitionSpec = {
                (fadeIn(tween(250)) + scaleIn(initialScale = 0.96f, animationSpec = tween(250))) togetherWith
                    fadeOut(tween(180))
            },
            label = "hub_cta_transition"
        ) { readyForBirth ->
            if (readyForBirth) {
                Button(
                    onClick = onStartGestationWait,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp)
                        .testTag("start_gestation_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CobaltBluePrimary,
                        contentColor = OnCobaltBlue
                    )
                ) {
                    Icon(imageVector = Icons.Rounded.AutoAwesome, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Gebeliği Başlat & Doğumu Bekle",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(imageVector = Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                }
            } else {
                Surface(
                    color = LabFrostSurface,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, IceBlueBorder, RoundedCornerShape(16.dp))
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.HourglassTop,
                            contentDescription = null,
                            tint = CobaltBluePrimary,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "Doğum ve gebelik simülasyonunu başlatmak için tüm kutucukları tamamla ($completedCount/${stages.size}).",
                            style = MaterialTheme.typography.bodyMedium,
                            color = SlateBlueTextSecondary
                        )
                    }
                }
            }
        }
        inspectingStage?.let { (idx, stage) ->
            StageBoxExplanationDialog(
                stage = stage,
                onStartStage = {
                    inspectingStage = null
                    onSelectStage(idx)
                },
                onDismiss = { inspectingStage = null }
            )
        }
    }
}

@Composable
private fun StageHubBoxCard(
    stageIndex: Int,
    stage: CloningStage,
    outcome: StageOutcome?,
    onClick: () -> Unit,
    onOpenInfo: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isCompleted = outcome != null
    val borderColor by animateColorAsState(
        targetValue = if (isCompleted) CobaltBluePrimary else IceBlueBorder,
        animationSpec = tween(260),
        label = "hub_card_border_${stage.id}"
    )
    val cardBg by animateColorAsState(
        targetValue = if (isCompleted) CobaltBlueContainer.copy(alpha = 0.62f) else PureWhiteCard,
        animationSpec = tween(260),
        label = "hub_card_bg_${stage.id}"
    )
    val checkScale by animateFloatAsState(
        targetValue = if (isCompleted) 1f else 0.88f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "hub_check_scale_${stage.id}"
    )

    val shortTitle = remember(stage.id) {
        when (stage.stageNumber) {
            1 -> "A Koyunu"
            2 -> "B Koyunu"
            3 -> "Laboratuvar"
            else -> "C Koyunu"
        }
    }

    Surface(
        color = cardBg,
        shape = RoundedCornerShape(20.dp),
        tonalElevation = if (isCompleted) 2.dp else 1.dp,
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .border(if (isCompleted) 1.75.dp else 1.dp, borderColor, RoundedCornerShape(20.dp))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(14.dp))
                    .clickable(onClick = onClick)
                    .testTag("stage_hub_card_$stageIndex"),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = if (isCompleted) CobaltBluePrimary else PaleSkyChamber,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "AŞAMA ${stage.stageNumber}",
                            style = LabMonoStyle,
                            color = if (isCompleted) OnCobaltBlue else CobaltBluePrimary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .background(if (isCompleted) CobaltBluePrimary else IceBlueBorder)
                            .graphicsLayer {
                                scaleX = checkScale
                                scaleY = checkScale
                            }
                    )
                }

                // Stage mini artwork or live Canvas schematic
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(68.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(PaleSkyChamber)
                        .border(1.dp, IceBlueBorder, RoundedCornerShape(12.dp))
                ) {
                    if (stage.illustrationRes != null) {
                        Image(
                            painter = painterResource(id = stage.illustrationRes),
                            contentDescription = stage.title,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            Color.Transparent,
                                            ImageScrimDark.copy(alpha = 0.48f)
                                        )
                                    )
                                )
                        )
                    } else {
                        BiologicalSchematicCanvas(
                            diagramType = stage.diagramType,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = shortTitle,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = InkNavyTextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = stage.roleTag,
                        style = MaterialTheme.typography.labelSmall,
                        color = SlateBlueTextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                if (isCompleted) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(28.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(CobaltBluePrimary),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = OnCobaltBlue,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "Tamamlandı",
                                style = LabMonoStyle,
                                color = OnCobaltBlue,
                                maxLines = 1
                            )
                        }
                    }
                } else {
                    Surface(
                        color = CobaltBlueContainer.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(28.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${stage.steps.size} Adım • Başla",
                                style = LabMonoStyle,
                                color = CobaltBluePrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = CobaltBluePrimary,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                }
            }

            OutlinedButton(
                onClick = onOpenInfo,
                shape = RoundedCornerShape(10.dp),
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("stage_info_button_$stageIndex")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Info,
                    contentDescription = null,
                    modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Açıklama",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun GestationWaitScreen(
    onWaitComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val latestOnComplete by rememberUpdatedState(onWaitComplete)
    val progressAnim = remember { Animatable(0f) }
    var captionIndex by remember { mutableIntStateOf(0) }

    val timelineCaptions = remember {
        listOf(
            "Gün 7 • Blastosist taşıyıcı C koyununun rahmine naklediliyor...",
            "Gün 21 • Zaman geçiyor: Embriyo rahim duvarına tutunuyor...",
            "Gün 60 • Plasenta damarlanıyor, embriyonik kalp atışı güçleniyor...",
            "Gün 115 • Aylar ilerliyor: Fetüs büyüyor ve organlar olgunlaşıyor...",
            "Gün 148 • Gebelik süresi tamamlanıyor, doğum verileri hesaplanıyor..."
        )
    }

    LaunchedEffect(Unit) {
        progressAnim.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 2850, easing = LinearEasing)
        )
        delay(150L)
        latestOnComplete()
    }

    LaunchedEffect(Unit) {
        for (i in 1 until timelineCaptions.size) {
            delay(570L)
            captionIndex = i
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "gestation_orbit")
    val orbitAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "orbit_angle"
    )
    val heartbeatScale by infiniteTransition.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.07f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 550, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "heartbeat_scale"
    )

    val simulatedDay = (1 + (progressAnim.value * 147f)).toInt().coerceIn(1, 148)
    val percent = (progressAnim.value * 100f).toInt().coerceIn(0, 100)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(24.dp),
            tonalElevation = 2.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, CobaltBluePrimary.copy(alpha = 0.25f), RoundedCornerShape(24.dp))
                .testTag("gestation_wait_card")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Surface(
                    color = GeneticAmberContainer,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.border(1.dp, GeneticAmberSecondary.copy(alpha = 0.45f), RoundedCornerShape(50))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Schedule,
                            contentDescription = null,
                            tint = GeneticAmberSecondary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "ZAMAN AKIŞI • BİYOLOJİK SÜREÇ",
                            style = LabMonoStyle,
                            color = GeneticAmberSecondary
                        )
                    }
                }

                Text(
                    text = "Klonlama Anlık Değildir: Gebelik İlerliyor",
                    style = MaterialTheme.typography.headlineSmall,
                    color = InkNavyTextPrimary,
                    textAlign = TextAlign.Center
                )

                // Animated Orbital & Day Counter Ring
                val orbitChamberColor = PaleSkyChamber
                val orbitTrackColor = IceBlueBorder
                val orbitProgressColor = CobaltBluePrimary
                val orbitDotColor = GeneticAmberSecondary
                Box(
                    modifier = Modifier.size(188.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val strokePx = 12.dp.toPx()
                        val radius = size.minDimension / 2f - strokePx
                        drawCircle(
                            color = orbitChamberColor,
                            radius = radius
                        )
                        drawArc(
                            color = orbitTrackColor,
                            startAngle = -90f,
                            sweepAngle = 360f,
                            useCenter = false,
                            style = Stroke(width = strokePx)
                        )
                        drawArc(
                            color = orbitProgressColor,
                            startAngle = -90f,
                            sweepAngle = (progressAnim.value * 360f).coerceIn(8f, 360f),
                            useCenter = false,
                            style = Stroke(width = strokePx, cap = StrokeCap.Round)
                        )

                        // Orbiting cellular marker
                        val rad = Math.toRadians(orbitAngle.toDouble())
                        val markerPos = Offset(
                            x = center.x + (radius * cos(rad)).toFloat(),
                            y = center.y + (radius * sin(rad)).toFloat()
                        )
                        drawCircle(
                            color = orbitDotColor,
                            radius = 7.dp.toPx(),
                            center = markerPos
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.graphicsLayer {
                            scaleX = heartbeatScale
                            scaleY = heartbeatScale
                        }
                    ) {
                        Text(
                            text = "GÜN $simulatedDay",
                            style = MaterialTheme.typography.headlineMedium,
                            color = CobaltBluePrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "/ 148 GÜN",
                            style = LabMonoStyle,
                            color = SlateBlueTextSecondary
                        )
                    }
                }

                // Flowing time-lapse caption ticker
                Surface(
                    color = PaleSkyChamber,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(74.dp)
                        .border(1.dp, IceBlueBorder, RoundedCornerShape(16.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        AnimatedContent(
                            targetState = timelineCaptions[captionIndex],
                            transitionSpec = {
                                (slideInVertically(tween(260)) { it / 2 } + fadeIn(tween(220))) togetherWith
                                    (slideOutVertically(tween(200)) { -it / 2 } + fadeOut(tween(160)))
                            },
                            label = "gestation_caption_ticker"
                        ) { message ->
                            Text(
                                text = message,
                                style = MaterialTheme.typography.bodyLarge,
                                color = InkNavyTextPrimary,
                                textAlign = TextAlign.Center,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

                // Bottom progress indicator bar
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Kültür & Gebelik Simülasyonu",
                            style = MaterialTheme.typography.labelSmall,
                            color = SlateBlueTextSecondary
                        )
                        Text(
                            text = "%$percent",
                            style = LabMonoStyle,
                            color = CobaltBluePrimary
                        )
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(9.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(PaleSkyChamber)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progressAnim.value.coerceIn(0.03f, 1f))
                                .height(9.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(CobaltBluePrimary)
                        )
                    }
                }

                Text(
                    text = "Gerçek koyun klonlamasında (Dolly deneyi dahil) embriyo kültürü ~7 gün, taşıyıcı anne gebeliği ise ~148 gün sürer.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SlateBlueTextSecondary,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
