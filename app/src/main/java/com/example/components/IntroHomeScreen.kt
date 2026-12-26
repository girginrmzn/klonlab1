package com.example.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.SwipeVertical
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CloningVideoLibrary
import com.example.types.GamificationProfile
import com.example.types.VideoLesson
import com.example.ui.theme.AppThemeId
import com.example.ui.theme.CobaltBlueContainer
import com.example.ui.theme.CobaltBluePrimary
import com.example.ui.theme.GeneticAmberSecondary
import com.example.ui.theme.IceBlueBorder
import com.example.ui.theme.ImageScrimDark
import com.example.ui.theme.InkNavyTextPrimary
import com.example.ui.theme.LabFrostSurface
import com.example.ui.theme.LabMonoStyle
import com.example.ui.theme.OnCobaltBlue
import com.example.ui.theme.PureWhiteCard
import com.example.ui.theme.SkyAzureTertiary
import com.example.ui.theme.SlateBlueTextSecondary

private data class SimpleRoleVideoItem(
    val badge: String,
    val title: String,
    val duration: String,
    val accent: Color,
    val lessonId: String
)

@Composable
fun IntroGateScreen(
    gamificationProfile: GamificationProfile = GamificationProfile(),
    selectedHomeTab: Int = 1,
    onSelectHomeTab: (Int) -> Unit = {},
    onOpenBadges: () -> Unit = {},
    onOpenThemes: () -> Unit = {},
    onOpenSheepMatching: () -> Unit = {},
    onOpenCloneWorkshop: () -> Unit = {},
    onOpenPocketReels: () -> Unit = {},
    onOpenIntroVideo: () -> Unit = {},
    onStartWeakSpots: () -> Unit = {},
    onStartMockExam: () -> Unit = {},
    onVideoCompleted: (String) -> Unit = {},
    onStartGate: () -> Unit,
    modifier: Modifier = Modifier
) {
    var activeVideo by remember { mutableStateOf<VideoLesson?>(null) }

    val roleVideos = listOf(
        SimpleRoleVideoItem(
            "A",
            "Yumurta Vericisi",
            CloningVideoLibrary.findLessonById(CloningVideoLibrary.VIDEO_ID_SHEEP_A)?.durationLabel ?: "50 sn",
            SkyAzureTertiary,
            CloningVideoLibrary.VIDEO_ID_SHEEP_A
        ),
        SimpleRoleVideoItem(
            "B",
            "Vücut Hücresi",
            CloningVideoLibrary.findLessonById(CloningVideoLibrary.VIDEO_ID_SHEEP_B)?.durationLabel ?: "47 sn",
            GeneticAmberSecondary,
            CloningVideoLibrary.VIDEO_ID_SHEEP_B
        ),
        SimpleRoleVideoItem(
            "LAB",
            "Aktarım & Şok",
            CloningVideoLibrary.findLessonById(CloningVideoLibrary.VIDEO_ID_LAB)?.durationLabel ?: "42 sn",
            CobaltBluePrimary,
            CloningVideoLibrary.VIDEO_ID_LAB
        ),
        SimpleRoleVideoItem(
            "C",
            "Taşıyıcı Anne",
            CloningVideoLibrary.findLessonById(CloningVideoLibrary.VIDEO_ID_SHEEP_C)?.durationLabel ?: "30 sn",
            SkyAzureTertiary,
            CloningVideoLibrary.VIDEO_ID_SHEEP_C
        )
    )

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Simple 2-tab switch: Bilgi & Videolar | Ana Sayfa
        Surface(
            color = PureWhiteCard,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, IceBlueBorder, RoundedCornerShape(16.dp))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                HomeSegmentTab(
                    label = "Bilgi & Video",
                    icon = Icons.AutoMirrored.Rounded.MenuBook,
                    selected = selectedHomeTab == 1,
                    onClick = { onSelectHomeTab(1) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("home_tab_info")
                )
                HomeSegmentTab(
                    label = "Ana Sayfa",
                    icon = Icons.Rounded.Home,
                    selected = selectedHomeTab == 0,
                    onClick = { onSelectHomeTab(0) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("home_tab_main")
                )
            }
        }

        AnimatedContent(
            targetState = selectedHomeTab,
            transitionSpec = {
                val toMain = targetState == 0
                if (toMain) {
                    (slideInHorizontally(tween(240)) { it / 4 } + fadeIn(tween(200))) togetherWith
                        (slideOutHorizontally(tween(180)) { -it / 4 } + fadeOut(tween(150)))
                } else {
                    (slideInHorizontally(tween(240)) { -it / 4 } + fadeIn(tween(200))) togetherWith
                        (slideOutHorizontally(tween(180)) { it / 4 } + fadeOut(tween(150)))
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            label = "home_tab_content"
        ) { tab ->
            if (tab == 1) {
                CloningInfoPage(
                    watchedVideoIds = gamificationProfile.watchedVideoIds,
                    onVideoCompleted = onVideoCompleted,
                    onOpenPocketReels = onOpenPocketReels,
                    onOpenCloneWorkshop = onOpenCloneWorkshop,
                    onGoToHome = { onSelectHomeTab(0) },
                    onStartSimulation = onStartGate
                )
            } else {
                // Clean, calm, concise Home Screen
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Compact Hero + Direct Start CTA
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(172.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .border(1.dp, CobaltBluePrimary.copy(alpha = 0.25f), RoundedCornerShape(24.dp))
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_lab_hero_1797085290481),
                            contentDescription = "KlonLab",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            ImageScrimDark.copy(alpha = 0.16f),
                                            ImageScrimDark.copy(alpha = 0.85f)
                                        )
                                    )
                                )
                        )
                        // Compact "Nasıl Kullanılır?" replay button in top-right hero corner
                        Surface(
                            color = Color.Black.copy(alpha = 0.52f),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(10.dp)
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(50))
                                .border(1.dp, Color.White.copy(alpha = 0.35f), RoundedCornerShape(50))
                                .clickable(onClick = onOpenIntroVideo)
                                .testTag("home_replay_intro_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.PlayCircle,
                                    contentDescription = "Tanıtım Videosu",
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "Tanıtım",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "KlonLab",
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "5 kısa soru → 4 laboratuvar aşaması",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                    }

                    Button(
                        onClick = onStartGate,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(58.dp)
                            .testTag("start_gate_button"),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CobaltBluePrimary,
                            contentColor = OnCobaltBlue
                        )
                    ) {
                        Icon(imageVector = Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(26.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Oyuna Başla",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Dedicated Klon Atölyesi (Species Difficulty + Drag-and-Drop Builder + Lookalike Tab)
                    Surface(
                        color = PureWhiteCard,
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(18.dp))
                            .border(1.75.dp, Color(0xFF10B981).copy(alpha = 0.6f), RoundedCornerShape(18.dp))
                            .clickable(onClick = onOpenCloneWorkshop)
                            .testTag("home_clone_workshop_button")
                    ) {
                        Row(
                            modifier = Modifier
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            Color(0xFF10B981).copy(alpha = 0.14f),
                                            Color(0xFF2563EB).copy(alpha = 0.08f)
                                        )
                                    )
                                )
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(13.dp))
                                    .background(Color(0xFF10B981).copy(alpha = 0.18f))
                                    .border(1.5.dp, Color(0xFF10B981), RoundedCornerShape(13.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    tint = Color(0xFF059669),
                                    modifier = Modifier.size(25.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Klon Atölyesi",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = InkNavyTextPrimary
                                    )
                                    Surface(
                                        color = Color(0xFF10B981),
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = "SÜRÜKLE-BIRAK",
                                            style = LabMonoStyle,
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                                        )
                                    }
                                }
                                Text(
                                    text = "8 hayvan türü • ${com.example.data.CloneWorkshopData.cytoplasmPool.size} sitoplazma • ${com.example.data.CloneWorkshopData.donorCellPool.size} hücre",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SlateBlueTextSecondary
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = Color(0xFF059669)
                            )
                        }
                    }

                    // Featured Cep Bilgi • Swipeable Reels Card
                    Surface(
                        color = Color(0xFF0C1526),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(18.dp))
                            .border(1.5.dp, Color(0xFF38BDF8).copy(alpha = 0.55f), RoundedCornerShape(18.dp))
                            .clickable(onClick = onOpenPocketReels)
                            .testTag("home_pocket_reels_button")
                    ) {
                        Row(
                            modifier = Modifier
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(Color(0xFF0E1B33), Color(0xFF172D4F))
                                    )
                                )
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(13.dp))
                                    .background(Color(0xFF38BDF8).copy(alpha = 0.18f))
                                    .border(1.5.dp, Color(0xFF38BDF8), RoundedCornerShape(13.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.SwipeVertical,
                                    contentDescription = null,
                                    tint = Color(0xFF38BDF8),
                                    modifier = Modifier.size(25.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Cep Bilgi • Reels",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                    Surface(
                                        color = Color(0xFFF59E0B),
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = "YENİ",
                                            style = LabMonoStyle,
                                            color = Color(0xFF0B1220),
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                                        )
                                    }
                                }
                                Text(
                                    text = "${com.example.data.PocketReelsData.totalCount} kısa sesli reel • Yukarı kaydır ve öğren",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.84f)
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = Color(0xFF38BDF8)
                            )
                        }
                    }

                    // Quick Practice & Exam strip (#2 A/B/C Matching first, then #3 Weak Spots & #4 Timed Exam)
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "PRATİK & SINAV",
                            style = LabMonoStyle,
                            color = CobaltBluePrimary
                        )
                        // Featured #2: A / B / C Sheep Matching Mini-Game
                        Surface(
                            color = PureWhiteCard,
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(18.dp))
                                .border(1.5.dp, GeneticAmberSecondary.copy(alpha = 0.55f), RoundedCornerShape(18.dp))
                                .clickable(onClick = onOpenSheepMatching)
                                .testTag("home_sheep_matching_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(GeneticAmberSecondary.copy(alpha = 0.16f))
                                        .border(1.5.dp, GeneticAmberSecondary, RoundedCornerShape(12.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.AutoAwesome,
                                        contentDescription = null,
                                        tint = GeneticAmberSecondary,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "A / B / C Koyun Eşleştirme",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = InkNavyTextPrimary
                                    )
                                    Text(
                                        text = if (gamificationProfile.bestMatchingScore > 0) {
                                            "Kavramları koyunlara eşleştir • En iyi: ${gamificationProfile.bestMatchingScore}/8"
                                        } else {
                                            "8 kavramlık hızlı mini oyun"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = SlateBlueTextSecondary
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = null,
                                    tint = GeneticAmberSecondary
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            val weakCount = gamificationProfile.weakQuestionIds.size
                            Surface(
                                color = PureWhiteCard,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(16.dp))
                                    .border(
                                        1.dp,
                                        if (weakCount > 0) GeneticAmberSecondary.copy(alpha = 0.55f) else IceBlueBorder,
                                        RoundedCornerShape(16.dp)
                                    )
                                    .clickable(onClick = onStartWeakSpots)
                                    .testTag("home_weak_spots_button")
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Quiz,
                                        contentDescription = null,
                                        tint = if (weakCount > 0) GeneticAmberSecondary else CobaltBluePrimary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Text(
                                        text = "Zayıf Noktalarım",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = InkNavyTextPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = if (weakCount > 0) "$weakCount soru bekliyor" else "Hepsi temiz ✓",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SlateBlueTextSecondary
                                    )
                                }
                            }
                            Surface(
                                color = PureWhiteCard,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(16.dp))
                                    .border(1.dp, CobaltBluePrimary.copy(alpha = 0.45f), RoundedCornerShape(16.dp))
                                    .clickable(onClick = onStartMockExam)
                                    .testTag("home_mock_exam_button")
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Timer,
                                        contentDescription = null,
                                        tint = CobaltBluePrimary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Text(
                                        text = "Süreli Deneme",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = InkNavyTextPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = if (gamificationProfile.bestMockExamScore > 0) {
                                            "10 soru • En iyi: ${gamificationProfile.bestMockExamScore}/10"
                                        } else {
                                            "10 soru • 3 dk karne"
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SlateBlueTextSecondary
                                    )
                                }
                            }
                        }
                    }

                    // 1-Tap Dolly Full Lesson Video Bar
                    Surface(
                        color = CobaltBlueContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(18.dp))
                            .border(1.dp, CobaltBluePrimary.copy(alpha = 0.35f), RoundedCornerShape(18.dp))
                            .clickable { activeVideo = CloningVideoLibrary.dollyFeatureLesson }
                            .testTag("home_watch_dolly_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(CobaltBluePrimary),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.PlayArrow,
                                    contentDescription = "Dolly Videosunu İzle",
                                    tint = OnCobaltBlue,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Koyun Dolly Videosu",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = InkNavyTextPrimary
                                )
                                Text(
                                    text = if (CloningVideoLibrary.VIDEO_ID_DOLLY in gamificationProfile.watchedVideoIds) {
                                        "Türkçe sesli • ${CloningVideoLibrary.dollyFeatureLesson.durationLabel} • İzlendi ✓"
                                    } else {
                                        "Türkçe sesli anlatım • ${CloningVideoLibrary.dollyFeatureLesson.durationLabel}"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SlateBlueTextSecondary
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = CobaltBluePrimary
                            )
                        }
                    }

                    // Simple A / B / LAB / C visual video buttons
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "KISA ANLATIM VİDEOLARI (DOKUN VE İZLE)",
                            style = LabMonoStyle,
                            color = CobaltBluePrimary
                        )
                        roleVideos.chunked(2).forEach { pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                pair.forEach { item ->
                                    val lesson = CloningVideoLibrary.findLessonById(item.lessonId)
                                    Surface(
                                        color = PureWhiteCard,
                                        shape = RoundedCornerShape(16.dp),
                                        modifier = Modifier
                                            .weight(1f)
                                            .minimumInteractiveComponentSize()
                                            .clip(RoundedCornerShape(16.dp))
                                            .border(1.dp, item.accent.copy(alpha = 0.42f), RoundedCornerShape(16.dp))
                                            .clickable {
                                                if (lesson != null) activeVideo = lesson
                                            }
                                            .testTag("architecture_link_${item.badge.lowercase()}")
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(12.dp),
                                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(34.dp)
                                                    .clip(CircleShape)
                                                    .background(item.accent.copy(alpha = 0.14f))
                                                    .border(1.dp, item.accent, CircleShape),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = item.badge,
                                                    style = LabMonoStyle,
                                                    color = item.accent,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = item.title,
                                                    style = MaterialTheme.typography.labelLarge,
                                                    fontWeight = FontWeight.Bold,
                                                    color = InkNavyTextPrimary,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Rounded.PlayCircle,
                                                        contentDescription = null,
                                                        tint = item.accent,
                                                        modifier = Modifier.size(13.dp)
                                                    )
                                                    Text(
                                                        text = item.duration,
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = SlateBlueTextSecondary
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Minimal compact footer bar for Badges & Theme/Widget
                    val currentTheme = AppThemeId.fromId(gamificationProfile.selectedThemeId)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            color = LabFrostSurface,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(14.dp))
                                .border(1.dp, IceBlueBorder, RoundedCornerShape(14.dp))
                                .clickable(onClick = onOpenBadges)
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Text(
                                    text = "Rozetler & Seri",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = InkNavyTextPrimary
                                )
                                Text(
                                    text = "${gamificationProfile.currentDailyStreak} gün seri",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SlateBlueTextSecondary
                                )
                            }
                        }
                        Surface(
                            color = LabFrostSurface,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(14.dp))
                                .border(1.dp, IceBlueBorder, RoundedCornerShape(14.dp))
                                .clickable(onClick = onOpenThemes)
                                .testTag("open_theme_widget_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Palette,
                                    contentDescription = null,
                                    tint = CobaltBluePrimary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Column {
                                    Text(
                                        text = "Tema & Widget",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = InkNavyTextPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = currentTheme.displayName,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SlateBlueTextSecondary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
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
            primaryActionLabel = "Oyuna Başla",
            onPrimaryAction = {
                activeVideo = null
                onStartGate()
            },
            isWatched = lesson.id in gamificationProfile.watchedVideoIds,
            onVideoCompleted = onVideoCompleted
        )
    }
}

@Composable
private fun HomeSegmentTab(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bgColor by animateColorAsState(
        targetValue = if (selected) CobaltBluePrimary else Color.Transparent,
        label = "home_tab_bg_$label"
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) OnCobaltBlue else SlateBlueTextSecondary,
        label = "home_tab_fg_$label"
    )
    Row(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = contentColor,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
