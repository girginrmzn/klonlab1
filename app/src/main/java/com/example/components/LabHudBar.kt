package com.example.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.engine.GamificationEngine
import com.example.types.CloningGameUiState
import com.example.types.GamePhase
import com.example.ui.theme.CobaltBlueContainer
import com.example.ui.theme.CobaltBluePrimary
import com.example.ui.theme.GeneticAmberSecondary
import com.example.ui.theme.IceBlueBorder
import com.example.ui.theme.InkNavyTextPrimary
import com.example.ui.theme.LabFrostSurface
import com.example.ui.theme.LabMonoStyle
import com.example.ui.theme.OnCobaltBlue
import com.example.ui.theme.PureWhiteCard
import com.example.ui.theme.SkyAzureTertiary
import com.example.ui.theme.SlateBlueTextSecondary

@Composable
fun LabHudBar(
    state: CloningGameUiState,
    onOpenBadges: () -> Unit = {},
    onOpenThemes: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val activeStepIndex = when (val phase = state.phase) {
        is GamePhase.IntroGate -> 0
        is GamePhase.TermQuestion -> 1
        is GamePhase.TermRemediation -> 1
        is GamePhase.StageHub -> 2 + state.stageOutcomes.size.coerceAtMost(3)
        is GamePhase.StagePlay -> 2 + phase.stageIndex
        is GamePhase.StageResolution -> 2 + phase.stageIndex
        is GamePhase.GestationWait -> 5
        is GamePhase.FinalReport -> 6
        is GamePhase.SheepMatching -> 1
        is GamePhase.WeakSpotsQuiz -> 1
        is GamePhase.MockExamPlay -> 2
        is GamePhase.MockExamReport -> 6
        is GamePhase.PocketReels -> 0
        is GamePhase.CloneWorkshop -> 2
    }

    val (phaseTitle, phaseBadge) = when (val phase = state.phase) {
        is GamePhase.IntroGate -> "Klonlama Simülatörü" to "HAZIR"
        is GamePhase.TermQuestion -> "1. Aşama: Bilgi Kapısı" to "${phase.termIndex + 1}/5"
        is GamePhase.TermRemediation -> "1. Aşama: Mini Öğrenme" to "${phase.termIndex + 1}/5"
        is GamePhase.StageHub -> "2. Aşama: Laboratuvar" to "${state.stageOutcomes.size}/4"
        is GamePhase.StagePlay -> "2. Aşama: Uygulama" to "${phase.stageIndex + 1}/4"
        is GamePhase.StageResolution -> "Aşama Sonucu" to "KUTU ${phase.stageIndex + 1}"
        is GamePhase.GestationWait -> "Gebelik & Doğum Akışı" to "CANLI"
        is GamePhase.FinalReport -> "Nihai Klonlama Raporu" to "BİTTİ"
        is GamePhase.SheepMatching -> "Koyun Eşleştirme" to "A/B/C"
        is GamePhase.WeakSpotsQuiz -> "Zayıf Noktalarım" to "TEKRAR"
        is GamePhase.MockExamPlay -> "Süreli Deneme" to "${phase.questionIndex + 1}/10"
        is GamePhase.MockExamReport -> "Deneme Konu Karnesi" to "SONUÇ"
        is GamePhase.PocketReels -> "Cep Bilgi" to "REELS"
        is GamePhase.CloneWorkshop -> "Klon Atölyesi" to "ATÖLYE"
    }

    val avgChoiceScore = if (state.stageOutcomes.isNotEmpty()) {
        "%${state.stageOutcomes.map { it.stageChoiceScore }.average().toInt().coerceAtMost(99)}"
    } else {
        "—"
    }

    val rank = GamificationEngine.rankForXp(state.gamificationProfile.totalXp)
    val badgeSummary = "S${rank.level}•${state.gamificationProfile.unlockedBadgeIds.size}/${GamificationEngine.badges.size}"
    val progressFraction by animateFloatAsState(
        targetValue = (activeStepIndex / 6f).coerceIn(0f, 1f),
        animationSpec = tween(360),
        label = "hud_progress_fraction"
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .border(1.25.dp, IceBlueBorder, RoundedCornerShape(22.dp)),
        color = PureWhiteCard,
        shape = RoundedCornerShape(22.dp),
        tonalElevation = 2.dp,
        shadowElevation = 2.dp
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Subtle themed molecular rings watermark for visual richness
            val primaryColor = CobaltBluePrimary
            val tertiaryColor = SkyAzureTertiary
            val amberColor = GeneticAmberSecondary
            Canvas(
                modifier = Modifier
                    .matchParentSize()
            ) {
                drawRect(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            primaryColor.copy(alpha = 0.08f),
                            Color.Transparent,
                            tertiaryColor.copy(alpha = 0.10f)
                        )
                    )
                )
                val cx = size.width * 0.90f
                val cy = size.height * 0.16f
                drawCircle(
                    color = primaryColor.copy(alpha = 0.09f),
                    radius = size.height * 0.42f,
                    center = Offset(cx, cy),
                    style = Stroke(width = 1.5.dp.toPx())
                )
                drawCircle(
                    color = amberColor.copy(alpha = 0.11f),
                    radius = size.height * 0.24f,
                    center = Offset(cx - size.height * 0.26f, cy + size.height * 0.22f),
                    style = Stroke(width = 1.5.dp.toPx())
                )
                drawCircle(
                    color = tertiaryColor.copy(alpha = 0.16f),
                    radius = 4.dp.toPx(),
                    center = Offset(cx + size.height * 0.12f, cy + size.height * 0.30f)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Row 1: Crisp aligned icon tile + title/badge stack + 48dp palette button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(13.dp))
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(CobaltBluePrimary, SkyAzureTertiary)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Biotech,
                            contentDescription = "KlonLab",
                            tint = OnCobaltBlue,
                            modifier = Modifier.size(23.dp)
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "KlonLab",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = InkNavyTextPrimary,
                                maxLines = 1
                            )
                            Surface(
                                color = CobaltBlueContainer,
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.border(
                                    1.dp,
                                    CobaltBluePrimary.copy(alpha = 0.28f),
                                    RoundedCornerShape(50)
                                )
                            ) {
                                Text(
                                    text = phaseBadge,
                                    style = LabMonoStyle.copy(fontSize = 10.sp),
                                    color = CobaltBluePrimary,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text(
                            text = phaseTitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = SlateBlueTextSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Surface(
                        color = LabFrostSurface,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .border(1.dp, IceBlueBorder, RoundedCornerShape(14.dp))
                    ) {
                        IconButton(
                            onClick = onOpenThemes,
                            modifier = Modifier.testTag("hud_theme_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Palette,
                                contentDescription = "Tema Seçimi ve Widget",
                                tint = CobaltBluePrimary,
                                modifier = Modifier.size(21.dp)
                            )
                        }
                    }
                }

                // Row 2: Strictly symmetrical 4-column stat grid (zero wrapping, identical heights)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    HudStatTile(
                        icon = Icons.Rounded.Psychology,
                        label = "BİLGİ",
                        value = "${state.knowledgeScore}",
                        accent = GeneticAmberSecondary,
                        modifier = Modifier.weight(1f)
                    )
                    HudStatTile(
                        icon = Icons.Rounded.Science,
                        label = "SEÇİM",
                        value = avgChoiceScore,
                        accent = SkyAzureTertiary,
                        modifier = Modifier.weight(1f)
                    )
                    HudStatTile(
                        icon = Icons.Rounded.LocalFireDepartment,
                        label = "SERİ",
                        value = "${state.gamificationProfile.currentDailyStreak}g",
                        accent = GeneticAmberSecondary,
                        modifier = Modifier.weight(1f)
                    )
                    HudStatTile(
                        icon = Icons.Rounded.EmojiEvents,
                        label = "ROZET",
                        value = badgeSummary,
                        accent = CobaltBluePrimary,
                        highlighted = true,
                        onClick = onOpenBadges,
                        modifier = Modifier
                            .weight(1.18f)
                            .testTag("hud_badges_chip")
                    )
                }

                // Row 3: Connected 7-node visual progress rail with live stage & XP readout
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        // Track background
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(4.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(IceBlueBorder)
                        )
                        // Animated filled gradient track
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progressFraction)
                                .height(4.dp)
                                .align(Alignment.CenterStart)
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(CobaltBluePrimary, SkyAzureTertiary)
                                    )
                                )
                        )
                        // Step nodes evenly distributed
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            for (segment in 0..6) {
                                val isDone = segment < activeStepIndex
                                val isCurrent = segment == activeStepIndex
                                val dotSize by animateDpAsState(
                                    targetValue = if (isCurrent) 12.dp else 8.dp,
                                    label = "hud_dot_size_$segment"
                                )
                                val dotColor by animateColorAsState(
                                    targetValue = when {
                                        isCurrent -> GeneticAmberSecondary
                                        isDone -> CobaltBluePrimary
                                        else -> PureWhiteCard
                                    },
                                    label = "hud_dot_color_$segment"
                                )
                                val ringColor = when {
                                    isCurrent -> GeneticAmberSecondary.copy(alpha = 0.35f)
                                    isDone -> CobaltBluePrimary.copy(alpha = 0.25f)
                                    else -> IceBlueBorder
                                }
                                Box(
                                    modifier = Modifier
                                        .size(dotSize)
                                        .clip(CircleShape)
                                        .background(dotColor)
                                        .border(2.dp, ringColor, CircleShape)
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Aşama ${activeStepIndex + 1} / 7",
                            style = LabMonoStyle.copy(fontSize = 10.sp),
                            color = SlateBlueTextSecondary
                        )
                        Text(
                            text = "${state.gamificationProfile.totalXp} XP",
                            style = LabMonoStyle.copy(fontSize = 10.sp),
                            color = CobaltBluePrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HudStatTile(
    icon: ImageVector,
    label: String,
    value: String,
    accent: Color,
    highlighted: Boolean = false,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val bgColor = if (highlighted) CobaltBlueContainer else LabFrostSurface
    val borderColor = if (highlighted) CobaltBluePrimary.copy(alpha = 0.42f) else accent.copy(alpha = 0.28f)
    val baseModifier = modifier
        .height(54.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(bgColor)
        .border(if (highlighted) 1.25.dp else 1.dp, borderColor, RoundedCornerShape(14.dp))
        .let { m -> if (onClick != null) m.clickable(onClick = onClick) else m }

    Column(
        modifier = baseModifier.padding(horizontal = 4.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (highlighted) GeneticAmberSecondary else accent,
                modifier = Modifier.size(13.dp)
            )
            Text(
                text = label,
                style = LabMonoStyle.copy(fontSize = 9.sp),
                color = SlateBlueTextSecondary,
                maxLines = 1,
                softWrap = false
            )
        }
        Text(
            text = value,
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.5.sp),
            fontWeight = FontWeight.Bold,
            color = if (highlighted) CobaltBluePrimary else InkNavyTextPrimary,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis
        )
    }
}
