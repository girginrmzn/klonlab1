package com.example.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CloningVideoLibrary
import com.example.types.BiologyTerm
import com.example.types.TermOption
import com.example.types.VideoLesson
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
import com.example.ui.theme.PaleSkyChamber
import com.example.ui.theme.PureWhiteCard
import com.example.ui.theme.QuizTileTone
import com.example.ui.theme.SlateBlueTextSecondary

// Theme-adaptive KlonLab tile styling (original palette, zero Kahoot icons/colors)
private enum class TileBadgeKind { LETTER_A, LETTER_B, LETTER_C, LETTER_D, TRUE_CHECK, FALSE_CROSS }

@Composable
fun TermQuestionScreen(
    term: BiologyTerm,
    questionNumber: Int,
    totalQuestions: Int,
    knowledgeScore: Int,
    selectedOptionId: String?,
    wasRemediated: Boolean,
    onSelectOption: (String) -> Unit,
    onSubmitAnswer: () -> Unit,
    onBack: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val isTrueFalse = term.options.size == 2
    var visible by remember(term.id) { mutableStateOf(false) }
    LaunchedEffect(term.id) { visible = true }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(bottom = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Minimal full-screen top bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("quiz_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Geri",
                    tint = InkNavyTextPrimary
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    color = if (wasRemediated) GeneticAmberContainer else CobaltBlueContainer,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = if (wasRemediated) "TEKRAR • $questionNumber/$totalQuestions" else "$questionNumber / $totalQuestions",
                        style = LabMonoStyle,
                        color = if (wasRemediated) GeneticAmberSecondary else CobaltBluePrimary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
                Surface(
                    color = PureWhiteCard,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.border(1.dp, IceBlueBorder, RoundedCornerShape(50))
                ) {
                    Text(
                        text = "$knowledgeScore P",
                        style = LabMonoStyle,
                        color = InkNavyTextPrimary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }

        // Giant clean Question Block
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(24.dp),
            tonalElevation = 2.dp,
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.46f)
                .border(1.dp, IceBlueBorder, RoundedCornerShape(24.dp))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    color = LabFrostSurface,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = term.difficulty.label,
                        style = LabMonoStyle,
                        color = CobaltBluePrimary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(vertical = 8.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(PaleSkyChamber)
                ) {
                    BiologicalSchematicCanvas(
                        diagramType = term.remediation.diagramType,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Text(
                    text = term.question,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontSize = 20.sp,
                        lineHeight = 26.sp
                    ),
                    color = InkNavyTextPrimary,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Large spacious KlonLab answer tiles with 4 clearly distinct theme-adaptive tones (no Kahoot icons/colors)
        val palette = LocalKlonLabPalette.current
        val tileTones = palette.quizTileTones

        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(tween(220)) + scaleIn(
                initialScale = 0.96f,
                animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMedium)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.50f)
        ) {
            if (isTrueFalse) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    term.options.forEachIndexed { idx, opt ->
                        val isTrueChoice = opt.label.equals("Doğru", ignoreCase = true)
                        val tone = if (isTrueChoice) tileTones[0] else tileTones[1]
                        KlonLabAnswerTile(
                            option = opt,
                            tone = tone,
                            badgeKind = if (isTrueChoice) TileBadgeKind.TRUE_CHECK else TileBadgeKind.FALSE_CROSS,
                            isSelected = selectedOptionId == opt.id,
                            onClick = {
                                onSelectOption(opt.id)
                                onSubmitAnswer()
                            },
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .testTag("term_option_$idx")
                        )
                    }
                }
            } else {
                val badges = listOf(
                    TileBadgeKind.LETTER_A,
                    TileBadgeKind.LETTER_B,
                    TileBadgeKind.LETTER_C,
                    TileBadgeKind.LETTER_D
                )
                val rows = term.options.mapIndexed { idx, opt -> idx to opt }.chunked(2)
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    rows.forEach { rowItems ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            rowItems.forEach { (idx, opt) ->
                                val tone = tileTones.getOrElse(idx % tileTones.size) {
                                    QuizTileTone(CobaltBluePrimary, PureWhiteCard, IceBlueBorder)
                                }
                                KlonLabAnswerTile(
                                    option = opt,
                                    tone = tone,
                                    badgeKind = badges.getOrElse(idx) { TileBadgeKind.LETTER_A },
                                    isSelected = selectedOptionId == opt.id,
                                    onClick = {
                                        onSelectOption(opt.id)
                                        onSubmitAnswer()
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                        .testTag("term_option_$idx")
                                )
                            }
                            if (rowItems.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun KlonLabAnswerTile(
    option: TermOption,
    tone: QuizTileTone,
    badgeKind: TileBadgeKind,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val badgeLabel = when (badgeKind) {
        TileBadgeKind.LETTER_A -> "A"
        TileBadgeKind.LETTER_B -> "B"
        TileBadgeKind.LETTER_C -> "C"
        TileBadgeKind.LETTER_D -> "D"
        TileBadgeKind.TRUE_CHECK -> "D"
        TileBadgeKind.FALSE_CROSS -> "Y"
    }

    Surface(
        color = if (isSelected) tone.accent.copy(alpha = 0.24f) else tone.container,
        shape = RoundedCornerShape(20.dp),
        tonalElevation = if (isSelected) 3.dp else 1.dp,
        shadowElevation = if (isSelected) 4.dp else 1.dp,
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(20.dp))
            .border(
                width = if (isSelected) 3.dp else 1.75.dp,
                color = if (isSelected) tone.accent else tone.border,
                shape = RoundedCornerShape(20.dp)
            )
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(11.dp))
                    .background(tone.accent.copy(alpha = 0.20f))
                    .border(2.dp, tone.accent, RoundedCornerShape(11.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = badgeLabel,
                    style = LabMonoStyle.copy(fontSize = 15.sp),
                    color = tone.accent,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = option.label,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontSize = 15.sp,
                    lineHeight = 20.sp
                ),
                color = InkNavyTextPrimary,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                maxLines = 4,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun TermRemediationScreen(
    term: BiologyTerm,
    wrongFeedback: String?,
    onRetryTerm: () -> Unit,
    watchedVideoIds: Set<String> = emptySet(),
    onVideoCompleted: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val simpleGuide = remember(term.remediation.diagramType) {
        CloningVideoLibrary.simpleGuideFor(term.remediation.diagramType)
    }
    val matchingVideo = remember(term.remediation.diagramType) {
        CloningVideoLibrary.findLessonForDiagram(term.remediation.diagramType)
    }
    var activeVideo by remember { mutableStateOf<VideoLesson?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Friendly, super-simple "Why not?" banner
        Surface(
            color = GeneticAmberContainer,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.5.dp, GeneticAmberSecondary.copy(alpha = 0.55f), RoundedCornerShape(18.dp))
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.Lightbulb,
                    contentDescription = null,
                    tint = GeneticAmberSecondary,
                    modifier = Modifier.size(26.dp)
                )
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "Sorun değil, hemen kolayca öğrenelim!",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = InkNavyTextPrimary
                    )
                    Text(
                        text = if (!wrongFeedback.isNullOrBlank()) wrongFeedback else simpleGuide.plainMeaning,
                        style = MaterialTheme.typography.bodySmall,
                        color = InkNavyTextPrimary
                    )
                }
            }
        }

        // Ultra-clear, visual, everyday-language learning card
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, CobaltBluePrimary.copy(alpha = 0.3f), RoundedCornerShape(22.dp))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = simpleGuide.shortTitle,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = CobaltBluePrimary
                )

                // Big everyday explanation
                Text(
                    text = simpleGuide.plainMeaning,
                    style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 23.sp),
                    color = InkNavyTextPrimary,
                    fontWeight = FontWeight.Medium
                )

                // Analogy highlight box
                Surface(
                    color = CobaltBlueContainer.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "ŞÖYLE DÜŞÜN:",
                            style = LabMonoStyle,
                            color = CobaltBluePrimary
                        )
                        Text(
                            text = simpleGuide.everydayAnalogy,
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkNavyTextPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                // Visual diagram
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(PaleSkyChamber)
                        .border(1.dp, IceBlueBorder, RoundedCornerShape(16.dp))
                        .clickable { activeVideo = matchingVideo }
                ) {
                    BiologicalSchematicCanvas(
                        diagramType = term.remediation.diagramType,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Only 2 ultra-short key bullets
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    simpleGuide.quickBullets.take(2).forEachIndexed { idx, bullet ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(22.dp)
                                    .clip(CircleShape)
                                    .background(CobaltBlueContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${idx + 1}",
                                    style = LabMonoStyle,
                                    color = CobaltBluePrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = bullet,
                                style = MaterialTheme.typography.bodyMedium,
                                color = SlateBlueTextSecondary,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                // Watch narrated Turkish video button right inside the wrong-answer card!
                OutlinedButton(
                    onClick = { activeVideo = matchingVideo },
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("remediation_watch_video_button"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PlayCircle,
                        contentDescription = null,
                        tint = CobaltBluePrimary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Kısa Videosunu İzle (${matchingVideo.durationLabel} • Türkçe Sesli)",
                        color = CobaltBluePrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Big retry CTA (returns to the exact SAME option order!)
        Button(
            onClick = onRetryTerm,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .testTag("retry_term_button"),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = CobaltBluePrimary,
                contentColor = OnCobaltBlue
            )
        ) {
            Icon(imageVector = Icons.Rounded.Refresh, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Anladım, Tekrar Dene",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }

    activeVideo?.let { lesson ->
        TurkishVideoPlayerDialog(
            lesson = lesson,
            onDismiss = { activeVideo = null },
            primaryActionLabel = "Tekrar Dene",
            onPrimaryAction = {
                activeVideo = null
                onRetryTerm()
            },
            isWatched = lesson.id in watchedVideoIds,
            onVideoCompleted = onVideoCompleted
        )
    }
}
