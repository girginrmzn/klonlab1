package com.example.components

import androidx.compose.animation.core.FastOutSlowInEasing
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
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import kotlin.math.cos
import kotlin.math.sin
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.engine.GamificationEngine
import com.example.types.GamificationBadge
import com.example.types.GamificationProfile
import com.example.types.RunGamificationReward
import com.example.types.WerbachDimension
import androidx.compose.ui.graphics.luminance
import com.example.ui.theme.BioAlertCrimson
import com.example.ui.theme.CobaltBlueContainer
import com.example.ui.theme.CobaltBluePrimary
import com.example.ui.theme.GeneticAmberContainer
import com.example.ui.theme.GeneticAmberSecondary
import com.example.ui.theme.IceBlueBorder
import com.example.ui.theme.InkNavyTextPrimary
import com.example.ui.theme.LabFrostSurface
import com.example.ui.theme.LabMonoStyle
import com.example.ui.theme.PaleSkyChamber
import com.example.ui.theme.PureWhiteCard
import com.example.ui.theme.SapphireSuccess
import com.example.ui.theme.SkyAzureContainer
import com.example.ui.theme.SkyAzureTertiary
import com.example.ui.theme.SlateBlueTextSecondary

@Composable
fun CareerStatusBanner(
    profile: GamificationProfile,
    onOpenBadges: () -> Unit,
    modifier: Modifier = Modifier
) {
    val rank = remember(profile.totalXp) { GamificationEngine.rankForXp(profile.totalXp) }
    val progress = remember(profile.totalXp) { GamificationEngine.rankProgressFraction(profile.totalXp) }
    val unlockedCount = profile.unlockedBadgeIds.size
    val totalBadges = GamificationEngine.badges.size

    Surface(
        color = PureWhiteCard,
        shape = RoundedCornerShape(20.dp),
        tonalElevation = 1.dp,
        modifier = modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(20.dp))
            .border(1.dp, CobaltBluePrimary.copy(alpha = 0.30f), RoundedCornerShape(20.dp))
            .clickable(onClick = onOpenBadges)
            .testTag("career_status_banner")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(GeneticAmberContainer)
                            .border(1.dp, GeneticAmberSecondary.copy(alpha = 0.5f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "S${rank.level}",
                            style = LabMonoStyle,
                            color = GeneticAmberSecondary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column {
                        Text(
                            text = "YEREL ARAŞTIRMACI PROFİLİ",
                            style = MaterialTheme.typography.labelSmall,
                            color = SlateBlueTextSecondary
                        )
                        Text(
                            text = rank.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = InkNavyTextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Surface(
                    color = CobaltBlueContainer,
                    shape = RoundedCornerShape(50)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = null,
                            tint = GeneticAmberSecondary,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = "$unlockedCount/$totalBadges Rozet",
                            style = LabMonoStyle,
                            color = CobaltBluePrimary
                        )
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${profile.totalXp} Puan",
                        style = LabMonoStyle,
                        color = CobaltBluePrimary
                    )
                    Text(
                        text = rank.nextLevelXp?.let { "Sonraki seviye: $it Puan" } ?: "Maksimum Unvan",
                        style = MaterialTheme.typography.labelSmall,
                        color = SlateBlueTextSecondary
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(PaleSkyChamber)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(progress.coerceAtLeast(0.04f))
                            .height(7.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(CobaltBluePrimary)
                    )
                }
            }

            if (profile.totalRuns > 0 || profile.currentDailyStreak > 0) {
                Text(
                    text = "Günlük Seri: ${profile.currentDailyStreak} Gün • ${profile.healthyBirthCount} Sağlıklı Klon • ${profile.totalRuns} Tur",
                    style = MaterialTheme.typography.labelSmall,
                    color = SlateBlueTextSecondary
                )
            }
        }
    }
}

@Composable
fun FinalRunGamificationCard(
    profile: GamificationProfile,
    reward: RunGamificationReward,
    onOpenBadges: () -> Unit,
    modifier: Modifier = Modifier
) {
    val targetProgress = remember(profile.totalXp) {
        GamificationEngine.rankProgressFraction(profile.totalXp)
    }
    var animated by remember(reward) { mutableStateOf(false) }
    LaunchedEffect(reward) { animated = true }
    val barFraction by animateFloatAsState(
        targetValue = if (animated) targetProgress else 0f,
        animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
        label = "final_xp_bar"
    )

    Surface(
        color = PureWhiteCard,
        shape = RoundedCornerShape(22.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = if (reward.leveledUp || reward.newlyUnlockedBadges.isNotEmpty()) 1.5.dp else 1.dp,
                color = if (reward.leveledUp) GeneticAmberSecondary else CobaltBluePrimary.copy(alpha = 0.35f),
                shape = RoundedCornerShape(22.dp)
            )
            .testTag("final_gamification_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.MilitaryTech,
                        contentDescription = null,
                        tint = GeneticAmberSecondary,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = "OYUNLAŞTIRMA İLERLEMESİ",
                        style = LabMonoStyle,
                        color = CobaltBluePrimary
                    )
                }
                Surface(
                    color = GeneticAmberContainer,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "+${reward.totalXpEarned} Puan",
                        style = LabMonoStyle,
                        color = GeneticAmberSecondary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            if (reward.leveledUp) {
                Surface(
                    color = CobaltBlueContainer,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, CobaltBluePrimary.copy(alpha = 0.4f), RoundedCornerShape(14.dp))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = CobaltBluePrimary
                        )
                        Column {
                            Text(
                                text = "SEVİYE ATLADIN! (Seviye ${reward.currentRank.level})",
                                style = LabMonoStyle,
                                color = CobaltBluePrimary
                            )
                            Text(
                                text = "Yeni Unvan: ${reward.currentRank.title}",
                                style = MaterialTheme.typography.titleMedium,
                                color = InkNavyTextPrimary
                            )
                        }
                    }
                }
            }

            // Rank progress
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Sv. ${reward.currentRank.level} • ${reward.currentRank.title}",
                        style = MaterialTheme.typography.titleMedium,
                        color = InkNavyTextPrimary
                    )
                    Text(
                        text = reward.currentRank.nextLevelXp?.let { "${profile.totalXp} / $it Puan" }
                            ?: "${profile.totalXp} Puan",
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
                            .fillMaxWidth(barFraction.coerceAtLeast(0.04f))
                            .height(9.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(CobaltBluePrimary)
                    )
                }
            }

            if (reward.newlyUnlockedBadges.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "BU TUR KAZANILAN ROZETLER",
                        style = LabMonoStyle,
                        color = SapphireSuccess
                    )
                    reward.newlyUnlockedBadges.forEach { badge ->
                        Surface(
                            color = SkyAzureContainer,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, SapphireSuccess.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                BadgeArtworkMedallion(
                                    badgeId = badge.id,
                                    unlocked = true,
                                    size = 46.dp
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = badge.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = InkNavyTextPrimary
                                    )
                                    Text(
                                        text = badge.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = SlateBlueTextSecondary
                                    )
                                }
                                Text(
                                    text = "+${badge.xpReward} Puan",
                                    style = LabMonoStyle,
                                    color = GeneticAmberSecondary
                                )
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = reward.nextGoalHint,
                    style = MaterialTheme.typography.bodySmall,
                    color = SlateBlueTextSecondary,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                TextButton(
                    onClick = onOpenBadges,
                    modifier = Modifier.testTag("open_badges_from_report_button")
                ) {
                    Text(
                        text = "Rozetler (${profile.unlockedBadgeIds.size}/${GamificationEngine.badges.size})",
                        color = CobaltBluePrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun GamificationCabinetDialog(
    profile: GamificationProfile,
    onDismiss: () -> Unit,
    onResetProgress: () -> Unit
) {
    val rank = remember(profile.totalXp) { GamificationEngine.rankForXp(profile.totalXp) }
    val progress = remember(profile.totalXp) { GamificationEngine.rankProgressFraction(profile.totalXp) }
    var confirmReset by remember { mutableStateOf(false) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 24.dp)
                .heightIn(max = 680.dp)
                .border(1.dp, IceBlueBorder, RoundedCornerShape(24.dp))
                .testTag("gamification_cabinet_dialog")
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "WERBACH & HUNTER İLERLEME MODELİ",
                            style = LabMonoStyle,
                            color = CobaltBluePrimary
                        )
                        Text(
                            text = "Araştırmacı Kariyeri & Rozetler",
                            style = MaterialTheme.typography.titleLarge,
                            color = InkNavyTextPrimary
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Kapat",
                            tint = SlateBlueTextSecondary
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Rank & XP Card (Dynamics)
                    Surface(
                        color = LabFrostSurface,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, IceBlueBorder, RoundedCornerShape(16.dp))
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
                                    text = "Seviye ${rank.level} • ${rank.title}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = InkNavyTextPrimary
                                )
                                Text(
                                    text = "${profile.totalXp} Puan",
                                    style = LabMonoStyle,
                                    color = CobaltBluePrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(5.dp))
                                    .background(PureWhiteCard)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(progress.coerceAtLeast(0.04f))
                                        .height(8.dp)
                                        .clip(RoundedCornerShape(5.dp))
                                        .background(CobaltBluePrimary)
                                )
                            }
                            Text(
                                text = rank.nextLevelXp?.let {
                                    "Sonraki rütbeye ${(it - profile.totalXp).coerceAtLeast(1)} Puan kaldı"
                                } ?: "En yüksek SCNT unvanına ulaştın!",
                                style = MaterialTheme.typography.labelSmall,
                                color = SlateBlueTextSecondary
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                ProfileStatBox("Günlük Seri", "${profile.currentDailyStreak}g", Modifier.weight(1f))
                                ProfileStatBox("Sağlıklı Klon", "${profile.healthyBirthCount}", Modifier.weight(1f))
                                ProfileStatBox("En İyi Skor", "${profile.bestCompositeScore}", Modifier.weight(1f))
                            }
                        }
                    }

                    Text(
                        text = "ROZET KOLEKSİYONU (${profile.unlockedBadgeIds.size}/${GamificationEngine.badges.size})",
                        style = LabMonoStyle,
                        color = SkyAzureTertiary
                    )

                    GamificationEngine.badges.forEach { badge ->
                        val unlocked = badge.id in profile.unlockedBadgeIds
                        val (cur, target) = GamificationEngine.badgeProgress(badge, profile)
                        BadgeCabinetRow(
                            badge = badge,
                            unlocked = unlocked,
                            currentProgress = cur,
                            targetProgress = target
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (!confirmReset) {
                        TextButton(onClick = { confirmReset = true }) {
                            Text("İlerlemeyi Sıfırla", color = SlateBlueTextSecondary)
                        }
                    } else {
                        TextButton(
                            onClick = {
                                confirmReset = false
                                onResetProgress()
                            }
                        ) {
                            Text("Onayla: Sıfırla", color = BioAlertCrimson, fontWeight = FontWeight.Bold)
                        }
                    }
                    TextButton(onClick = onDismiss) {
                        Text("Kapat", color = CobaltBluePrimary, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileStatBox(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(PureWhiteCard)
            .border(1.dp, IceBlueBorder, RoundedCornerShape(10.dp))
            .padding(horizontal = 8.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = value, style = MaterialTheme.typography.titleMedium, color = CobaltBluePrimary, fontWeight = FontWeight.Bold)
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = SlateBlueTextSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
private fun BadgeCabinetRow(
    badge: GamificationBadge,
    unlocked: Boolean,
    currentProgress: Int,
    targetProgress: Int
) {
    val accent = when (badge.dimension) {
        WerbachDimension.DYNAMICS -> CobaltBluePrimary
        WerbachDimension.MECHANICS -> SkyAzureTertiary
        WerbachDimension.COMPONENTS -> GeneticAmberSecondary
    }
    val progressFrac = if (targetProgress > 0) (currentProgress.toFloat() / targetProgress).coerceIn(0f, 1f) else 0f

    Surface(
        color = if (unlocked) CobaltBlueContainer.copy(alpha = 0.35f) else LabFrostSurface,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = if (unlocked) 1.5.dp else 1.dp,
                color = if (unlocked) SapphireSuccess.copy(alpha = 0.55f) else IceBlueBorder,
                shape = RoundedCornerShape(14.dp)
            )
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BadgeArtworkMedallion(
                badgeId = badge.id,
                unlocked = unlocked,
                size = 54.dp
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = badge.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = InkNavyTextPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = if (unlocked) "Kazanıldı • +${badge.xpReward} Puan" else "+${badge.xpReward} Puan",
                        style = LabMonoStyle,
                        color = if (unlocked) SapphireSuccess else GeneticAmberSecondary
                    )
                }

                Text(
                    text = badge.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = SlateBlueTextSecondary
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = badge.dimension.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = accent
                    )
                    if (!unlocked && targetProgress > 1) {
                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = "$currentProgress / $targetProgress",
                            style = LabMonoStyle,
                            color = SlateBlueTextSecondary
                        )
                    }
                }

                if (!unlocked && targetProgress > 1) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(PureWhiteCard)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progressFrac)
                                .height(5.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(CobaltBluePrimary)
                        )
                    }
                }
            }
        }
    }
}

private data class BadgeVisualSpec(
    val icon: ImageVector,
    val primaryColor: Color,
    val secondaryColor: Color,
    val rimTeeth: Int
)

@Composable
private fun visualSpecForBadge(badgeId: String): BadgeVisualSpec = when (badgeId) {
    "badge_first_gate" -> BadgeVisualSpec(
        icon = Icons.Rounded.School,
        primaryColor = CobaltBluePrimary,
        secondaryColor = SkyAzureTertiary,
        rimTeeth = 8
    )
    "badge_micro_learner" -> BadgeVisualSpec(
        icon = Icons.Rounded.Lightbulb,
        primaryColor = GeneticAmberSecondary,
        secondaryColor = CobaltBluePrimary,
        rimTeeth = 6
    )
    "badge_zero_bottleneck" -> BadgeVisualSpec(
        icon = Icons.Rounded.Biotech,
        primaryColor = SapphireSuccess,
        secondaryColor = SkyAzureTertiary,
        rimTeeth = 10
    )
    "badge_first_lamb" -> BadgeVisualSpec(
        icon = Icons.Rounded.Pets,
        primaryColor = CobaltBluePrimary,
        secondaryColor = GeneticAmberSecondary,
        rimTeeth = 12
    )
    "badge_streak_two" -> BadgeVisualSpec(
        icon = Icons.Rounded.Bolt,
        primaryColor = GeneticAmberSecondary,
        secondaryColor = SkyAzureTertiary,
        rimTeeth = 8
    )
    "badge_triple_lamb" -> BadgeVisualSpec(
        icon = Icons.Rounded.WorkspacePremium,
        primaryColor = SapphireSuccess,
        secondaryColor = CobaltBluePrimary,
        rimTeeth = 12
    )
    "badge_elite_score" -> BadgeVisualSpec(
        icon = Icons.Rounded.EmojiEvents,
        primaryColor = GeneticAmberSecondary,
        secondaryColor = CobaltBluePrimary,
        rimTeeth = 10
    )
    "badge_daily_streak_3" -> BadgeVisualSpec(
        icon = Icons.Rounded.LocalFireDepartment,
        primaryColor = GeneticAmberSecondary,
        secondaryColor = SapphireSuccess,
        rimTeeth = 9
    )
    else -> BadgeVisualSpec(
        icon = Icons.Rounded.MilitaryTech,
        primaryColor = CobaltBluePrimary,
        secondaryColor = SapphireSuccess,
        rimTeeth = 12
    )
}

@Composable
fun BadgeArtworkMedallion(
    badgeId: String,
    unlocked: Boolean,
    size: Dp = 54.dp,
    modifier: Modifier = Modifier
) {
    val spec = visualSpecForBadge(badgeId)
    val basePrimary = if (unlocked) spec.primaryColor else SlateBlueTextSecondary.copy(alpha = 0.42f)
    val baseSecondary = if (unlocked) spec.secondaryColor else IceBlueBorder
    val paleChamber = PaleSkyChamber
    val cardBg = PureWhiteCard
    val borderCol = IceBlueBorder
    val secondaryTextCol = SlateBlueTextSecondary
    val successCol = SapphireSuccess

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            val cx = w / 2f
            val cy = h / 2f
            val outerR = minOf(w, h) * 0.46f
            val innerR = outerR * 0.78f

            // Ribbon tails at the bottom for unlocked badges
            if (unlocked) {
                val leftTail = Path().apply {
                    moveTo(cx - outerR * 0.42f, cy + outerR * 0.55f)
                    lineTo(cx - outerR * 0.62f, h * 0.98f)
                    lineTo(cx - outerR * 0.30f, h * 0.88f)
                    lineTo(cx - outerR * 0.08f, h * 0.98f)
                    lineTo(cx - outerR * 0.05f, cy + outerR * 0.65f)
                    close()
                }
                val rightTail = Path().apply {
                    moveTo(cx + outerR * 0.42f, cy + outerR * 0.55f)
                    lineTo(cx + outerR * 0.62f, h * 0.98f)
                    lineTo(cx + outerR * 0.30f, h * 0.88f)
                    lineTo(cx + outerR * 0.08f, h * 0.98f)
                    lineTo(cx + outerR * 0.05f, cy + outerR * 0.65f)
                    close()
                }
                drawPath(leftTail, color = baseSecondary.copy(alpha = 0.85f))
                drawPath(rightTail, color = basePrimary.copy(alpha = 0.85f))
            }

            // Scalloped polygon seal / medal rim
            val sealPath = Path()
            val points = spec.rimTeeth * 2
            for (i in 0 until points) {
                val angle = (i * Math.PI / spec.rimTeeth) - Math.PI / 2.0
                val r = if (i % 2 == 0) outerR else outerR * 0.88f
                val px = cx + (r * cos(angle)).toFloat()
                val py = cy + (r * sin(angle)).toFloat()
                if (i == 0) sealPath.moveTo(px, py) else sealPath.lineTo(px, py)
            }
            sealPath.close()

            drawPath(
                path = sealPath,
                brush = Brush.linearGradient(
                    colors = if (unlocked) {
                        listOf(basePrimary, baseSecondary)
                    } else {
                        listOf(paleChamber, borderCol)
                    },
                    start = Offset(0f, 0f),
                    end = Offset(w, h)
                )
            )
            drawPath(
                path = sealPath,
                color = if (unlocked) Color.White.copy(alpha = 0.85f) else secondaryTextCol.copy(alpha = 0.30f),
                style = Stroke(width = 1.5.dp.toPx())
            )

            // Inner glowing disc
            drawCircle(
                color = if (unlocked) cardBg.copy(alpha = 0.96f) else cardBg.copy(alpha = 0.72f),
                radius = innerR,
                center = Offset(cx, cy)
            )
            drawCircle(
                color = basePrimary.copy(alpha = if (unlocked) 0.5f else 0.25f),
                radius = innerR * 0.86f,
                center = Offset(cx, cy),
                style = Stroke(width = 1.2.dp.toPx())
            )
        }

        Icon(
            imageVector = spec.icon,
            contentDescription = if (unlocked) "Rozet görseli" else "Kilitli rozet",
            tint = if (unlocked) spec.primaryColor else secondaryTextCol.copy(alpha = 0.45f),
            modifier = Modifier.size(size * 0.44f)
        )

        // Status corner dot (Verified vs Lock)
        val dotInk = if (successCol.luminance() > 0.45f) Color(0xFF0A141A) else Color.White
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .size(size * 0.34f)
                .clip(CircleShape)
                .background(if (unlocked) successCol else cardBg)
                .border(1.dp, if (unlocked) dotInk.copy(alpha = 0.8f) else borderCol, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (unlocked) Icons.Rounded.Verified else Icons.Rounded.Lock,
                contentDescription = if (unlocked) "Kazanıldı" else "Kilitli",
                tint = if (unlocked) dotInk else secondaryTextCol.copy(alpha = 0.75f),
                modifier = Modifier.size(size * 0.20f)
            )
        }
    }
}

