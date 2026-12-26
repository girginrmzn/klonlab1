package com.example.components

import android.media.AudioAttributes
import android.media.AudioManager
import android.media.MediaPlayer
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material.icons.rounded.SwipeVertical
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.ui.theme.CobaltBlueContainer
import com.example.ui.theme.CobaltBluePrimary
import com.example.ui.theme.GeneticAmberSecondary
import com.example.ui.theme.IceBlueBorder
import com.example.ui.theme.InkNavyTextPrimary
import com.example.ui.theme.LabFrostSurface
import com.example.ui.theme.LabMonoStyle
import com.example.ui.theme.OnCobaltBlue
import com.example.ui.theme.PureWhiteCard
import com.example.ui.theme.SlateBlueTextSecondary
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.sin

private const val INTRO_AUDIO_TOTAL_MS = 44496

private data class IntroWalkthroughScene(
    val id: String,
    val startMs: Int,
    val badge: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val bullets: List<String>,
    val accentHex: Long,
    val showHeroPhoto: Boolean = false
)

// Exact millisecond cues synced to R.raw.audio_intro_walkthrough (44.5s studio narration)
private val introScenes = listOf(
    IntroWalkthroughScene(
        id = "intro_welcome",
        startMs = 0,
        badge = "KLONLAB • TANITIM",
        title = "Klonlamayı Oynayarak Öğren!",
        subtitle = "Dolly’nin hikâyesinden 4 aşamalı laboratuvar deneyine hoş geldin.",
        icon = Icons.Rounded.Biotech,
        bullets = listOf("5 bilgi sorusu", "4 laboratuvar aşaması", "Anında geri bildirim"),
        accentHex = 0xFF2563EB,
        showHeroPhoto = true
    ),
    IntroWalkthroughScene(
        id = "intro_videos",
        startMs = 8100,
        badge = "ADIM 1 • ÖĞREN",
        title = "14 Türkçe Sesli Kısa Video",
        subtitle = "İstediğin hızda izle (1x / 1.25x / 1.5x), izlediklerini tikle takip et.",
        icon = Icons.Rounded.PlayCircle,
        bullets = listOf("Hız ayarı: 1x • 1.25x • 1.5x", "Otomatik ✓ izlenme takibi", "14 videoya Bilgin Rozeti"),
        accentHex = 0xFF0EA5E9
    ),
    IntroWalkthroughScene(
        id = "intro_reels",
        startMs = 17550,
        badge = "YENİ • CEP BİLGİ",
        title = "Kaydırmalık Cep Bilgi Reels",
        subtitle = "Yukarı kaydır, 10-20 saniyede en kritik sınav tüyolarını yakala.",
        icon = Icons.Rounded.SwipeVertical,
        bullets = listOf("50 kısa dikey reel", "Beğen & Kaydet listesi", "Tek dokunuşla tam video"),
        accentHex = 0xFFF59E0B
    ),
    IntroWalkthroughScene(
        id = "intro_games",
        startMs = 25680,
        badge = "ADIM 2 • OYNA & SINAV",
        title = "Eşleştir, Tekrar Et, Denemeye Gir",
        subtitle = "A/B/C koyun eşleştirme, Zayıf Noktalarım ve 3 dakikalık deneme karnesi.",
        icon = Icons.Rounded.AutoAwesome,
        bullets = listOf("A / B / C Koyun Eşleştirme", "Zayıf Noktalarım (+15 XP)", "10 soru • 3 dk deneme"),
        accentHex = 0xFF10B981
    ),
    IntroWalkthroughScene(
        id = "intro_customize",
        startMs = 34450,
        badge = "ADIM 3 • İLERLEME",
        title = "Rozetler, 7 Tema & Widget",
        subtitle = "Günlük serini koru, 12 rozeti topla ve kendi temanı seç.",
        icon = Icons.Rounded.EmojiEvents,
        bullets = listOf("12 özel rozet & seri", "7 yüksek kontrastlı tema", "Ana ekran widget desteği"),
        accentHex = 0xFF8B5CF6
    )
)

private fun introSceneIndexForPosition(posMs: Int): Int {
    var result = 0
    for (i in introScenes.indices) {
        if (posMs >= introScenes[i].startMs) result = i
    }
    return result
}

private fun introSceneEndMs(index: Int): Int {
    return introScenes.getOrNull(index + 1)?.startMs ?: INTRO_AUDIO_TOTAL_MS
}

@Composable
fun AppIntroVideoDialog(
    onFinished: () -> Unit,
    onOpenCepBilgi: (() -> Unit)? = null
) {
    val context = LocalContext.current
    var sceneIndex by remember { mutableIntStateOf(0) }
    var isPlaying by remember { mutableStateOf(true) }
    var isMuted by remember { mutableStateOf(false) }
    var sceneProgress by remember { mutableFloatStateOf(0f) }
    var completed by remember { mutableStateOf(false) }
    var mediaPlayerRef by remember { mutableStateOf<MediaPlayer?>(null) }
    var isPrepared by remember { mutableStateOf(false) }

    val currentScene = introScenes[sceneIndex]
    val accentColor = Color(currentScene.accentHex)

    // Bundled studio voiceover (gapless continuous MediaPlayer across all 5 scenes)
    DisposableEffect(context) {
        var mp: MediaPlayer? = null
        try {
            val audioAttributes = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                .build()
            mp = MediaPlayer.create(
                context,
                R.raw.audio_intro_walkthrough,
                audioAttributes,
                AudioManager.AUDIO_SESSION_ID_GENERATE
            )?.apply {
                setOnCompletionListener {
                    isPlaying = false
                    completed = true
                    sceneIndex = introScenes.lastIndex
                    sceneProgress = 1f
                }
                setVolume(1f, 1f)
                start()
            }
            mediaPlayerRef = mp
            isPrepared = mp != null
        } catch (_: Exception) {
            isPrepared = false
        }
        onDispose {
            isPrepared = false
            mediaPlayerRef = null
            try {
                mp?.stop()
            } catch (_: Exception) { }
            try {
                mp?.release()
            } catch (_: Exception) { }
        }
    }

    // Sync mute and play/pause state safely
    LaunchedEffect(isPlaying, isMuted, mediaPlayerRef, isPrepared) {
        val mp = mediaPlayerRef ?: return@LaunchedEffect
        if (!isPrepared) return@LaunchedEffect
        try {
            val vol = if (isMuted) 0f else 1f
            mp.setVolume(vol, vol)
            if (isPlaying && !mp.isPlaying && !completed) {
                mp.start()
            } else if (!isPlaying && mp.isPlaying) {
                mp.pause()
            }
        } catch (_: Exception) { }
    }

    // Drive smooth scene switching & segmented progress bars directly from audio position
    LaunchedEffect(isPlaying, completed, mediaPlayerRef, isPrepared) {
        if (!isPlaying || completed) return@LaunchedEffect
        while (isPlaying && !completed) {
            val mp = mediaPlayerRef
            if (mp != null && isPrepared) {
                try {
                    val pos = mp.currentPosition.coerceIn(0, INTRO_AUDIO_TOTAL_MS)
                    val idx = introSceneIndexForPosition(pos)
                    if (idx != sceneIndex) sceneIndex = idx
                    val start = introScenes[idx].startMs
                    val end = introSceneEndMs(idx)
                    sceneProgress = ((pos - start).toFloat() / (end - start).coerceAtLeast(500).toFloat()).coerceIn(0f, 1f)
                } catch (_: Exception) { }
            } else {
                // Fallback timer progression if audio fails to load
                val start = introScenes[sceneIndex].startMs
                val end = introSceneEndMs(sceneIndex)
                val step = 50f / (end - start).coerceAtLeast(1000).toFloat()
                val next = (sceneProgress + step).coerceAtMost(1f)
                sceneProgress = next
                if (next >= 1f) {
                    if (sceneIndex < introScenes.lastIndex) {
                        sceneIndex += 1
                        sceneProgress = 0f
                    } else {
                        isPlaying = false
                        completed = true
                    }
                }
            }
            delay(50L)
        }
    }

    fun seekToScene(targetIndex: Int) {
        val clamped = targetIndex.coerceIn(0, introScenes.lastIndex)
        sceneIndex = clamped
        sceneProgress = 0f
        completed = false
        val mp = mediaPlayerRef
        if (mp != null && isPrepared) {
            try {
                mp.seekTo(introScenes[clamped].startMs)
                mp.start()
            } catch (_: Exception) { }
        }
        isPlaying = true
    }

    fun stopAndRun(action: () -> Unit) {
        try {
            mediaPlayerRef?.stop()
        } catch (_: Exception) { }
        action()
    }

    val motion = rememberInfiniteTransition(label = "intro_motion")
    val pulsePhase by motion.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(3600, easing = LinearEasing), RepeatMode.Restart),
        label = "intro_pulse"
    )

    Dialog(
        onDismissRequest = { stopAndRun(onFinished) },
        properties = DialogProperties(usePlatformDefaultWidth = false, dismissOnClickOutside = false)
    ) {
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(28.dp),
            tonalElevation = 6.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 20.dp)
                .border(1.5.dp, IceBlueBorder, RoundedCornerShape(28.dp))
                .testTag("app_intro_video_dialog")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Header + Skip button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "KLONLAB NASIL KULLANILIR?",
                        style = LabMonoStyle,
                        color = CobaltBluePrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Surface(
                        color = LabFrostSurface,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(50))
                            .border(1.dp, IceBlueBorder, RoundedCornerShape(50))
                            .clickable { stopAndRun(onFinished) }
                            .testTag("intro_video_skip_button")
                    ) {
                        Text(
                            text = "Atla →",
                            style = MaterialTheme.typography.labelMedium,
                            color = InkNavyTextPrimary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                        )
                    }
                }

                // Segmented top progress bars
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    introScenes.forEachIndexed { idx, _ ->
                        val fill = when {
                            idx < sceneIndex -> 1f
                            idx == sceneIndex -> sceneProgress
                            else -> 0f
                        }
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(4.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(IceBlueBorder)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(fill)
                                    .height(4.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(accentColor)
                            )
                        }
                    }
                }

                // Animated Video Stage
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(236.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    Color(0xFF0B1220),
                                    accentColor.copy(alpha = 0.72f),
                                    Color(0xFF111827)
                                )
                            )
                        )
                        .clickable {
                            if (completed) {
                                seekToScene(0)
                            } else {
                                isPlaying = !isPlaying
                            }
                        }
                ) {
                    if (currentScene.showHeroPhoto) {
                        Image(
                            painter = painterResource(id = R.drawable.img_lab_hero_1797085290481),
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop,
                            alpha = 0.34f
                        )
                    }

                    // Ambient floating DNA/cell rings animation
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val cx = size.width * 0.5f
                        val cy = size.height * 0.44f
                        val r1 = size.minDimension * (0.28f + 0.04f * sin(pulsePhase * 2f * Math.PI).toFloat())
                        val r2 = size.minDimension * (0.40f + 0.03f * cos(pulsePhase * 2f * Math.PI).toFloat())
                        drawCircle(
                            color = Color.White.copy(alpha = 0.14f),
                            radius = r2,
                            center = Offset(cx, cy),
                            style = Stroke(width = 2.dp.toPx())
                        )
                        drawCircle(
                            color = accentColor.copy(alpha = 0.42f),
                            radius = r1,
                            center = Offset(cx, cy),
                            style = Stroke(width = 3.dp.toPx())
                        )
                        val orbAngle = pulsePhase * 2f * Math.PI
                        val orbX = cx + r1 * cos(orbAngle).toFloat()
                        val orbY = cy + r1 * sin(orbAngle).toFloat()
                        drawCircle(
                            color = Color.White.copy(alpha = 0.9f),
                            radius = 6.dp.toPx(),
                            center = Offset(orbX, orbY)
                        )
                    }

                    AnimatedContent(
                        targetState = currentScene,
                        transitionSpec = {
                            (slideInHorizontally(tween(260)) { it / 4 } + fadeIn(tween(220))) togetherWith
                                (slideOutHorizontally(tween(200)) { -it / 4 } + fadeOut(tween(180)))
                        },
                        modifier = Modifier.fillMaxSize(),
                        label = "intro_scene_content"
                    ) { sc ->
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Surface(
                                color = Color.White.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = sc.badge,
                                    style = LabMonoStyle,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Box(
                                modifier = Modifier
                                    .size(58.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.2f))
                                    .border(1.5.dp, Color.White.copy(alpha = 0.65f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = sc.icon,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = sc.title,
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = sc.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.9f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    if (!isPlaying && !completed) {
                        Surface(
                            color = Color.Black.copy(alpha = 0.55f),
                            shape = CircleShape,
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Pause,
                                contentDescription = "Duraklatıldı",
                                tint = Color.White,
                                modifier = Modifier
                                    .padding(6.dp)
                                    .size(16.dp)
                            )
                        }
                    }
                }

                // Key feature highlights for current scene
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    currentScene.bullets.forEach { bullet ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(LabFrostSurface)
                                .border(1.dp, IceBlueBorder, RoundedCornerShape(12.dp))
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(accentColor)
                            )
                            Text(
                                text = bullet,
                                style = MaterialTheme.typography.bodySmall,
                                color = InkNavyTextPrimary,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                // Transport controls row (48dp touch targets)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { if (sceneIndex > 0) seekToScene(sceneIndex - 1) },
                            enabled = sceneIndex > 0
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.SkipPrevious,
                                contentDescription = "Önceki Sahne",
                                tint = if (sceneIndex > 0) CobaltBluePrimary else SlateBlueTextSecondary.copy(alpha = 0.4f)
                            )
                        }
                        Surface(
                            color = CobaltBlueContainer,
                            shape = CircleShape,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(CircleShape)
                                .clickable {
                                    if (completed) {
                                        seekToScene(0)
                                    } else {
                                        isPlaying = !isPlaying
                                    }
                                }
                                .testTag("intro_video_play_pause_button")
                        ) {
                            Icon(
                                imageVector = when {
                                    completed -> Icons.Rounded.Replay
                                    isPlaying -> Icons.Rounded.Pause
                                    else -> Icons.Rounded.PlayArrow
                                },
                                contentDescription = when {
                                    completed -> "Tekrar Oynat"
                                    isPlaying -> "Duraklat"
                                    else -> "Oynat"
                                },
                                tint = CobaltBluePrimary,
                                modifier = Modifier
                                    .padding(10.dp)
                                    .size(22.dp)
                            )
                        }
                        IconButton(
                            onClick = {
                                if (sceneIndex < introScenes.lastIndex) {
                                    seekToScene(sceneIndex + 1)
                                } else {
                                    try { mediaPlayerRef?.pause() } catch (_: Exception) { }
                                    isPlaying = false
                                    completed = true
                                    sceneProgress = 1f
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.SkipNext,
                                contentDescription = "Sonraki Sahne",
                                tint = CobaltBluePrimary
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "${sceneIndex + 1} / ${introScenes.size}",
                            style = LabMonoStyle,
                            color = SlateBlueTextSecondary
                        )
                        IconButton(
                            onClick = { isMuted = !isMuted },
                            modifier = Modifier.testTag("intro_video_mute_button")
                        ) {
                            Icon(
                                imageVector = if (isMuted) Icons.AutoMirrored.Rounded.VolumeOff else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = if (isMuted) "Sesi Aç" else "Sesi Kapat",
                                tint = if (isMuted) SlateBlueTextSecondary else CobaltBluePrimary
                            )
                        }
                    }
                }

                // Bottom action row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (onOpenCepBilgi != null) {
                        Surface(
                            color = PureWhiteCard,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(14.dp))
                                .border(1.25.dp, GeneticAmberSecondary.copy(alpha = 0.6f), RoundedCornerShape(14.dp))
                                .clickable { stopAndRun(onOpenCepBilgi) }
                                .testTag("intro_open_reels_button")
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.SwipeVertical,
                                    contentDescription = null,
                                    tint = GeneticAmberSecondary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Cep Bilgi",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = InkNavyTextPrimary
                                )
                            }
                        }
                    }
                    Button(
                        onClick = { stopAndRun(onFinished) },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CobaltBluePrimary,
                            contentColor = OnCobaltBlue
                        ),
                        modifier = Modifier
                            .weight(1.2f)
                            .height(50.dp)
                            .testTag("intro_video_start_button")
                    ) {
                        Text(
                            text = if (sceneIndex == introScenes.lastIndex || completed) "Hemen Başla" else "Devam Et",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}
