package com.example.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.WarningAmber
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.types.CloningStage
import com.example.types.StageChoiceOption
import com.example.types.StageDecisionStep
import com.example.types.StageOutcome
import com.example.ui.theme.BioAlertContainer
import com.example.ui.theme.BioAlertCrimson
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

@Composable
fun StagePlayScreen(
    stage: CloningStage,
    stepIndex: Int,
    step: StageDecisionStep,
    selectedOption: StageChoiceOption?,
    onSelectOption: (StageChoiceOption) -> Unit,
    onConfirmStep: () -> Unit,
    onBackStep: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Stage Visual Banner (Generated artwork or animated Canvas microscopy)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(168.dp)
                .clip(RoundedCornerShape(22.dp))
                .border(1.dp, IceBlueBorder, RoundedCornerShape(22.dp))
                .background(PaleSkyChamber)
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
                                    ImageScrimDark.copy(alpha = 0.22f),
                                    ImageScrimDark.copy(alpha = 0.88f)
                                )
                            )
                        )
                )
                StageBannerOverlayText(
                    stage = stage,
                    stepIndex = stepIndex,
                    isLightSurface = false,
                    modifier = Modifier.align(Alignment.BottomStart)
                )
            } else {
                BiologicalSchematicCanvas(
                    diagramType = stage.diagramType,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, PureWhiteCard.copy(alpha = 0.92f))
                            )
                        )
                )
                StageBannerOverlayText(
                    stage = stage,
                    stepIndex = stepIndex,
                    isLightSurface = true,
                    modifier = Modifier.align(Alignment.BottomStart)
                )
            }
        }

        AnimatedContent(
            targetState = step,
            contentKey = { it.id },
            transitionSpec = {
                (slideInHorizontally(
                    animationSpec = tween(280, easing = FastOutSlowInEasing),
                    initialOffsetX = { it / 4 }
                ) + fadeIn(tween(240))) togetherWith
                    (slideOutHorizontally(
                        animationSpec = tween(220, easing = FastOutSlowInEasing),
                        targetOffsetX = { -it / 4 }
                    ) + fadeOut(tween(180)))
            },
            label = "stage_step_transition"
        ) { currentStep ->
            var optionsVisible by remember(currentStep.id, currentStep.options) { mutableStateOf(false) }
            LaunchedEffect(currentStep.id, currentStep.options) {
                optionsVisible = true
            }

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                if (currentStep.isCriticalBottleneck && currentStep.bottleneckLabel != null) {
                    Surface(
                        color = GeneticAmberContainer,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, GeneticAmberSecondary.copy(alpha = 0.55f), RoundedCornerShape(14.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.WarningAmber,
                                contentDescription = null,
                                tint = GeneticAmberSecondary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = currentStep.bottleneckLabel,
                                style = LabMonoStyle,
                                color = GeneticAmberSecondary
                            )
                        }
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "KARAR ADIMI ${stepIndex + 1}/${stage.steps.size} • ${currentStep.title}",
                        style = LabMonoStyle,
                        color = CobaltBluePrimary
                    )
                    Text(
                        text = currentStep.prompt,
                        style = MaterialTheme.typography.titleMedium,
                        color = InkNavyTextPrimary
                    )
                }

                // Choice cards — zero risk labels or risk color coding
                currentStep.options.forEachIndexed { idx, option ->
                    val isSelected = selectedOption?.id == option.id
                    val borderColor by animateColorAsState(
                        targetValue = if (isSelected) CobaltBluePrimary else IceBlueBorder,
                        animationSpec = tween(220),
                        label = "opt_border_$idx"
                    )
                    val containerColor by animateColorAsState(
                        targetValue = if (isSelected) CobaltBlueContainer.copy(alpha = 0.55f) else PureWhiteCard,
                        animationSpec = tween(220),
                        label = "opt_bg_$idx"
                    )
                    val cardScale by animateFloatAsState(
                        targetValue = if (isSelected) 1.015f else 1f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMedium
                        ),
                        label = "opt_scale_$idx"
                    )

                    AnimatedVisibility(
                        visible = optionsVisible,
                        enter = fadeIn(tween(260, delayMillis = idx * 70)) +
                            slideInVertically(
                                animationSpec = tween(280, delayMillis = idx * 70, easing = FastOutSlowInEasing),
                                initialOffsetY = { it / 5 }
                            )
                    ) {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = containerColor,
                            modifier = Modifier
                                .fillMaxWidth()
                                .graphicsLayer {
                                    scaleX = cardScale
                                    scaleY = cardScale
                                }
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(18.dp))
                                .border(if (isSelected) 1.75.dp else 1.dp, borderColor, RoundedCornerShape(18.dp))
                                .clickable { onSelectOption(option) }
                                .testTag("stage_option_$idx")
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = if (isSelected) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                        contentDescription = null,
                                        tint = if (isSelected) CobaltBluePrimary else SlateBlueTextSecondary,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Text(
                                        text = option.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = InkNavyTextPrimary,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                Text(
                                    text = option.scientificSummary,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = SlateBlueTextSecondary
                                )
                            }
                        }
                    }
                }
            }
        }

        // Stochastic Chance Info Strip
        Surface(
            color = LabFrostSurface,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, IceBlueBorder, RoundedCornerShape(14.dp))
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.Casino,
                    contentDescription = null,
                    tint = SkyAzureTertiary,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = stage.chanceFactorExplanation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SlateBlueTextSecondary
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = onBackStep,
                modifier = Modifier
                    .height(54.dp)
                    .testTag("stage_back_step_button"),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = if (stepIndex > 0) "Önceki Adım" else "Aşama Paneline Dön"
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(if (stepIndex > 0) "Geri" else "Kutular")
            }

            AnimatedVisibility(
                visible = selectedOption != null,
                enter = fadeIn(),
                modifier = Modifier.weight(1f)
            ) {
                Button(
                    onClick = onConfirmStep,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("confirm_stage_step_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CobaltBluePrimary,
                        contentColor = OnCobaltBlue
                    )
                ) {
                    Text(
                        text = if (stepIndex == stage.steps.lastIndex) "Aşamayı Simüle Et" else stringResource(R.string.confirm_decision_cta),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(imageVector = Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                }
            }
        }
    }
}

@Composable
private fun StageBannerOverlayText(
    stage: CloningStage,
    stepIndex: Int,
    isLightSurface: Boolean,
    modifier: Modifier = Modifier
) {
    val titleColor = if (isLightSurface) InkNavyTextPrimary else Color.White
    val subColor = if (isLightSurface) SlateBlueTextSecondary else Color.White.copy(alpha = 0.86f)
    val badgeBg = if (isLightSurface) CobaltBlueContainer else CobaltBluePrimary.copy(alpha = 0.88f)
    val badgeText = if (isLightSurface) CobaltBluePrimary else Color.White

    Column(
        modifier = modifier.padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = badgeBg,
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = stage.roleTag,
                    style = LabMonoStyle,
                    color = badgeText,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                stage.steps.forEachIndexed { idx, _ ->
                    Box(
                        modifier = Modifier
                            .size(if (idx == stepIndex) 10.dp else 7.dp)
                            .clip(CircleShape)
                            .background(
                                when {
                                    idx < stepIndex -> CobaltBluePrimary
                                    idx == stepIndex -> GeneticAmberSecondary
                                    else -> IceBlueBorder
                                }
                            )
                    )
                }
            }
        }
        Text(
            text = stage.title,
            style = MaterialTheme.typography.headlineSmall,
            color = titleColor
        )
        Text(
            text = stage.objective,
            style = MaterialTheme.typography.bodyMedium,
            color = subColor
        )
    }
}

@Composable
fun StageResolutionScreen(
    outcome: StageOutcome,
    completedCount: Int,
    totalStages: Int,
    onProceed: () -> Unit,
    modifier: Modifier = Modifier
) {
    val statusAccent = when {
        outcome.bottleneckTriggered -> BioAlertCrimson
        outcome.survivedStage -> SapphireSuccess
        else -> GeneticAmberSecondary
    }

    var revealed by remember(outcome.stageIndex) { mutableStateOf(false) }
    LaunchedEffect(outcome.stageIndex) {
        revealed = true
    }
    val animatedSurvival by animateFloatAsState(
        targetValue = if (revealed) outcome.survivalProbability else 0f,
        animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
        label = "survival_gauge"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        AnimatedVisibility(
            visible = revealed,
            enter = fadeIn(tween(280)) + scaleIn(initialScale = 0.96f, animationSpec = tween(320, easing = FastOutSlowInEasing))
        ) {
            Surface(
                color = PureWhiteCard,
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.5.dp, statusAccent.copy(alpha = 0.55f), RoundedCornerShape(22.dp))
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = outcome.roleTag,
                                style = LabMonoStyle,
                                color = statusAccent
                            )
                            Text(
                                text = outcome.stageTitle,
                                style = MaterialTheme.typography.headlineSmall,
                                color = InkNavyTextPrimary
                            )
                        }

                        // Animated Survival Arc Gauge
                        Box(
                            modifier = Modifier.size(76.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            val sweep = (animatedSurvival * 360f).coerceIn(12f, 356f)
                            val gaugeTrack = IceBlueBorder
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                drawArc(
                                    color = gaugeTrack,
                                    startAngle = -90f,
                                    sweepAngle = 360f,
                                    useCenter = false,
                                    style = Stroke(width = 9f)
                                )
                                drawArc(
                                    color = statusAccent,
                                    startAngle = -90f,
                                    sweepAngle = sweep,
                                    useCenter = false,
                                    style = Stroke(width = 9f, cap = StrokeCap.Round)
                                )
                            }
                            Text(
                                text = "%${(animatedSurvival * 100).toInt().coerceAtMost(99)}",
                                style = LabMonoStyle,
                                color = statusAccent,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        TelemetryMiniCard(
                            label = "SEÇİM KALİTESİ",
                            value = "${outcome.stageChoiceScore.toInt().coerceAtMost(99)} / 99",
                            accent = SkyAzureTertiary,
                            modifier = Modifier.weight(1f)
                        )
                        TelemetryMiniCard(
                            label = "ŞANS ÇARPANI",
                            value = "×${"%.2f".format(outcome.luckMultiplier)}",
                            accent = GeneticAmberSecondary,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Surface(
                        color = LabFrostSurface,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, IceBlueBorder, RoundedCornerShape(14.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Casino,
                                contentDescription = null,
                                tint = GeneticAmberSecondary,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = outcome.chanceEventSummary,
                                style = MaterialTheme.typography.bodyMedium,
                                color = InkNavyTextPrimary
                            )
                        }
                    }

                    Surface(
                        color = if (outcome.bottleneckTriggered) BioAlertContainer else PaleSkyChamber,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, statusAccent.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
                    ) {
                        Text(
                            text = outcome.biologicalFeedback,
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkNavyTextPrimary,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = revealed,
            enter = fadeIn(tween(340, delayMillis = 150)) + expandVertically(tween(320, delayMillis = 150))
        ) {
            Surface(
                color = PureWhiteCard,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, IceBlueBorder, RoundedCornerShape(18.dp))
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "UYGULANAN PROTOKOL ÖZETİ",
                        style = LabMonoStyle,
                        color = SlateBlueTextSecondary
                    )
                    outcome.decisions.forEach { rec ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = rec.stepTitle,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SlateBlueTextSecondary
                                )
                                Text(
                                    text = rec.selectedOption.title,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = InkNavyTextPrimary
                                )
                            }
                            Text(
                                text = "${rec.selectedOption.choicePoints}p",
                                style = LabMonoStyle,
                                color = if (rec.selectedOption.isBottleneckError) BioAlertCrimson else CobaltBluePrimary
                            )
                        }
                    }
                }
            }
        }

        Button(
            onClick = onProceed,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .testTag("next_stage_button"),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = CobaltBluePrimary,
                contentColor = OnCobaltBlue
            )
        ) {
            Icon(imageVector = Icons.Rounded.CheckCircle, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Aşama Paneline Dön ($completedCount/$totalStages ✓)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun TelemetryMiniCard(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(accent.copy(alpha = 0.10f))
            .border(1.dp, accent.copy(alpha = 0.35f), RoundedCornerShape(14.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = SlateBlueTextSecondary)
        Text(text = value, style = MaterialTheme.typography.titleLarge, color = accent)
    }
}
