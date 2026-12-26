package com.example.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.PlayCircle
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CloningVideoLibrary
import com.example.types.VideoLesson
import com.example.types.VisualDiagramType
import com.example.ui.theme.CobaltBlueContainer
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
import com.example.ui.theme.SkyAzureTertiary
import com.example.ui.theme.SlateBlueTextSecondary
import kotlinx.coroutines.launch

private data class InfoBulletPoint(
    val term: String,
    val detail: String
)

private data class CloningInfoCardItem(
    val tag: String,
    val badgeLabel: String,
    val isTermCard: Boolean,
    val title: String,
    val points: List<InfoBulletPoint>,
    val diagramType: VisualDiagramType,
    val videoLessonId: String
)

@Composable
fun CloningInfoPage(
    watchedVideoIds: Set<String> = emptySet(),
    onVideoCompleted: (String) -> Unit = {},
    onOpenPocketReels: () -> Unit = {},
    onOpenCloneWorkshop: () -> Unit = {},
    onGoToHome: () -> Unit = {},
    onStartSimulation: () -> Unit,
    modifier: Modifier = Modifier
) {
    val infoCards = remember {
        listOf(
            CloningInfoCardItem(
                tag = "1 / 6 • TEMEL TERİMLER",
                badgeLabel = "TERİM",
                isTermCard = true,
                title = "Hücre, DNA ve Klon Nedir?",
                points = listOf(
                    InfoBulletPoint("Klonlama", "Genetik olarak çok benzer kopya üretme."),
                    InfoBulletPoint("Vücut Hücresi (2n)", "Tam DNA taşıyan somatik hücre."),
                    InfoBulletPoint("DNA & Çekirdek", "Canlının tüm planını saklayan merkez.")
                ),
                diagramType = VisualDiagramType.TERMS_CELL_ANATOMY,
                videoLessonId = CloningVideoLibrary.VIDEO_ID_CLONING_BASICS
            ),
            CloningInfoCardItem(
                tag = "2 / 6 • SÜREÇ TERİMLERİ",
                badgeLabel = "TERİM",
                isTermCard = true,
                title = "Enükleasyon, G0 ve Taşıyıcı",
                points = listOf(
                    InfoBulletPoint("Enükleasyon", "Yumurtanın eski çekirdeğini çıkarmak."),
                    InfoBulletPoint("G0 Evresi", "Hücreyi dinlendirip sıfırlamaya hazırlamak."),
                    InfoBulletPoint("Taşıyıcı Anne", "Embriyoyu büyütür, DNA vermez.")
                ),
                diagramType = VisualDiagramType.TERMS_SCNT_TOOLS,
                videoLessonId = CloningVideoLibrary.VIDEO_ID_ENUCLEATION
            ),
            CloningInfoCardItem(
                tag = "3 / 6 • AŞAMA 1",
                badgeLabel = "A KOYUNU",
                isTermCard = false,
                title = "Yumurta Alma ve Çekirdek Çıkarma",
                points = listOf(
                    InfoBulletPoint("Benzetme", "Donanımlı boş mutfak gibidir."),
                    InfoBulletPoint("İşlem", "Kendi çekirdek DNA'sı mikropipetle çıkarılır."),
                    InfoBulletPoint("Katkısı", "Sitoplazma ve mitokondri DNA'sı (mtDNA).")
                ),
                diagramType = VisualDiagramType.ENUCLEATION,
                videoLessonId = CloningVideoLibrary.VIDEO_ID_SHEEP_A
            ),
            CloningInfoCardItem(
                tag = "4 / 6 • AŞAMA 2",
                badgeLabel = "B KOYUNU",
                isTermCard = false,
                title = "Vücut Hücresi ve G0 Hazırlığı",
                points = listOf(
                    InfoBulletPoint("Benzetme", "Ana yemek tarifi kitabı (tam DNA)."),
                    InfoBulletPoint("İşlem", "Besin azaltılarak G0 dinlenme evresine alınır."),
                    InfoBulletPoint("Katkısı", "Klon kuzunun ~%99 çekirdek DNA'sı.")
                ),
                diagramType = VisualDiagramType.G0_SYNCHRONIZATION,
                videoLessonId = CloningVideoLibrary.VIDEO_ID_SHEEP_B
            ),
            CloningInfoCardItem(
                tag = "5 / 6 • AŞAMA 3",
                badgeLabel = "LABORATUVAR",
                isTermCard = false,
                title = "Aktarım, Elektrik Uyarısı ve Bölünme",
                points = listOf(
                    InfoBulletPoint("Benzetme", "Yeni çipi takıp arabaya marş basmak."),
                    InfoBulletPoint("İşlem", "B çekirdeği A yumurtasına aktarılır."),
                    InfoBulletPoint("Sonuç", "Mitozla 5–7 günde blastosist embriyo oluşur.")
                ),
                diagramType = VisualDiagramType.STAGES_FUSION_TIMELINE,
                videoLessonId = CloningVideoLibrary.VIDEO_ID_LAB
            ),
            CloningInfoCardItem(
                tag = "6 / 6 • AŞAMA 4",
                badgeLabel = "C KOYUNU",
                isTermCard = false,
                title = "Rahme Nakil ve Doğum",
                points = listOf(
                    InfoBulletPoint("Benzetme", "Embriyoyu büyüten sıcak sera."),
                    InfoBulletPoint("Süre", "Yaklaşık 148 günlük gebelik sonrası doğum."),
                    InfoBulletPoint("Sonuç", "Kuzu B koyununa benzer (C DNA vermez).")
                ),
                diagramType = VisualDiagramType.STAGES_BIRTH_OUTCOME,
                videoLessonId = CloningVideoLibrary.VIDEO_ID_SHEEP_C
            )
        )
    }

    val pagerState = rememberPagerState(pageCount = { infoCards.size })
    val scope = rememberCoroutineScope()
    var activeVideo by remember { mutableStateOf<VideoLesson?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Featured High-School Dolly Video Card (Anlatım Bölümü)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
                .clip(RoundedCornerShape(22.dp))
                .border(1.5.dp, CobaltBluePrimary.copy(alpha = 0.35f), RoundedCornerShape(22.dp))
                .clickable { activeVideo = CloningVideoLibrary.dollyFeatureLesson }
                .testTag("watch_dolly_feature_video")
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_clone_lamb_victory_1797085290841),
                contentDescription = "Koyun Dolly Anlatım Videosu",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                ImageScrimDark.copy(alpha = 0.25f),
                                ImageScrimDark.copy(alpha = 0.88f)
                            )
                        )
                    )
            )
            Surface(
                color = GeneticAmberSecondary,
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Movie,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = if (CloningVideoLibrary.VIDEO_ID_DOLLY in watchedVideoIds) {
                            "İZLENDİ ✓ • TÜRKÇE SESLİ"
                        } else {
                            "ANLATIM VİDEOSU • TÜRKÇE SESLİ"
                        },
                        style = LabMonoStyle,
                        color = Color.White
                    )
                }
            }
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(54.dp)
                    .clip(CircleShape)
                    .background(CobaltBluePrimary.copy(alpha = 0.92f))
                    .border(2.dp, Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.PlayArrow,
                    contentDescription = "Dolly Videosunu Oynat",
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Text(
                    text = "Koyun Dolly: Baştan Sona Klonlama",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Benzetmeli anlatım • ${CloningVideoLibrary.dollyFeatureLesson.durationLabel}",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }

        // Scrollable short videos strip for stages & cloning terms with watched counter
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            // Quick launch strip for Cep Bilgi vertical Reels
            Surface(
                color = Color(0xFF0E1B33),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, Color(0xFF38BDF8).copy(alpha = 0.5f), RoundedCornerShape(16.dp))
                    .clickable(onClick = onOpenPocketReels)
                    .testTag("info_open_pocket_reels_button")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PlayCircle,
                        contentDescription = null,
                        tint = Color(0xFF38BDF8),
                        modifier = Modifier.size(22.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Cep Bilgi • Kaydırmalık Reels",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${com.example.data.PocketReelsData.totalCount} kısa sesli tüyo • Yukarı kaydır",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                    Text(
                        text = "İzle →",
                        style = LabMonoStyle,
                        color = Color(0xFF38BDF8),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Quick launch strip for Klon Atölyesi (8 species + drag-and-drop builder)
            Surface(
                color = PureWhiteCard,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.25.dp, Color(0xFF10B981).copy(alpha = 0.55f), RoundedCornerShape(16.dp))
                    .clickable(onClick = onOpenCloneWorkshop)
                    .testTag("info_open_clone_workshop_button")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Movie,
                        contentDescription = null,
                        tint = Color(0xFF059669),
                        modifier = Modifier.size(20.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Klon Atölyesi • Sürükle-Bırak",
                            style = MaterialTheme.typography.labelLarge,
                            color = InkNavyTextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "8 hayvan türü • ${com.example.data.CloneWorkshopData.cytoplasmPool.size} sitoplazma • ${com.example.data.CloneWorkshopData.donorCellPool.size} hücre",
                            style = MaterialTheme.typography.labelSmall,
                            color = SlateBlueTextSecondary
                        )
                    }
                    Text(
                        text = "Aç →",
                        style = LabMonoStyle,
                        color = Color(0xFF059669),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "KISA KONU VİDEOLARI",
                    style = LabMonoStyle,
                    color = CobaltBluePrimary
                )
                Surface(
                    color = CobaltBlueContainer,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "İzlenen: ${watchedVideoIds.size} / ${CloningVideoLibrary.allLessons.size}",
                        style = LabMonoStyle,
                        color = CobaltBluePrimary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                    )
                }
            }
            val quickLessons = remember {
                CloningVideoLibrary.stageRoleLessons + CloningVideoLibrary.termConceptLessons
            }
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(horizontal = 2.dp)
            ) {
                items(quickLessons, key = { it.id }) { lesson ->
                    val watched = lesson.id in watchedVideoIds
                    Surface(
                        color = if (watched) CobaltBlueContainer.copy(alpha = 0.35f) else PureWhiteCard,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .width(152.dp)
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(14.dp))
                            .border(
                                width = if (watched) 1.5.dp else 1.dp,
                                color = if (watched) CobaltBluePrimary.copy(alpha = 0.55f) else IceBlueBorder,
                                shape = RoundedCornerShape(14.dp)
                            )
                            .clickable { activeVideo = lesson }
                            .testTag("video_chip_${lesson.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.PlayCircle,
                                        contentDescription = null,
                                        tint = if (lesson.category == com.example.types.VideoCategory.STAGE_ROLE) {
                                            CobaltBluePrimary
                                        } else {
                                            GeneticAmberSecondary
                                        },
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = lesson.durationLabel,
                                        style = LabMonoStyle,
                                        color = SlateBlueTextSecondary
                                    )
                                }
                                if (watched) {
                                    Text(
                                        text = "✓",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = CobaltBluePrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Text(
                                text = lesson.shortTitle,
                                style = MaterialTheme.typography.labelLarge,
                                color = InkNavyTextPrimary,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        // Visual-dense Swipeable Info Cards (each with Watch Video button)
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 2.dp),
            pageSpacing = 12.dp,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("cloning_info_pager")
        ) { page ->
            val card = infoCards[page]
            val linkedLesson = CloningVideoLibrary.findLessonById(card.videoLessonId)
                ?: CloningVideoLibrary.dollyFeatureLesson

            Surface(
                color = PureWhiteCard,
                shape = RoundedCornerShape(22.dp),
                tonalElevation = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, IceBlueBorder, RoundedCornerShape(22.dp))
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
                        Surface(
                            color = if (card.isTermCard) GeneticAmberContainer else CobaltBlueContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = card.tag,
                                style = LabMonoStyle,
                                color = if (card.isTermCard) GeneticAmberSecondary else CobaltBluePrimary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Surface(
                            color = LabFrostSurface,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.border(1.dp, IceBlueBorder, RoundedCornerShape(50))
                        ) {
                            Text(
                                text = card.badgeLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = SlateBlueTextSecondary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }

                    Text(
                        text = card.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = InkNavyTextPrimary,
                        fontWeight = FontWeight.Bold
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(175.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(PaleSkyChamber)
                            .border(1.dp, IceBlueBorder, RoundedCornerShape(16.dp))
                            .clickable { activeVideo = linkedLesson }
                    ) {
                        BiologicalSchematicCanvas(
                            diagramType = card.diagramType,
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        card.points.forEach { pt ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(LabFrostSurface)
                                    .border(1.dp, IceBlueBorder, RoundedCornerShape(12.dp))
                                    .padding(horizontal = 10.dp, vertical = 7.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = if (card.isTermCard) GeneticAmberContainer else CobaltBlueContainer,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = pt.term,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (card.isTermCard) GeneticAmberSecondary else CobaltBluePrimary,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                    )
                                }
                                Text(
                                    text = pt.detail,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkNavyTextPrimary,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }

                    OutlinedButton(
                        onClick = { activeVideo = linkedLesson },
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .testTag("info_card_video_button_$page"),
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
                            text = "Videoyu İzle (${linkedLesson.durationLabel} • Türkçe)",
                            color = CobaltBluePrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Dot Indicators + Prev/Next
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = {
                    val target = (pagerState.currentPage - 1).coerceAtLeast(0)
                    scope.launch { pagerState.animateScrollToPage(target) }
                },
                enabled = pagerState.currentPage > 0,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("info_prev_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Önceki Bilgi",
                    tint = if (pagerState.currentPage > 0) CobaltBluePrimary else IceBlueBorder
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(infoCards.size) { idx ->
                    val selected = idx == pagerState.currentPage
                    val dotWidth by animateDpAsState(
                        targetValue = if (selected) 22.dp else 8.dp,
                        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                        label = "info_dot_width_$idx"
                    )
                    val dotColor by animateColorAsState(
                        targetValue = if (selected) CobaltBluePrimary else IceBlueBorder,
                        label = "info_dot_color_$idx"
                    )
                    Box(
                        modifier = Modifier
                            .height(8.dp)
                            .width(dotWidth)
                            .clip(CircleShape)
                            .background(dotColor)
                    )
                }
            }

            IconButton(
                onClick = {
                    val target = (pagerState.currentPage + 1).coerceAtMost(infoCards.lastIndex)
                    scope.launch { pagerState.animateScrollToPage(target) }
                },
                enabled = pagerState.currentPage < infoCards.lastIndex,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("info_next_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Sonraki Bilgi",
                    tint = if (pagerState.currentPage < infoCards.lastIndex) CobaltBluePrimary else IceBlueBorder
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = onGoToHome,
                modifier = Modifier
                    .height(52.dp)
                    .testTag("info_go_home_button"),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Home,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Ana Sayfa")
            }

            Button(
                onClick = onStartSimulation,
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("start_from_info_button"),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CobaltBluePrimary,
                    contentColor = OnCobaltBlue
                )
            ) {
                Text(
                    text = "Oyuna Başla",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(imageVector = Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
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
                onStartSimulation()
            },
            isWatched = lesson.id in watchedVideoIds,
            onVideoCompleted = onVideoCompleted
        )
    }
}
