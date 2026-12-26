package com.example.components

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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Timer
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
import androidx.compose.runtime.LaunchedEffect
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
import com.example.data.CloningVideoLibrary
import com.example.types.BiologyTerm
import com.example.types.MockExamSummary
import com.example.types.VideoLesson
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
import com.example.ui.theme.PaleSkyChamber
import com.example.ui.theme.PureWhiteCard
import com.example.ui.theme.QuizTileTone
import com.example.ui.theme.SapphireSuccess
import com.example.ui.theme.SlateBlueTextSecondary
import kotlinx.coroutines.delay

private const val MOCK_EXAM_TOTAL_SECONDS = 180

private fun formatClock(sec: Int): String {
    val s = sec.coerceAtLeast(0)
    val m = s / 60
    val r = s % 60
    return "%02d:%02d".format(m, r)
}

@Composable
fun MockExamPlayScreen(
    term: BiologyTerm,
    questionNumber: Int,
    totalQuestions: Int,
    onAnswer: (optionId: String, elapsedSec: Int) -> Unit,
    onTimeout: (elapsedSec: Int) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var elapsedSec by remember { mutableIntStateOf(0) }
    val remainingSec = (MOCK_EXAM_TOTAL_SECONDS - elapsedSec).coerceAtLeast(0)
    val isUrgent = remainingSec <= 30

    LaunchedEffect(Unit) {
        while (elapsedSec < MOCK_EXAM_TOTAL_SECONDS) {
            delay(1000L)
            elapsedSec += 1
        }
        onTimeout(MOCK_EXAM_TOTAL_SECONDS)
    }

    val palette = LocalKlonLabPalette.current
    val tileTones = palette.quizTileTones
    val isTrueFalse = term.options.size == 2

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(bottom = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Top bar with live countdown timer
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("mock_exam_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Geri",
                    tint = InkNavyTextPrimary
                )
            }

            Surface(
                color = if (isUrgent) BioAlertContainer else GeneticAmberContainer,
                shape = RoundedCornerShape(50),
                modifier = Modifier.border(
                    1.dp,
                    if (isUrgent) BioAlertCrimson else GeneticAmberSecondary.copy(alpha = 0.6f),
                    RoundedCornerShape(50)
                )
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Timer,
                        contentDescription = "Kalan Süre",
                        tint = if (isUrgent) BioAlertCrimson else GeneticAmberSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = formatClock(remainingSec),
                        style = LabMonoStyle,
                        color = if (isUrgent) BioAlertCrimson else GeneticAmberSecondary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Surface(
                color = CobaltBlueContainer,
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = "$questionNumber / $totalQuestions",
                    style = LabMonoStyle,
                    color = CobaltBluePrimary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }

        // Question card
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.45f)
                .border(1.dp, IceBlueBorder, RoundedCornerShape(24.dp))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(color = LabFrostSurface, shape = RoundedCornerShape(50)) {
                    Text(
                        text = "SÜRELİ DENEME • ${term.difficulty.label}",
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
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 19.sp, lineHeight = 25.sp),
                    color = InkNavyTextPrimary,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Theme-adaptive distinct-color big answer tiles
        Box(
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
                        ExamAnswerTile(
                            badge = if (isTrueChoice) "D" else "Y",
                            label = opt.label,
                            tone = if (isTrueChoice) tileTones[0] else tileTones[1],
                            onClick = { onAnswer(opt.id, elapsedSec) },
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .testTag("mock_exam_option_$idx")
                        )
                    }
                }
            } else {
                val labels = listOf("A", "B", "C", "D")
                val rows = term.options.mapIndexed { idx, opt -> idx to opt }.chunked(2)
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    rows.forEach { pair ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEach { (idx, opt) ->
                                ExamAnswerTile(
                                    badge = labels.getOrElse(idx) { "A" },
                                    label = opt.label,
                                    tone = tileTones.getOrElse(idx % tileTones.size) { tileTones[0] },
                                    onClick = { onAnswer(opt.id, elapsedSec) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                        .testTag("mock_exam_option_$idx")
                                )
                            }
                            if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ExamAnswerTile(
    badge: String,
    label: String,
    tone: QuizTileTone,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = tone.container,
        shape = RoundedCornerShape(20.dp),
        tonalElevation = 1.dp,
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(20.dp))
            .border(1.75.dp, tone.border, RoundedCornerShape(20.dp))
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
                    text = badge,
                    style = LabMonoStyle.copy(fontSize = 15.sp),
                    color = tone.accent,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp, lineHeight = 20.sp),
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
fun MockExamReportScreen(
    summary: MockExamSummary,
    watchedVideoIds: Set<String>,
    onVideoCompleted: (String) -> Unit,
    onRetryWeakSpots: () -> Unit,
    onRetakeExam: () -> Unit,
    onHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    var activeVideo by remember { mutableStateOf<VideoLesson?>(null) }
    val pct = if (summary.totalQuestions > 0) (summary.correctCount * 100) / summary.totalQuestions else 0

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Score header card
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.5.dp, CobaltBluePrimary.copy(alpha = 0.35f), RoundedCornerShape(24.dp))
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(58.dp)
                        .clip(CircleShape)
                        .background(CobaltBlueContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.School,
                        contentDescription = null,
                        tint = CobaltBluePrimary,
                        modifier = Modifier.size(30.dp)
                    )
                }
                Text(
                    text = if (summary.timedOut) "Süre Doldu • Sınav Karnesi" else "Deneme Sınavı Karnesi",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = InkNavyTextPrimary,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "${summary.correctCount} / ${summary.totalQuestions} Doğru (%$pct) • Süre: ${formatClock(summary.elapsedSeconds)}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = SlateBlueTextSecondary,
                    textAlign = TextAlign.Center
                )
                Surface(color = CobaltBlueContainer, shape = RoundedCornerShape(50)) {
                    Text(
                        text = "+${summary.xpEarned} XP Kazanıldı",
                        style = LabMonoStyle,
                        color = CobaltBluePrimary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }
        }

        // Per-topic mastery report card
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, IceBlueBorder, RoundedCornerShape(22.dp))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "KONU BAZLI BAŞARI RAPORU",
                    style = LabMonoStyle,
                    color = CobaltBluePrimary,
                    fontWeight = FontWeight.Bold
                )
                summary.topicResults.forEach { topic ->
                    val frac = if (topic.total > 0) topic.correct.toFloat() / topic.total else 0f
                    val isStrong = frac >= 0.7f
                    val statusColor = if (isStrong) SapphireSuccess else GeneticAmberSecondary
                    val lesson = CloningVideoLibrary.findLessonById(topic.suggestedVideoId)

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(LabFrostSurface)
                            .border(1.dp, IceBlueBorder, RoundedCornerShape(14.dp))
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = topic.topicName,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = InkNavyTextPrimary,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = "${topic.correct}/${topic.total} • ${if (isStrong) "Güçlü" else "Tekrar Önerilir"}",
                                style = LabMonoStyle,
                                color = statusColor,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        LinearProgressIndicator(
                            progress = { frac },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = statusColor,
                            trackColor = IceBlueBorder
                        )
                        if (!isStrong && lesson != null) {
                            Row(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable { activeVideo = lesson }
                                    .padding(vertical = 4.dp, horizontal = 4.dp),
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.PlayCircle,
                                    contentDescription = null,
                                    tint = CobaltBluePrimary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "Kısa Videosunu İzle: ${lesson.shortTitle}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = CobaltBluePrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }

        if (summary.wrongQuestionIds.isNotEmpty()) {
            Button(
                onClick = onRetryWeakSpots,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("exam_open_weak_spots_button"),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = GeneticAmberSecondary,
                    contentColor = PureWhiteCard
                )
            ) {
                Text(
                    text = "Yanlışlarımı Tekrar Çöz (${summary.wrongQuestionIds.size} Soru)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = onHome,
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(imageVector = Icons.Rounded.Home, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Ana Sayfa")
            }
            Button(
                onClick = onRetakeExam,
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CobaltBluePrimary,
                    contentColor = OnCobaltBlue
                )
            ) {
                Icon(imageVector = Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Yeni Deneme", fontWeight = FontWeight.Bold)
            }
        }
    }

    activeVideo?.let { lesson ->
        TurkishVideoPlayerDialog(
            lesson = lesson,
            onDismiss = { activeVideo = null },
            isWatched = lesson.id in watchedVideoIds,
            onVideoCompleted = onVideoCompleted
        )
    }
}

@Composable
fun WeakSpotsQuizScreen(
    terms: List<BiologyTerm>,
    currentIndex: Int,
    clearedCount: Int,
    feedback: String?,
    completed: Boolean,
    watchedVideoIds: Set<String>,
    onVideoCompleted: (String) -> Unit,
    onAnswer: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var activeVideo by remember { mutableStateOf<VideoLesson?>(null) }
    val palette = LocalKlonLabPalette.current
    val tileTones = palette.quizTileTones

    if (completed || terms.isEmpty()) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                color = PureWhiteCard,
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.5.dp, SapphireSuccess.copy(alpha = 0.45f), RoundedCornerShape(24.dp))
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = SapphireSuccess,
                        modifier = Modifier.size(56.dp)
                    )
                    Text(
                        text = if (clearedCount > 0) "Zayıf Noktalar Temizlendi!" else "Harika, Zayıf Noktan Yok!",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = InkNavyTextPrimary,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = if (clearedCount > 0) {
                            "$clearedCount soruyu başarıyla pekiştirdin ve +${clearedCount * 15} XP kazandın."
                        } else {
                            "Yanlış yaptığın sorular burada otomatik birikir; istediğin zaman tek dokunuşla tekrar edebilirsin."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = SlateBlueTextSecondary,
                        textAlign = TextAlign.Center
                    )
                    Button(
                        onClick = onBack,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CobaltBluePrimary,
                            contentColor = OnCobaltBlue
                        )
                    ) {
                        Text("Ana Sayfaya Dön", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        return
    }

    val term = terms[currentIndex.coerceIn(0, terms.lastIndex)]
    val matchedVideo = remember(term.remediation.diagramType) {
        CloningVideoLibrary.findLessonForDiagram(term.remediation.diagramType)
    }
    val isTrueFalse = term.options.size == 2

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(bottom = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Geri",
                    tint = InkNavyTextPrimary
                )
            }
            Surface(color = GeneticAmberContainer, shape = RoundedCornerShape(50)) {
                Text(
                    text = "ZAYIF NOKTALAR • ${currentIndex + 1}/${terms.size}",
                    style = LabMonoStyle,
                    color = GeneticAmberSecondary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
            IconButton(onClick = { activeVideo = matchedVideo }) {
                Icon(
                    imageVector = Icons.Rounded.PlayCircle,
                    contentDescription = "Kısa Videosunu İzle",
                    tint = CobaltBluePrimary
                )
            }
        }

        if (!feedback.isNullOrBlank()) {
            Surface(
                color = BioAlertContainer,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, BioAlertCrimson.copy(alpha = 0.55f), RoundedCornerShape(14.dp))
            ) {
                Text(
                    text = feedback,
                    style = MaterialTheme.typography.bodySmall,
                    color = InkNavyTextPrimary,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }
        }

        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.45f)
                .border(1.dp, IceBlueBorder, RoundedCornerShape(24.dp))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .background(PaleSkyChamber)
                ) {
                    BiologicalSchematicCanvas(
                        diagramType = term.remediation.diagramType,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = term.question,
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 19.sp, lineHeight = 25.sp),
                    color = InkNavyTextPrimary,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.48f)
        ) {
            if (isTrueFalse) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    term.options.forEachIndexed { idx, opt ->
                        val isTrueChoice = opt.label.equals("Doğru", ignoreCase = true)
                        ExamAnswerTile(
                            badge = if (isTrueChoice) "D" else "Y",
                            label = opt.label,
                            tone = if (isTrueChoice) tileTones[0] else tileTones[1],
                            onClick = { onAnswer(opt.id) },
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        )
                    }
                }
            } else {
                val labels = listOf("A", "B", "C", "D")
                val rows = term.options.mapIndexed { idx, opt -> idx to opt }.chunked(2)
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    rows.forEach { pair ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEach { (idx, opt) ->
                                ExamAnswerTile(
                                    badge = labels.getOrElse(idx) { "A" },
                                    label = opt.label,
                                    tone = tileTones.getOrElse(idx % tileTones.size) { tileTones[0] },
                                    onClick = { onAnswer(opt.id) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                )
                            }
                            if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }

    activeVideo?.let { lesson ->
        TurkishVideoPlayerDialog(
            lesson = lesson,
            onDismiss = { activeVideo = null },
            isWatched = lesson.id in watchedVideoIds,
            onVideoCompleted = onVideoCompleted
        )
    }
}
