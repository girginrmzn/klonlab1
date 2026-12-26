package com.example.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.SheepMatchItem
import com.example.data.SheepMatchingData
import com.example.data.SheepRoleTarget
import com.example.ui.theme.BioAlertContainer
import com.example.ui.theme.BioAlertCrimson
import com.example.ui.theme.CobaltBlueContainer
import com.example.ui.theme.CobaltBluePrimary
import com.example.ui.theme.GeneticAmberContainer
import com.example.ui.theme.GeneticAmberSecondary
import com.example.ui.theme.IceBlueBorder
import com.example.ui.theme.InkNavyTextPrimary
import com.example.ui.theme.LabFrostSurface
import com.example.ui.theme.LabMonoStyle
import com.example.ui.theme.LocalKlonLabPalette
import com.example.ui.theme.OnCobaltBlue
import com.example.ui.theme.PureWhiteCard
import com.example.ui.theme.SapphireSuccess
import com.example.ui.theme.SlateBlueTextSecondary

@Composable
fun SheepMatchingGameScreen(
    onRoundComplete: (correctCount: Int, totalCount: Int) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var roundKey by remember { mutableIntStateOf(0) }
    val items = remember(roundKey) { SheepMatchingData.buildShuffledRound(size = 8) }
    var currentIndex by remember(roundKey) { mutableIntStateOf(0) }
    var firstTryCorrect by remember(roundKey) { mutableIntStateOf(0) }
    var streak by remember(roundKey) { mutableIntStateOf(0) }
    var missedThisCard by remember(roundKey) { mutableStateOf(false) }
    var selectedTarget by remember(roundKey) { mutableStateOf<SheepRoleTarget?>(null) }
    var isCurrentMatched by remember(roundKey) { mutableStateOf(false) }
    var feedbackText by remember(roundKey) { mutableStateOf<String?>(null) }
    var feedbackWasCorrect by remember(roundKey) { mutableStateOf(false) }
    var isFinished by remember(roundKey) { mutableStateOf(false) }
    var recordedCompletion by remember(roundKey) { mutableStateOf(false) }

    val palette = LocalKlonLabPalette.current
    val roleTones = remember(palette) {
        mapOf(
            SheepRoleTarget.SHEEP_A to palette.quizTileTones[0],
            SheepRoleTarget.SHEEP_B to palette.quizTileTones[1],
            SheepRoleTarget.SHEEP_C to palette.quizTileTones[2]
        )
    }

    val currentItem: SheepMatchItem = items[currentIndex.coerceIn(0, items.lastIndex)]
    val progress = if (isFinished) 1f else currentIndex.toFloat() / items.size

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Minimal top bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("matching_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Geri",
                    tint = InkNavyTextPrimary
                )
            }
            Text(
                text = "A / B / C EŞLEŞTİRME",
                style = LabMonoStyle,
                color = CobaltBluePrimary,
                fontWeight = FontWeight.Bold
            )
            Surface(
                color = if (streak >= 2) GeneticAmberContainer else CobaltBlueContainer,
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = if (isFinished) "$firstTryCorrect/${items.size}" else "${currentIndex + 1}/${items.size}",
                    style = LabMonoStyle,
                    color = if (streak >= 2) GeneticAmberSecondary else CobaltBluePrimary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }

        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(7.dp)
                .clip(RoundedCornerShape(8.dp)),
            color = CobaltBluePrimary,
            trackColor = IceBlueBorder
        )

        if (!isFinished) {
            // Active Concept Card
            AnimatedContent(
                targetState = currentItem,
                transitionSpec = {
                    (slideInHorizontally(tween(240)) { it / 3 } + fadeIn(tween(200)) + scaleIn(initialScale = 0.96f)) togetherWith
                        (slideOutHorizontally(tween(180)) { -it / 3 } + fadeOut(tween(150)))
                },
                label = "matching_concept_card"
            ) { item ->
                Surface(
                    color = PureWhiteCard,
                    shape = RoundedCornerShape(24.dp),
                    tonalElevation = 2.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.5.dp, IceBlueBorder, RoundedCornerShape(24.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            color = LabFrostSurface,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "BU KAVRAM HANGİ KOYUNA AİT?",
                                style = LabMonoStyle,
                                color = SlateBlueTextSecondary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = item.conceptTitle,
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontSize = 23.sp,
                                lineHeight = 29.sp
                            ),
                            fontWeight = FontWeight.Bold,
                            color = InkNavyTextPrimary,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = item.clue,
                            style = MaterialTheme.typography.bodyMedium,
                            color = SlateBlueTextSecondary,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // Live Streak & Status Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Doğru ilk deneme: $firstTryCorrect",
                    style = MaterialTheme.typography.labelLarge,
                    color = SlateBlueTextSecondary
                )
                if (streak >= 2) {
                    Surface(
                        color = GeneticAmberContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "$streak Seri!",
                            style = LabMonoStyle,
                            color = GeneticAmberSecondary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            // Feedback Banner
            feedbackText?.let { msg ->
                val bgColor by animateColorAsState(
                    targetValue = if (feedbackWasCorrect) CobaltBlueContainer else BioAlertContainer,
                    label = "match_feedback_bg"
                )
                val borderCol = if (feedbackWasCorrect) SapphireSuccess else BioAlertCrimson
                Surface(
                    color = bgColor,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.5.dp, borderCol.copy(alpha = 0.65f), RoundedCornerShape(16.dp))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (feedbackWasCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Close,
                            contentDescription = null,
                            tint = borderCol,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = msg,
                            style = MaterialTheme.typography.bodySmall,
                            color = InkNavyTextPrimary,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Three huge theme-adaptive A / B / C Sheep Bucket Targets
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SheepRoleTarget.entries.forEach { role ->
                    val tone = roleTones[role] ?: palette.quizTileTones[0]
                    val isPicked = selectedTarget == role
                    val isCorrectHighlight = isCurrentMatched && role == currentItem.target
                    val isWrongHighlight = isPicked && !isCurrentMatched && role != currentItem.target

                    Surface(
                        color = when {
                            isCorrectHighlight -> tone.accent.copy(alpha = 0.28f)
                            isWrongHighlight -> BioAlertContainer
                            else -> tone.container
                        },
                        shape = RoundedCornerShape(20.dp),
                        tonalElevation = if (isCorrectHighlight) 3.dp else 1.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(20.dp))
                            .border(
                                width = if (isCorrectHighlight || isWrongHighlight) 2.5.dp else 1.75.dp,
                                color = when {
                                    isCorrectHighlight -> tone.accent
                                    isWrongHighlight -> BioAlertCrimson
                                    else -> tone.border
                                },
                                shape = RoundedCornerShape(20.dp)
                            )
                            .clickable(enabled = !isCurrentMatched) {
                                selectedTarget = role
                                if (role == currentItem.target) {
                                    isCurrentMatched = true
                                    feedbackWasCorrect = true
                                    feedbackText = "Doğru! ${currentItem.explanation}"
                                    if (!missedThisCard) {
                                        firstTryCorrect += 1
                                        streak += 1
                                    } else {
                                        streak = 0
                                    }
                                } else {
                                    missedThisCard = true
                                    streak = 0
                                    feedbackWasCorrect = false
                                    feedbackText = "${role.title} değil — tekrar dene! İpucu: ${currentItem.clue}"
                                }
                            }
                            .testTag("match_target_${role.badge.lowercase()}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(tone.accent.copy(alpha = 0.20f))
                                    .border(2.dp, tone.accent, RoundedCornerShape(14.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = role.badge,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = tone.accent,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${role.title} • ${role.shortSubtitle}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = InkNavyTextPrimary,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "Benzetme: ${role.analogyHint}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SlateBlueTextSecondary
                                )
                            }
                            if (isCorrectHighlight) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = "Doğru",
                                    tint = tone.accent,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                        }
                    }
                }
            }

            if (isCurrentMatched) {
                Button(
                    onClick = {
                        if (currentIndex < items.lastIndex) {
                            currentIndex += 1
                            selectedTarget = null
                            isCurrentMatched = false
                            missedThisCard = false
                            feedbackText = null
                        } else {
                            isFinished = true
                            if (!recordedCompletion) {
                                recordedCompletion = true
                                onRoundComplete(firstTryCorrect, items.size)
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("matching_next_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CobaltBluePrimary,
                        contentColor = OnCobaltBlue
                    )
                ) {
                    Text(
                        text = if (currentIndex < items.lastIndex) "Sonraki Kavram" else "Sonucu Gör",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(imageVector = Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                }
            }
        } else {
            // Summary Result Card
            val xpEarned = if (firstTryCorrect == items.size) 55 else 25 + firstTryCorrect * 3
            val pct = (firstTryCorrect * 100) / items.size

            Surface(
                color = PureWhiteCard,
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.5.dp, CobaltBluePrimary.copy(alpha = 0.35f), RoundedCornerShape(24.dp))
            ) {
                Column(
                    modifier = Modifier.padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(GeneticAmberContainer)
                            .border(2.dp, GeneticAmberSecondary, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = null,
                            tint = GeneticAmberSecondary,
                            modifier = Modifier.size(34.dp)
                        )
                    }
                    Text(
                        text = if (firstTryCorrect == items.size) "Mükemmel Eşleştirme!" else "Tur Tamamlandı!",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = InkNavyTextPrimary,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "İlk denemede $firstTryCorrect / ${items.size} kavramı doğru eşleştirdin (%$pct).",
                        style = MaterialTheme.typography.bodyLarge,
                        color = SlateBlueTextSecondary,
                        textAlign = TextAlign.Center
                    )
                    Surface(
                        color = CobaltBlueContainer,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = "+$xpEarned XP Kazanıldı",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = CobaltBluePrimary,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                    if (firstTryCorrect < items.size) {
                        Text(
                            text = "8/8 hatasız yaparsan “A/B/C Koyun Eşleştirme Ustası” rozeti açılır!",
                            style = MaterialTheme.typography.bodySmall,
                            color = SlateBlueTextSecondary,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onBack,
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                        .testTag("matching_home_button"),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(imageVector = Icons.Rounded.Home, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Ana Sayfa")
                }
                Button(
                    onClick = {
                        roundKey += 1
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                        .testTag("matching_replay_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CobaltBluePrimary,
                        contentColor = OnCobaltBlue
                    )
                ) {
                    Icon(imageVector = Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Tekrar Oyna", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
