package com.example.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Fingerprint
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.types.CloningOutcomeTier
import com.example.types.GamificationProfile
import com.example.types.RunGamificationReward
import com.example.types.SimulationResult
import com.example.types.StageOutcome
import com.example.types.VisualDiagramType
import com.example.ui.theme.BioAlertCrimson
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
fun FinalReportScreen(
    result: SimulationResult,
    gamificationProfile: GamificationProfile = GamificationProfile(),
    runReward: RunGamificationReward? = null,
    reviewStageIndex: Int?,
    onOpenBadges: () -> Unit = {},
    onOpenStageReview: (Int?) -> Unit,
    onReplayImproveStrategy: () -> Unit,
    onReplayFromStart: () -> Unit,
    modifier: Modifier = Modifier
) {
    val tierAccent = when (result.outcomeTier) {
        CloningOutcomeTier.HEALTHY_CLONED_LAMB -> SapphireSuccess
        CloningOutcomeTier.LATE_GESTATION_COMPLICATION -> GeneticAmberSecondary
        CloningOutcomeTier.IMPLANTATION_FAILURE -> SkyAzureTertiary
        CloningOutcomeTier.EARLY_EMBRYONIC_ARREST -> BioAlertCrimson
    }

    var reportRevealed by remember(result) { mutableStateOf(false) }
    LaunchedEffect(result) {
        reportRevealed = true
    }
    val animatedComposite by animateFloatAsState(
        targetValue = if (reportRevealed) result.breakdown.compositeScore else 0f,
        animationSpec = tween(durationMillis = 900, easing = FastOutSlowInEasing),
        label = "composite_score_anim"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Simplified, Overlap-Free Outcome Hero Card
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.5.dp, tierAccent.copy(alpha = 0.55f), RoundedCornerShape(24.dp))
        ) {
            Column {
                val isPhotoHero = result.outcomeTier == CloningOutcomeTier.HEALTHY_CLONED_LAMB
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(156.dp)
                        .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                        .background(PaleSkyChamber)
                ) {
                    if (isPhotoHero) {
                        Image(
                            painter = painterResource(id = R.drawable.img_clone_lamb_victory_1797085290841),
                            contentDescription = result.outcomeTier.title,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(Color.Transparent, ImageScrimDark.copy(alpha = 0.72f))
                                    )
                                )
                        )
                    } else {
                        BiologicalSchematicCanvas(
                            diagramType = when (result.outcomeTier) {
                                CloningOutcomeTier.IMPLANTATION_FAILURE -> VisualDiagramType.SHEEP_C_SURROGATE
                                CloningOutcomeTier.LATE_GESTATION_COMPLICATION -> VisualDiagramType.STAGES_BIRTH_OUTCOME
                                else -> VisualDiagramType.LAB_CULTURE
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    val badgeInk = if (tierAccent.luminance() > 0.45f) Color(0xFF0A141A) else Color.White
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = tierAccent,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = result.outcomeTier.badge,
                                style = LabMonoStyle,
                                color = badgeInk,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Surface(
                            color = LabFrostSurface,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.border(1.dp, tierAccent.copy(alpha = 0.4f), RoundedCornerShape(10.dp))
                        ) {
                            Text(
                                text = "Başarı: %${animatedComposite.toInt().coerceAtMost(99)}",
                                style = LabMonoStyle,
                                color = tierAccent,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Text(
                        text = result.outcomeTier.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = InkNavyTextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = result.outcomeTier.summary,
                        style = MaterialTheme.typography.bodyMedium,
                        color = SlateBlueTextSecondary
                    )
                }
            }
        }

        // 2. Gamification Progress Summary
        if (runReward != null) {
            FinalRunGamificationCard(
                profile = gamificationProfile,
                reward = runReward,
                onOpenBadges = onOpenBadges
            )
        }

        // 3. Overlap-Free Genetic Identity Card
        Surface(
            color = GeneticAmberContainer.copy(alpha = 0.50f),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, GeneticAmberSecondary.copy(alpha = 0.45f), RoundedCornerShape(20.dp))
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Fingerprint,
                        contentDescription = null,
                        tint = GeneticAmberSecondary
                    )
                    Text(
                        text = "GENETİK KİMLİK: MAKS. %99 B KOYUNU",
                        style = LabMonoStyle,
                        color = GeneticAmberSecondary
                    )
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(PureWhiteCard)
                        .border(1.dp, IceBlueBorder, RoundedCornerShape(14.dp))
                ) {
                    BiologicalSchematicCanvas(
                        diagramType = VisualDiagramType.GENETIC_INHERITANCE,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Text(
                    text = result.geneticIdentityNote,
                    style = MaterialTheme.typography.bodySmall,
                    color = InkNavyTextPrimary
                )
            }
        }

        // 4. Clean Score Breakdown (Bilgi / Seçim / Şans)
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, IceBlueBorder, RoundedCornerShape(20.dp))
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "PUAN DAĞILIMI",
                    style = LabMonoStyle,
                    color = CobaltBluePrimary
                )
                ContributionBarRow(
                    title = "Bilgi (${result.breakdown.knowledgeScoreRaw}/500)",
                    earned = result.breakdown.knowledgePoints,
                    max = 25f,
                    accent = GeneticAmberSecondary
                )
                ContributionBarRow(
                    title = "Seçim (%${result.breakdown.choiceQualityAverage.toInt().coerceAtMost(99)})",
                    earned = result.breakdown.choicePoints,
                    max = 55f,
                    accent = SkyAzureTertiary
                )
                ContributionBarRow(
                    title = "Şans (×${"%.2f".format(result.breakdown.luckAverageMultiplier)})",
                    earned = result.breakdown.luckPoints,
                    max = 20f,
                    accent = CobaltBluePrimary
                )
            }
        }

        // 5. Compact Stage Summary List (Tap for Detail Dialog)
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, IceBlueBorder, RoundedCornerShape(20.dp))
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "AŞAMA ÖZETİ",
                        style = LabMonoStyle,
                        color = SkyAzureTertiary
                    )
                    Icon(
                        imageVector = Icons.Rounded.TouchApp,
                        contentDescription = "Detay için dokun",
                        tint = SlateBlueTextSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                }

                result.stageOutcomes.forEach { stageOut ->
                    val badgeColor = when {
                        stageOut.bottleneckTriggered -> BioAlertCrimson
                        stageOut.survivedStage -> SapphireSuccess
                        else -> GeneticAmberSecondary
                    }
                    Surface(
                        color = LabFrostSurface,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(12.dp))
                            .border(1.dp, badgeColor.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
                            .clickable { onOpenStageReview(stageOut.stageIndex) }
                            .testTag("stage_summary_card_${stageOut.stageIndex}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = stageOut.stageTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = InkNavyTextPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Sağkalım: %${(stageOut.survivalProbability * 100).toInt().coerceAtMost(99)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SlateBlueTextSecondary
                                )
                            }
                            Surface(
                                color = badgeColor.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = if (stageOut.bottleneckTriggered) "DARBOĞAZ" else if (stageOut.survivedStage) "GEÇTİ" else "RİSKLİ",
                                    style = LabMonoStyle,
                                    color = badgeColor,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // 6. Actions: Return to Home or Improve Strategy
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(
                onClick = onReplayFromStart,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("replay_button"),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CobaltBluePrimary,
                    contentColor = OnCobaltBlue
                )
            ) {
                Icon(imageVector = Icons.Rounded.Home, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Ana Sayfaya Dön",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            OutlinedButton(
                onClick = onReplayImproveStrategy,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("improve_strategy_button"),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(imageVector = Icons.Rounded.Refresh, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Laboratuvara Dön (Stratejiyi İyileştir)",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }

    val reviewOutcome: StageOutcome? = reviewStageIndex?.let { idx ->
        result.stageOutcomes.find { it.stageIndex == idx }
    }
    if (reviewOutcome != null) {
        AlertDialog(
            onDismissRequest = { onOpenStageReview(null) },
            containerColor = PureWhiteCard,
            titleContentColor = CobaltBluePrimary,
            textContentColor = InkNavyTextPrimary,
            title = { Text(reviewOutcome.stageTitle, style = MaterialTheme.typography.titleLarge) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(reviewOutcome.chanceEventSummary, style = MaterialTheme.typography.bodyMedium)
                    reviewOutcome.decisions.forEach { dec ->
                        Text(
                            text = "• ${dec.stepTitle}: ${dec.selectedOption.title} (${dec.selectedOption.choicePoints}p)",
                            style = MaterialTheme.typography.bodyMedium,
                            color = SlateBlueTextSecondary
                        )
                    }
                    Text(
                        text = reviewOutcome.biologicalFeedback,
                        style = MaterialTheme.typography.labelSmall,
                        color = GeneticAmberSecondary
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { onOpenStageReview(null) }) {
                    Text("Kapat", color = CobaltBluePrimary)
                }
            }
        )
    }
}

@Composable
private fun ContributionBarRow(
    title: String,
    earned: Float,
    max: Float,
    accent: Color
) {
    val targetFraction = (earned / max).coerceIn(0f, 1f)
    var barStarted by remember(earned, max) { mutableStateOf(false) }
    LaunchedEffect(earned, max) {
        barStarted = true
    }
    val animatedFraction by animateFloatAsState(
        targetValue = if (barStarted) targetFraction else 0f,
        animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
        label = "contribution_bar_$title"
    )
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = title, style = MaterialTheme.typography.bodySmall, color = InkNavyTextPrimary)
            Text(
                text = "${"%.1f".format(earned)} / ${max.toInt()}",
                style = LabMonoStyle,
                color = accent
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(PaleSkyChamber)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedFraction)
                    .height(8.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(accent)
            )
        }
    }
}
