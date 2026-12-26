package com.example.components

import android.media.AudioAttributes
import android.media.AudioManager
import android.media.MediaPlayer
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.PocketReelsData
import com.example.data.ResolvedPocketReel
import com.example.types.VideoLesson
import com.example.ui.theme.LabMonoStyle
import kotlinx.coroutines.delay

@Composable
fun PocketReelsScreen(
    likedReelIds: Set<String>,
    savedReelIds: Set<String>,
    watchedVideoIds: Set<String>,
    onToggleLike: (String) -> Unit,
    onToggleSave: (String) -> Unit,
    onVideoCompleted: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showSavedOnly by remember { mutableStateOf(false) }
    var isMuted by remember { mutableStateOf(false) }
    var isPlaying by remember { mutableStateOf(true) }
    var playbackSpeed by remember { mutableFloatStateOf(1f) }
    var activeFullVideo by remember { mutableStateOf<VideoLesson?>(null) }
    var feedSeed by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var seenInSession by remember { mutableStateOf(setOf<String>()) }
    var shuffleNoticeVisible by remember { mutableStateOf(false) }

    LaunchedEffect(shuffleNoticeVisible) {
        if (shuffleNoticeVisible) {
            delay(1600L)
            shuffleNoticeVisible = false
        }
    }

    val rankedFeed = remember(feedSeed) {
        PocketReelsData.buildRankedFeed(
            seed = feedSeed,
            likedReelIds = likedReelIds,
            savedReelIds = savedReelIds,
            watchedVideoIds = watchedVideoIds,
            recentSeenReelIds = seenInSession
        )
    }

    val reels = remember(showSavedOnly, savedReelIds, rankedFeed) {
        if (showSavedOnly) {
            rankedFeed.filter { it.spec.id in savedReelIds }
        } else {
            rankedFeed
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF070C17))
            .testTag("pocket_reels_screen")
    ) {
        if (reels.isEmpty()) {
            // Friendly empty state for Saved reels filter
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Surface(
                    color = Color.White.copy(alpha = 0.1f),
                    shape = CircleShape,
                    modifier = Modifier.size(72.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.BookmarkBorder,
                            contentDescription = null,
                            tint = Color(0xFFFBBF24),
                            modifier = Modifier.size(34.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Henüz kayıtlı reel yok",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Beğendiğin kısa bilgileri sağdaki yer imi simgesiyle kaydedip sınav öncesi hızla tekrar edebilirsin.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.78f),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(18.dp))
                Button(
                    onClick = { showSavedOnly = false },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF38BDF8),
                        contentColor = Color(0xFF07111F)
                    )
                ) {
                    Text("Tüm Reels’i Gör", fontWeight = FontWeight.Bold)
                }
            }
        } else {
            val pagerState = rememberPagerState(
                initialPage = 0,
                pageCount = { reels.size }
            )
            // Keep playback active and track viewed clips so the next shuffle prioritizes unseen ones
            LaunchedEffect(feedSeed, showSavedOnly) {
                if (pagerState.currentPage != 0) {
                    pagerState.scrollToPage(0)
                }
            }
            LaunchedEffect(pagerState.currentPage, showSavedOnly, reels) {
                reels.getOrNull(pagerState.currentPage)?.let { current ->
                    if (current.spec.id !in seenInSession) {
                        seenInSession = seenInSession + current.spec.id
                    }
                }
                if (activeFullVideo == null) {
                    isPlaying = true
                }
            }

            VerticalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("pocket_reels_pager")
            ) { page ->
                val reel = reels[page]
                val isCurrentPage = pagerState.currentPage == page
                val effectivePlaying = isCurrentPage && isPlaying && activeFullVideo == null

                PocketReelPageItem(
                    reel = reel,
                    pageIndex = page,
                    totalPages = reels.size,
                    isLiked = reel.spec.id in likedReelIds,
                    isSaved = reel.spec.id in savedReelIds,
                    isPlaying = effectivePlaying,
                    isPausedByUser = isCurrentPage && !isPlaying,
                    isMuted = isMuted,
                    playbackSpeed = playbackSpeed,
                    isActivePage = isCurrentPage,
                    onTapTogglePlay = {
                        if (isCurrentPage) isPlaying = !isPlaying
                    },
                    onToggleLike = { onToggleLike(reel.spec.id) },
                    onToggleSave = { onToggleSave(reel.spec.id) },
                    onToggleMute = { isMuted = !isMuted },
                    onCycleSpeed = {
                        playbackSpeed = when (playbackSpeed) {
                            1f -> 1.25f
                            1.25f -> 1.5f
                            else -> 1f
                        }
                    },
                    onOpenFullVideo = {
                        isPlaying = false
                        activeFullVideo = reel.lesson
                    }
                )
            }
        }

        // Floating top bar: Back + Tümü / Kaydedilenler filter pills
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(horizontal = 10.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                color = Color.Black.copy(alpha = 0.45f),
                shape = CircleShape
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("pocket_reels_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Geri",
                        tint = Color.White
                    )
                }
            }

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(Color.Black.copy(alpha = 0.45f))
                    .border(1.dp, Color.White.copy(alpha = 0.18f), RoundedCornerShape(50))
                    .padding(3.dp),
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                ReelFilterPill(
                    label = "Tümü (${PocketReelsData.totalCount})",
                    selected = !showSavedOnly,
                    onClick = { showSavedOnly = false },
                    tag = "reels_filter_all"
                )
                ReelFilterPill(
                    label = "Kayıtlı (${savedReelIds.size})",
                    selected = showSavedOnly,
                    onClick = { showSavedOnly = true },
                    tag = "reels_filter_saved"
                )
            }

            Surface(
                color = Color.Black.copy(alpha = 0.45f),
                shape = CircleShape
            ) {
                IconButton(
                    onClick = {
                        // Eğer 50 videonun neredeyse tamamı görüldüyse hafızayı sıfırla ki taze dönsün
                        if (seenInSession.size >= PocketReelsData.totalCount - 3) {
                            seenInSession = emptySet()
                        }
                        feedSeed = System.nanoTime()
                        shuffleNoticeVisible = true
                    },
                    modifier = Modifier.testTag("pocket_reels_shuffle_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Shuffle,
                        contentDescription = "Yeni Sıra Öner",
                        tint = Color(0xFF38BDF8)
                    )
                }
            }
        }

        AnimatedVisibility(
            visible = shuffleNoticeVisible,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(top = 66.dp)
        ) {
            Surface(
                color = Color(0xFF0F172A).copy(alpha = 0.9f),
                shape = RoundedCornerShape(50),
                modifier = Modifier.border(1.dp, Color(0xFF38BDF8).copy(alpha = 0.55f), RoundedCornerShape(50))
            ) {
                Text(
                    text = "Akıllı akış yenilendi • Yeni sıra!",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                )
            }
        }
    }

    activeFullVideo?.let { lesson ->
        TurkishVideoPlayerDialog(
            lesson = lesson,
            onDismiss = {
                activeFullVideo = null
                isPlaying = true
            },
            isWatched = lesson.id in watchedVideoIds,
            onVideoCompleted = onVideoCompleted
        )
    }
}

@Composable
private fun ReelFilterPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    tag: String
) {
    Surface(
        color = if (selected) Color.White else Color.Transparent,
        shape = RoundedCornerShape(50),
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(50))
            .clickable(onClick = onClick)
            .testTag(tag)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = if (selected) Color(0xFF0A101E) else Color.White.copy(alpha = 0.88f),
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
        )
    }
}

@Composable
private fun PocketReelPageItem(
    reel: ResolvedPocketReel,
    pageIndex: Int,
    totalPages: Int,
    isLiked: Boolean,
    isSaved: Boolean,
    isPlaying: Boolean,
    isPausedByUser: Boolean,
    isMuted: Boolean,
    playbackSpeed: Float,
    isActivePage: Boolean,
    onTapTogglePlay: () -> Unit,
    onToggleLike: () -> Unit,
    onToggleSave: () -> Unit,
    onToggleMute: () -> Unit,
    onCycleSpeed: () -> Unit,
    onOpenFullVideo: () -> Unit
) {
    val context = LocalContext.current
    var clipProgress by remember(reel.spec.id) { mutableFloatStateOf(0f) }
    var mediaPlayerRef by remember(reel.spec.id) { mutableStateOf<MediaPlayer?>(null) }
    var isPrepared by remember(reel.spec.id) { mutableStateOf(false) }

    val latestIsPlaying by rememberUpdatedState(isPlaying)
    val latestIsMuted by rememberUpdatedState(isMuted)
    val latestSpeed by rememberUpdatedState(playbackSpeed)

    // Prepare real studio audio clip for the active reel only (releases cleanly on swipe away)
    DisposableEffect(reel.spec.id, isActivePage) {
        val audioRes = reel.lesson.audioRes
        var mp: MediaPlayer? = null
        if (isActivePage && audioRes != null) {
            try {
                val audioAttributes = AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()
                mp = MediaPlayer.create(
                    context,
                    audioRes,
                    audioAttributes,
                    AudioManager.AUDIO_SESSION_ID_GENERATE
                )?.apply {
                    val vol = if (latestIsMuted) 0f else 1f
                    setVolume(vol, vol)
                    seekTo(reel.startMs)
                    try {
                        playbackParams = playbackParams.setSpeed(latestSpeed)
                    } catch (_: Exception) { }
                    if (latestIsPlaying) {
                        start()
                    } else {
                        pause()
                    }
                }
                mediaPlayerRef = mp
                isPrepared = mp != null
            } catch (_: Exception) {
                isPrepared = false
            }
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

    // React to play/pause, mute, and speed changes cleanly
    LaunchedEffect(isPlaying, isMuted, playbackSpeed, mediaPlayerRef, isPrepared) {
        val mp = mediaPlayerRef ?: return@LaunchedEffect
        if (!isPrepared) return@LaunchedEffect
        try {
            val vol = if (isMuted) 0f else 1f
            mp.setVolume(vol, vol)
            val wasPlaying = mp.isPlaying
            mp.playbackParams = mp.playbackParams.setSpeed(playbackSpeed)
            if (isPlaying && !wasPlaying) {
                mp.start()
            } else if (!isPlaying && mp.isPlaying) {
                mp.pause()
            }
        } catch (_: Exception) { }
    }

    // Smooth clip progress bar + seamless looping from startMs..endMs
    LaunchedEffect(isActivePage, isPlaying, mediaPlayerRef, isPrepared, reel.spec.id) {
        if (!isActivePage) {
            clipProgress = 0f
            return@LaunchedEffect
        }
        val durationMs = (reel.endMs - reel.startMs).coerceAtLeast(1000)
        while (isPlaying) {
            val mp = mediaPlayerRef
            if (mp != null && isPrepared) {
                try {
                    val pos = mp.currentPosition
                    if (pos >= reel.endMs - 80 || (!mp.isPlaying && pos >= reel.endMs - 500)) {
                        mp.seekTo(reel.startMs)
                        mp.start()
                        clipProgress = 0f
                    } else {
                        clipProgress = ((pos - reel.startMs).toFloat() / durationMs.toFloat()).coerceIn(0f, 1f)
                    }
                } catch (_: Exception) { }
            } else {
                clipProgress = (clipProgress + 60f / durationMs.toFloat()).let { if (it >= 1f) 0f else it }
            }
            delay(60L)
        }
    }

    val likeScale by animateFloatAsState(
        targetValue = if (isLiked) 1.15f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "reel_like_scale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0A1222),
                        reel.spec.accentColor.copy(alpha = 0.24f),
                        Color(0xFF060B15)
                    )
                )
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onTapTogglePlay
            )
    ) {
        // Center animated visual stage (reusing KlonLab's animated biology scenes + Ken Burns photos)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(top = 66.dp, bottom = 190.dp, start = 14.dp, end = 74.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                color = Color(0xFF0E1729),
                shape = RoundedCornerShape(26.dp),
                shadowElevation = 8.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(310.dp)
                    .border(1.5.dp, reel.spec.accentColor.copy(alpha = 0.5f), RoundedCornerShape(26.dp))
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    VideoSceneCanvas(
                        scene = reel.scene,
                        isPlaying = isPlaying,
                        modifier = Modifier.fillMaxSize()
                    )
                    // Subtle accent vignette
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        Color.Black.copy(alpha = 0.25f)
                                    )
                                )
                            )
                    )
                    // Duration pill inside stage corner
                    Surface(
                        color = Color.Black.copy(alpha = 0.58f),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp)
                    ) {
                        Text(
                            text = reel.durationLabel,
                            style = LabMonoStyle,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                    // Centered paused feedback overlay
                    androidx.compose.animation.AnimatedVisibility(
                        visible = isPausedByUser,
                        enter = fadeIn(),
                        exit = fadeOut(),
                        modifier = Modifier.align(Alignment.Center)
                    ) {
                        Surface(
                            color = Color.Black.copy(alpha = 0.62f),
                            shape = CircleShape,
                            modifier = Modifier.size(64.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.PlayArrow,
                                    contentDescription = "Oynat",
                                    tint = Color.White,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Bottom readable dark gradient scrim for hook text & captions
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color(0xD9050912),
                            Color(0xF5050912)
                        )
                    )
                )
        )

        // Right-side Reels vertical action rail (all 48dp min touch targets)
        Column(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(end = 10.dp, bottom = 36.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ReelRailAction(
                icon = if (isLiked) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                label = if (isLiked) "Beğendin" else "Beğen",
                tint = if (isLiked) Color(0xFFFB7185) else Color.White,
                onClick = onToggleLike,
                tag = "reel_like_button",
                iconModifier = Modifier.scale(likeScale)
            )
            ReelRailAction(
                icon = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                label = if (isSaved) "Kayıtlı" else "Kaydet",
                tint = if (isSaved) Color(0xFFFBBF24) else Color.White,
                onClick = onToggleSave,
                tag = "reel_save_button"
            )
            val speedText = when (playbackSpeed) {
                1.25f -> "1.25x"
                1.5f -> "1.5x"
                else -> "1x"
            }
            Surface(
                color = if (playbackSpeed > 1f) reel.spec.accentColor.copy(alpha = 0.28f) else Color.White.copy(alpha = 0.14f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(14.dp))
                    .border(
                        1.dp,
                        if (playbackSpeed > 1f) reel.spec.accentColor else Color.White.copy(alpha = 0.25f),
                        RoundedCornerShape(14.dp)
                    )
                    .clickable(onClick = onCycleSpeed)
                    .testTag("reel_speed_button")
            ) {
                Text(
                    text = speedText,
                    style = LabMonoStyle,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)
                )
            }
            ReelRailAction(
                icon = if (isMuted) Icons.AutoMirrored.Rounded.VolumeOff else Icons.AutoMirrored.Rounded.VolumeUp,
                label = if (isMuted) "Sessiz" else "Sesli",
                tint = if (isMuted) Color.White.copy(alpha = 0.55f) else Color.White,
                onClick = onToggleMute,
                tag = "reel_mute_button"
            )
            ReelRailAction(
                icon = Icons.Rounded.PlayCircle,
                label = "Tam Video",
                tint = reel.spec.accentColor,
                onClick = onOpenFullVideo,
                tag = "reel_full_video_button"
            )
        }

        // Bottom-left caption stack + progress bar
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomStart)
                .navigationBarsPadding()
                .padding(start = 16.dp, end = 82.dp, bottom = 18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = reel.spec.accentColor.copy(alpha = 0.22f),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.border(1.dp, reel.spec.accentColor.copy(alpha = 0.7f), RoundedCornerShape(50))
                ) {
                    Text(
                        text = "${reel.spec.tag} • ${pageIndex + 1}/$totalPages",
                        style = LabMonoStyle,
                        color = reel.spec.accentColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Text(
                text = reel.spec.hookTitle,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Surface(
                color = Color.White.copy(alpha = 0.10f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(14.dp))
            ) {
                Text(
                    text = reel.scene.subtitleText,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.94f),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Aklında tut: ${reel.spec.takeawayChip}",
                    style = MaterialTheme.typography.labelSmall,
                    color = reel.spec.accentColor,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                if (pageIndex < totalPages - 1) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.KeyboardArrowUp,
                            contentDescription = null,
                            tint = Color.White.copy(alpha = 0.72f),
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "Kaydır",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White.copy(alpha = 0.72f)
                        )
                    }
                }
            }

            // Thin Reels bottom progress line
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.5.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Color.White.copy(alpha = 0.2f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(clipProgress)
                        .height(3.5.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(reel.spec.accentColor)
                )
            }
        }
    }
}

@Composable
private fun ReelRailAction(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    tint: Color,
    onClick: () -> Unit,
    tag: String,
    iconModifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 4.dp, vertical = 4.dp)
            .testTag(tag)
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(Color.Black.copy(alpha = 0.42f))
                .border(1.dp, Color.White.copy(alpha = 0.2f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = tint,
                modifier = iconModifier.size(22.dp)
            )
        }
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = Color.White.copy(alpha = 0.9f),
            maxLines = 1
        )
    }
}
