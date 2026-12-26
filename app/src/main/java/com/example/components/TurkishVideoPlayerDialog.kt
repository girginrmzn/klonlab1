package com.example.components

import android.media.AudioAttributes
import android.media.AudioManager
import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.types.VideoLesson
import com.example.ui.theme.CobaltBlueContainer
import com.example.ui.theme.CobaltBluePrimary
import com.example.ui.theme.GeneticAmberContainer
import com.example.ui.theme.GeneticAmberSecondary
import com.example.ui.theme.IceBlueBorder
import com.example.ui.theme.InkNavyTextPrimary
import com.example.ui.theme.LabFrostSurface
import com.example.ui.theme.LabMonoStyle
import com.example.ui.theme.OnCobaltBlue
import com.example.ui.theme.PureWhiteCard
import com.example.ui.theme.SapphireSuccess
import com.example.ui.theme.SlateBlueTextSecondary
import kotlinx.coroutines.delay
import java.util.Locale

private enum class TtsStatus { INITIALIZING, READY_TR, FALLBACK_SUBTITLES }

/**
 * Ranks installed Turkish voices so the player automatically picks the most natural,
 * highest-quality neural/WaveNet/HD voice instead of a robotic compact fallback.
 */
private fun rankTurkishVoices(voices: Set<Voice>?): List<Voice> {
    if (voices.isNullOrEmpty()) return emptyList()
    return voices
        .filter { v ->
            val lang = v.locale?.language?.lowercase(Locale.ROOT)
            lang == "tr" || v.name.lowercase(Locale.ROOT).startsWith("tr-tr")
        }
        .sortedByDescending { v ->
            val n = v.name.lowercase(Locale.ROOT)
            var score = when (v.quality) {
                Voice.QUALITY_VERY_HIGH -> 420
                Voice.QUALITY_HIGH -> 320
                Voice.QUALITY_NORMAL -> 160
                else -> 40
            }
            if (n.contains("network") || n.contains("neural") || n.contains("wavenet")) score += 260
            if (n.contains("enhanced") || n.contains("natural") || n.contains("hq")) score += 200
            if (n.contains("tmc") || n.contains("tmb") || n.contains("ama") || n.contains("efu")) score += 90
            if (v.locale?.country.equals("TR", ignoreCase = true)) score += 70
            if (n.contains("legacy") || n.contains("compact") || n.contains("espeak") || n.contains("pico")) score -= 240
            score
        }
        .take(5)
}

private fun splitNaturalSentences(text: String): List<String> {
    return text
        .split(Regex("(?<=[.!?])\\s+"))
        .map { it.trim() }
        .filter { it.isNotEmpty() }
        .ifEmpty { listOf(text) }
}

private fun speakWithNaturalPauses(
    tts: TextToSpeech,
    text: String,
    utterancePrefix: String
) {
    val sentences = splitNaturalSentences(text)
    tts.stop()
    sentences.forEachIndexed { idx, sentence ->
        val queueMode = if (idx == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
        val isLast = idx == sentences.lastIndex
        val uid = if (isLast) "${utterancePrefix}_done" else "${utterancePrefix}_part_$idx"
        tts.speak(sentence, queueMode, null, uid)
        if (!isLast) {
            tts.playSilentUtterance(190L, TextToSpeech.QUEUE_ADD, "${utterancePrefix}_pause_$idx")
        }
    }
}

@Composable
fun TurkishVideoPlayerDialog(
    lesson: VideoLesson,
    onDismiss: () -> Unit,
    primaryActionLabel: String? = null,
    onPrimaryAction: (() -> Unit)? = null,
    isWatched: Boolean = false,
    onVideoCompleted: (String) -> Unit = {}
) {
    val context = LocalContext.current
    var sceneIndex by remember(lesson.id) { mutableIntStateOf(0) }
    var isPlaying by remember(lesson.id) { mutableStateOf(true) }
    var isMuted by remember(lesson.id) { mutableStateOf(false) }
    var isFinished by remember(lesson.id) { mutableStateOf(false) }
    var sceneProgress by remember(lesson.id) { mutableFloatStateOf(0f) }
    var playbackSpeed by remember { mutableFloatStateOf(1f) }
    var hasReportedWatch by remember(lesson.id) { mutableStateOf(isWatched) }
    val latestOnVideoCompleted by rememberUpdatedState(onVideoCompleted)
    var ttsStatus by remember { mutableStateOf(TtsStatus.INITIALIZING) }
    var ttsInstance by remember { mutableStateOf<TextToSpeech?>(null) }
    var availableVoices by remember { mutableStateOf<List<Voice>>(emptyList()) }
    var selectedVoiceIndex by remember { mutableIntStateOf(0) }
    var lastSpokenKey by remember { mutableStateOf("") }
    var ttsDoneToken by remember { mutableIntStateOf(0) }

    val lessonHasStudioAudio = lesson.audioRes != null
    val currentScene = lesson.scenes[sceneIndex.coerceIn(0, lesson.scenes.lastIndex)]
    val latestSceneIndex by rememberUpdatedState(sceneIndex)
    val latestIsPlaying by rememberUpdatedState(isPlaying)
    val latestIsMuted by rememberUpdatedState(isMuted)
    val latestTotalScenes = lesson.scenes.size
    val mainHandler = remember { Handler(Looper.getMainLooper()) }
    var mediaPlayerRef by remember { mutableStateOf<MediaPlayer?>(null) }

    fun sceneStartMs(index: Int): Int {
        val safeIdx = index.coerceIn(0, lesson.scenes.lastIndex)
        return lesson.scenes[safeIdx].startMs.coerceAtLeast(0)
    }

    fun sceneEndMs(index: Int, totalDurMs: Int): Int {
        val safeIdx = index.coerceIn(0, lesson.scenes.lastIndex)
        val fallbackEnd = if (totalDurMs > 0) totalDurMs else lesson.totalDurationMs.coerceAtLeast(1000)
        return if (safeIdx < lesson.scenes.lastIndex) {
            lesson.scenes[safeIdx + 1].startMs.coerceAtLeast(sceneStartMs(safeIdx) + 1)
        } else {
            fallbackEnd.coerceAtLeast(sceneStartMs(safeIdx) + 1)
        }
    }

    fun findSceneIndexForPos(posMs: Int): Int {
        var found = 0
        for (i in lesson.scenes.indices) {
            if (posMs >= lesson.scenes[i].startMs) {
                found = i
            } else {
                break
            }
        }
        return found
    }

    fun seekToScene(index: Int) {
        val safeIdx = index.coerceIn(0, lesson.scenes.lastIndex)
        sceneIndex = safeIdx
        sceneProgress = 0f
        isFinished = false
        isPlaying = true
        lastSpokenKey = ""
        val mp = mediaPlayerRef
        if (lessonHasStudioAudio && mp != null) {
            try {
                mp.seekTo(sceneStartMs(safeIdx))
                if (!mp.isPlaying) mp.start()
            } catch (_: IllegalStateException) { }
        }
    }

    fun advanceSceneOrFinish() {
        if (latestSceneIndex < latestTotalScenes - 1) {
            seekToScene(latestSceneIndex + 1)
        } else {
            sceneProgress = 1f
            isPlaying = false
            isFinished = true
            if (!hasReportedWatch) {
                hasReportedWatch = true
                latestOnVideoCompleted(lesson.id)
            }
        }
    }

    // Initialize TextToSpeech only when the lesson does NOT ship with bundled studio narration
    DisposableEffect(context, lessonHasStudioAudio) {
        if (lessonHasStudioAudio) {
            ttsInstance = null
            onDispose { }
        } else {
            var localTts: TextToSpeech? = null
            localTts = TextToSpeech(context.applicationContext) { status ->
            mainHandler.post {
                if (status == TextToSpeech.SUCCESS) {
                    val trLocale = Locale.forLanguageTag("tr-TR")
                    val result = localTts?.setLanguage(trLocale)
                    val ready = result != TextToSpeech.LANG_MISSING_DATA &&
                        result != TextToSpeech.LANG_NOT_SUPPORTED
                    if (ready) {
                        localTts?.setAudioAttributes(
                            AudioAttributes.Builder()
                                .setUsage(AudioAttributes.USAGE_MEDIA)
                                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                                .build()
                        )
                        val ranked = rankTurkishVoices(localTts?.voices)
                        availableVoices = ranked
                        if (ranked.isNotEmpty()) {
                            localTts?.voice = ranked[0]
                            selectedVoiceIndex = 0
                        }
                        localTts?.setSpeechRate(0.98f)
                        localTts?.setPitch(1.0f)
                        localTts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                            override fun onStart(utteranceId: String?) {}
                            override fun onDone(utteranceId: String?) {
                                mainHandler.post {
                                    val expectedDone = "klonlab_${lesson.id}_${latestSceneIndex}_done"
                                    if (latestIsPlaying && utteranceId == expectedDone) {
                                        ttsDoneToken += 1
                                    }
                                }
                            }
                            @Deprecated("Deprecated in Java")
                            override fun onError(utteranceId: String?) {
                                mainHandler.post {
                                    // If a network voice fails offline, seamlessly fall back to next installed voice
                                    val nextIdx = selectedVoiceIndex + 1
                                    if (nextIdx < availableVoices.size) {
                                        selectedVoiceIndex = nextIdx
                                        localTts?.voice = availableVoices[nextIdx]
                                        lastSpokenKey = ""
                                    } else if (latestIsPlaying) {
                                        ttsDoneToken += 1
                                    }
                                }
                            }
                        })
                        ttsStatus = TtsStatus.READY_TR
                    } else {
                        ttsStatus = TtsStatus.FALLBACK_SUBTITLES
                    }
                } else {
                    ttsStatus = TtsStatus.FALLBACK_SUBTITLES
                }
            }
        }
            ttsInstance = localTts
            onDispose {
                mainHandler.removeCallbacksAndMessages(null)
                localTts.stop()
                localTts.shutdown()
                ttsInstance = null
            }
        }
    }

    // Manage ONE continuous studio MP3 MediaPlayer for the entire lesson
    DisposableEffect(lesson.id, lesson.audioRes) {
        val audioResId = lesson.audioRes
        if (audioResId == null) {
            mediaPlayerRef = null
            onDispose { }
        } else {
            ttsInstance?.stop()
            lastSpokenKey = ""
            val audioAttributes = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                .build()
            val mp = MediaPlayer.create(
                context.applicationContext,
                audioResId,
                audioAttributes,
                AudioManager.AUDIO_SESSION_ID_GENERATE
            )?.apply {
                val vol = if (latestIsMuted) 0f else 1f
                setVolume(vol, vol)
                setOnCompletionListener {
                    mainHandler.post {
                        sceneIndex = lesson.scenes.lastIndex
                        sceneProgress = 1f
                        isPlaying = false
                        isFinished = true
                        if (!hasReportedWatch) {
                            hasReportedWatch = true
                            latestOnVideoCompleted(lesson.id)
                        }
                    }
                }
                if (latestIsPlaying) start()
            }
            mediaPlayerRef = mp
            onDispose {
                try {
                    if (mp?.isPlaying == true) mp.stop()
                } catch (_: IllegalStateException) { }
                mp?.release()
                if (mediaPlayerRef === mp) mediaPlayerRef = null
            }
        }
    }

    // Sync mute state on active MP3 MediaPlayer
    LaunchedEffect(isMuted, mediaPlayerRef) {
        val vol = if (isMuted) 0f else 1f
        try {
            mediaPlayerRef?.setVolume(vol, vol)
        } catch (_: IllegalStateException) { }
    }

    // Sync play/pause state on active MP3 MediaPlayer
    LaunchedEffect(isPlaying, isFinished, mediaPlayerRef) {
        val mp = mediaPlayerRef ?: return@LaunchedEffect
        try {
            if (isPlaying && !isFinished) {
                if (!mp.isPlaying) mp.start()
            } else if (mp.isPlaying) {
                mp.pause()
            }
        } catch (_: IllegalStateException) { }
    }

    // Apply selected playback speed (1x / 1.25x / 1.5x) safely without accidentally resuming paused audio
    LaunchedEffect(playbackSpeed, mediaPlayerRef, ttsInstance) {
        val mp = mediaPlayerRef
        if (mp != null) {
            try {
                val wasPlaying = mp.isPlaying
                mp.playbackParams = mp.playbackParams.setSpeed(playbackSpeed)
                if (!wasPlaying && mp.isPlaying) {
                    mp.pause()
                }
            } catch (_: Exception) { }
        }
        try {
            ttsInstance?.setSpeechRate(0.98f * playbackSpeed)
        } catch (_: Exception) { }
    }

    // Apply selected natural Turkish voice only on lessons WITHOUT bundled studio MP3
    LaunchedEffect(lesson.id, sceneIndex, isPlaying, isMuted, ttsStatus, selectedVoiceIndex, lessonHasStudioAudio) {
        val tts = ttsInstance
        if (lessonHasStudioAudio || !isPlaying || isMuted || ttsStatus != TtsStatus.READY_TR || tts == null) {
            tts?.stop()
            if (!isPlaying || isMuted || lessonHasStudioAudio) lastSpokenKey = ""
            return@LaunchedEffect
        }
        if (availableVoices.isNotEmpty() && selectedVoiceIndex in availableVoices.indices) {
            tts.voice = availableVoices[selectedVoiceIndex]
        }
        val key = "${lesson.id}_${sceneIndex}_$selectedVoiceIndex"
        if (lastSpokenKey != key) {
            lastSpokenKey = key
            speakWithNaturalPauses(
                tts = tts,
                text = currentScene.narrationText,
                utterancePrefix = "klonlab_${lesson.id}_${sceneIndex}"
            )
        }
    }

    LaunchedEffect(ttsDoneToken) {
        if (!lessonHasStudioAudio && ttsDoneToken > 0 && isPlaying && !isMuted && ttsStatus == TtsStatus.READY_TR) {
            delay(420)
            advanceSceneOrFinish()
        }
    }

    // Continuously sync scene visuals, subtitles, and progress bar to the studio MP3 position
    LaunchedEffect(lesson.id, isPlaying, isFinished, lessonHasStudioAudio, mediaPlayerRef) {
        if (!lessonHasStudioAudio || !isPlaying || isFinished) return@LaunchedEffect
        val mp = mediaPlayerRef ?: return@LaunchedEffect
        while (isPlaying && !isFinished) {
            val dur = try { mp.duration } catch (_: IllegalStateException) { 0 }
            val pos = try { mp.currentPosition } catch (_: IllegalStateException) { 0 }
            if (dur > 0) {
                val targetScene = findSceneIndexForPos(pos)
                if (targetScene != sceneIndex) {
                    sceneIndex = targetScene
                }
                val sStart = sceneStartMs(targetScene)
                val sEnd = sceneEndMs(targetScene, dur)
                val span = (sEnd - sStart).coerceAtLeast(1)
                sceneProgress = ((pos - sStart).toFloat() / span).coerceIn(0f, 1f)
            }
            delay(80L)
        }
    }

    // Fallback timer-based progress for TTS / muted subtitle-only lessons
    LaunchedEffect(lesson.id, sceneIndex, isPlaying, isMuted, ttsStatus, lessonHasStudioAudio) {
        if (lessonHasStudioAudio || !isPlaying) return@LaunchedEffect
        val tickMs = 100L
        while (isPlaying && sceneProgress < 1f) {
            val totalMs = currentScene.durationSeconds * 1000L
            delay(tickMs)
            val next = (sceneProgress + tickMs.toFloat() / totalMs).coerceAtMost(1f)
            sceneProgress = next
            if (next >= 1f && (isMuted || ttsStatus != TtsStatus.READY_TR)) {
                advanceSceneOrFinish()
                break
            }
        }
    }

    Dialog(
        onDismissRequest = {
            ttsInstance?.stop()
            onDismiss()
        },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 18.dp)
                .heightIn(max = 720.dp)
                .border(1.dp, IceBlueBorder, RoundedCornerShape(24.dp))
                .testTag("turkish_video_player_dialog")
        ) {
            Column(
                modifier = Modifier
                    .padding(14.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = if (isWatched || isFinished) {
                                "${lesson.category.label} • ${lesson.durationLabel} • İzlendi ✓"
                            } else {
                                "${lesson.category.label} • ${lesson.durationLabel}"
                            },
                            style = LabMonoStyle,
                            color = if (isWatched || isFinished) SapphireSuccess else CobaltBluePrimary
                        )
                        Text(
                            text = lesson.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = InkNavyTextPrimary,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    IconButton(
                        onClick = {
                            ttsInstance?.stop()
                            onDismiss()
                        },
                        modifier = Modifier.testTag("video_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Videoyu Kapat",
                            tint = SlateBlueTextSecondary
                        )
                    }
                }

                // Segmented Scene Timeline
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    lesson.scenes.forEachIndexed { idx, _ ->
                        val frac = when {
                            idx < sceneIndex -> 1f
                            idx == sceneIndex -> sceneProgress
                            else -> 0f
                        }
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(6.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(IceBlueBorder)
                                .clickable {
                                    seekToScene(idx)
                                }
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(frac)
                                    .height(6.dp)
                                    .background(if (idx == sceneIndex) GeneticAmberSecondary else CobaltBluePrimary)
                            )
                        }
                    }
                }

                // Animated Visual Video Stage
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(265.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .border(1.5.dp, CobaltBluePrimary.copy(alpha = 0.28f), RoundedCornerShape(18.dp))
                ) {
                    AnimatedContent(
                        targetState = currentScene,
                        transitionSpec = {
                            (slideInHorizontally(tween(300)) { it / 4 } + fadeIn(tween(240))) togetherWith
                                (slideOutHorizontally(tween(220)) { -it / 4 } + fadeOut(tween(180)))
                        },
                        label = "video_scene_switch"
                    ) { scene ->
                        VideoSceneCanvas(
                            scene = scene,
                            isPlaying = isPlaying,
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.TopCenter)
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = Color(0xCC0F172A),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "${sceneIndex + 1}/${lesson.scenes.size} • ${currentScene.visualBadge}",
                                style = LabMonoStyle,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                            )
                        }
                        Surface(
                            color = when {
                                isMuted -> Color(0xCC475569)
                                lessonHasStudioAudio -> SapphireSuccess.copy(alpha = 0.95f)
                                ttsStatus == TtsStatus.READY_TR -> SapphireSuccess.copy(alpha = 0.92f)
                                else -> Color(0xCC334155)
                            },
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = when {
                                    isMuted -> "Sessiz"
                                    lessonHasStudioAudio -> "Stüdyo Ses"
                                    ttsStatus == TtsStatus.READY_TR -> "Doğal TR Ses"
                                    ttsStatus == TtsStatus.FALLBACK_SUBTITLES -> "Altyazılı"
                                    else -> "Hazırlanıyor"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                            )
                        }
                    }

                    // Live synchronized subtitle caption strip
                    Surface(
                        color = Color(0xD90A1628),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                            .padding(8.dp)
                    ) {
                        Text(
                            text = currentScene.subtitleText,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                        )
                    }
                }

                // Scene Title & Analogy Tag
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = currentScene.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = InkNavyTextPrimary
                    )
                    Surface(
                        color = GeneticAmberContainer,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.border(1.dp, GeneticAmberSecondary.copy(alpha = 0.4f), RoundedCornerShape(10.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lightbulb,
                                contentDescription = null,
                                tint = GeneticAmberSecondary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Benzetme: ${currentScene.analogyTag}",
                                style = MaterialTheme.typography.labelMedium,
                                color = InkNavyTextPrimary,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                // Playback Control Bar (includes natural voice switcher when >1 TR voice is installed)
                Surface(
                    color = LabFrostSurface,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, IceBlueBorder, RoundedCornerShape(16.dp))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 4.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = {
                                if (sceneIndex > 0) {
                                    seekToScene(sceneIndex - 1)
                                }
                            },
                            enabled = sceneIndex > 0,
                            modifier = Modifier.testTag("video_prev_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.SkipPrevious,
                                contentDescription = "Önceki Sahne",
                                tint = if (sceneIndex > 0) CobaltBluePrimary else IceBlueBorder
                            )
                        }

                        Box(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(CobaltBluePrimary)
                                .clickable {
                                    if (isFinished) {
                                        seekToScene(0)
                                    } else {
                                        isPlaying = !isPlaying
                                    }
                                }
                                .testTag("video_play_pause_button"),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = when {
                                    isFinished -> Icons.Rounded.Replay
                                    isPlaying -> Icons.Rounded.Pause
                                    else -> Icons.Rounded.PlayArrow
                                },
                                contentDescription = if (isPlaying) "Duraklat" else "Oynat",
                                tint = OnCobaltBlue,
                                modifier = Modifier.size(26.dp)
                            )
                        }

                        IconButton(
                            onClick = {
                                if (sceneIndex < lesson.scenes.lastIndex) {
                                    seekToScene(sceneIndex + 1)
                                }
                            },
                            enabled = sceneIndex < lesson.scenes.lastIndex,
                            modifier = Modifier.testTag("video_next_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.SkipNext,
                                contentDescription = "Sonraki Sahne",
                                tint = if (sceneIndex < lesson.scenes.lastIndex) CobaltBluePrimary else IceBlueBorder
                            )
                        }

                        if (!lessonHasStudioAudio && availableVoices.size > 1) {
                            IconButton(
                                onClick = {
                                    selectedVoiceIndex = (selectedVoiceIndex + 1) % availableVoices.size
                                    lastSpokenKey = ""
                                },
                                modifier = Modifier.testTag("video_voice_switch_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.RecordVoiceOver,
                                    contentDescription = "Seslendiriciyi Değiştir",
                                    tint = CobaltBluePrimary
                                )
                            }
                        }

                        // Playback speed toggle (1x -> 1.25x -> 1.5x)
                        val speedLabel = when (playbackSpeed) {
                            1.25f -> "1.25x"
                            1.5f -> "1.5x"
                            else -> "1x"
                        }
                        Surface(
                            color = if (playbackSpeed > 1f) CobaltBlueContainer else PureWhiteCard,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(10.dp))
                                .border(
                                    1.dp,
                                    if (playbackSpeed > 1f) CobaltBluePrimary else IceBlueBorder,
                                    RoundedCornerShape(10.dp)
                                )
                                .clickable {
                                    playbackSpeed = when (playbackSpeed) {
                                        1f -> 1.25f
                                        1.25f -> 1.5f
                                        else -> 1f
                                    }
                                }
                                .testTag("video_speed_button")
                        ) {
                            Text(
                                text = speedLabel,
                                style = LabMonoStyle,
                                color = CobaltBluePrimary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp)
                            )
                        }

                        IconButton(
                            onClick = { isMuted = !isMuted },
                            modifier = Modifier.testTag("video_mute_button")
                        ) {
                            Icon(
                                imageVector = if (isMuted) Icons.AutoMirrored.Rounded.VolumeOff else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = if (isMuted) "Sesi Aç" else "Sesi Kapat",
                                tint = if (isMuted) SlateBlueTextSecondary else CobaltBluePrimary
                            )
                        }
                    }
                }

                // Short key takeaway card only (NO transcript inside the app per user request)
                Surface(
                    color = CobaltBlueContainer.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Özet: ${lesson.keyTakeaway}",
                        style = MaterialTheme.typography.bodySmall,
                        color = CobaltBluePrimary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(11.dp)
                    )
                }

                // Footer Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(
                        onClick = {
                            ttsInstance?.stop()
                            onDismiss()
                        }
                    ) {
                        Text("Kapat", color = SlateBlueTextSecondary)
                    }
                    if (primaryActionLabel != null && onPrimaryAction != null) {
                        Button(
                            onClick = {
                                ttsInstance?.stop()
                                onPrimaryAction()
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CobaltBluePrimary,
                                contentColor = OnCobaltBlue
                            )
                        ) {
                            Text(primaryActionLabel, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
