package com.example.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DragIndicator
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.data.CloneFailureReason
import com.example.data.CloneWorkshopData
import com.example.data.CloneWorkshopResult
import com.example.data.ClonedSpecies
import com.example.data.CloningVideoLibrary
import com.example.data.CytoplasmOption
import com.example.data.DonorCellOption
import com.example.data.LookalikeGuess
import com.example.types.VideoLesson
import com.example.ui.theme.CobaltBlueContainer
import com.example.ui.theme.CobaltBluePrimary
import com.example.ui.theme.GeneticAmberSecondary
import com.example.ui.theme.IceBlueBorder
import com.example.ui.theme.InkNavyTextPrimary
import com.example.ui.theme.LabFrostSurface
import com.example.ui.theme.LabMonoStyle
import com.example.ui.theme.OnCobaltBlue
import com.example.ui.theme.PureWhiteCard
import com.example.ui.theme.SapphireSuccess
import com.example.ui.theme.SkyAzureTertiary
import com.example.ui.theme.SlateBlueTextSecondary
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

private sealed interface DragPayload {
    val label: String
    val accent: Color
    data class Cytoplasm(val option: CytoplasmOption) : DragPayload {
        override val label: String = option.title
        override val accent: Color = option.species.accentColor
    }
    data class DonorCell(val option: DonorCellOption) : DragPayload {
        override val label: String = option.title
        override val accent: Color = option.species.accentColor
    }
}

@Composable
fun CloneWorkshopScreen(
    onAwardXp: (Int) -> Unit,
    onBack: () -> Unit,
    watchedVideoIds: Set<String> = emptySet(),
    onVideoCompleted: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    // 0: Hayvanlar (opens here FIRST!), 1: Klon Yap (drag & drop), 2: Sonuç & Soru (Hangisine Benzer? / Neden Oluşmadı?)
    var activeTab by remember { mutableIntStateOf(0) }
    var selectedSpecies by remember { mutableStateOf(ClonedSpecies.SHEEP) }
    // Null filter = show all 32 cytoplasm & 28 donor cells; non-null = show only that species
    var poolSpeciesFilter by remember { mutableStateOf<ClonedSpecies?>(null) }
    var isRandomChallenge by remember { mutableStateOf(false) }
    var challengeRound by remember { mutableIntStateOf(0) }

    // Nothing pre-selected initially — genuine drag-and-drop into both empty slots!
    var selectedCytoplasm by remember { mutableStateOf<CytoplasmOption?>(null) }
    var selectedDonorCell by remember { mutableStateOf<DonorCellOption?>(null) }
    var dragHintMessage by remember { mutableStateOf<String?>(null) }

    // Fusion animation + quiz state (lookalike quiz on success, failure-reason quiz on failure)
    var pendingFusionResult by remember { mutableStateOf<CloneWorkshopResult?>(null) }
    var lastResult by remember { mutableStateOf<CloneWorkshopResult?>(null) }
    var quizSelection by remember { mutableStateOf<LookalikeGuess?>(null) }
    var failureQuizSelection by remember { mutableStateOf<CloneFailureReason?>(null) }
    var quizSubmitted by remember { mutableStateOf(false) }
    var quizBonusClaimedForCurrentClone by remember { mutableStateOf(false) }
    var activeRemediationVideo by remember { mutableStateOf<VideoLesson?>(null) }

    fun startRandomAnimalChallenge() {
        val nextSpecies = CloneWorkshopData.pickNextRandomSpecies(selectedSpecies)
        selectedSpecies = nextSpecies
        poolSpeciesFilter = null // full 32+28 pool so the player finds the right animal's cells
        selectedCytoplasm = null
        selectedDonorCell = null
        lastResult = null
        pendingFusionResult = null
        quizSelection = null
        failureQuizSelection = null
        quizSubmitted = false
        quizBonusClaimedForCurrentClone = false
        isRandomChallenge = true
        challengeRound += 1
        dragHintMessage = "Yeni görev hazır: ${nextSpecies.displayName} hücrelerini yuvalara sürükle!"
        activeTab = 1
    }

    // Real mouse / touch Drag-and-Drop tracking in root coordinates
    var rootOffset by remember { mutableStateOf(Offset.Zero) }
    var cytoDropRect by remember { mutableStateOf<Rect?>(null) }
    var donorDropRect by remember { mutableStateOf<Rect?>(null) }
    var activeDrag by remember { mutableStateOf<DragPayload?>(null) }
    var dragPointerRoot by remember { mutableStateOf(Offset.Zero) }

    val hoveringCyto = activeDrag is DragPayload.Cytoplasm && cytoDropRect?.contains(dragPointerRoot) == true
    val hoveringDonor = activeDrag is DragPayload.DonorCell && donorDropRect?.contains(dragPointerRoot) == true

    LaunchedEffect(dragHintMessage) {
        if (dragHintMessage != null) {
            delay(2200L)
            dragHintMessage = null
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .onGloballyPositioned { rootOffset = it.positionInRoot() }
            .testTag("clone_workshop_screen")
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Top compact bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    color = PureWhiteCard,
                    shape = CircleShape,
                    modifier = Modifier.border(1.dp, IceBlueBorder, CircleShape)
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("workshop_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Geri",
                            tint = CobaltBluePrimary
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Klon Atölyesi",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = InkNavyTextPrimary
                    )
                    Text(
                        text = "Hedef: ${selectedSpecies.displayName} (${selectedSpecies.difficultyLabel})",
                        style = MaterialTheme.typography.labelSmall,
                        color = SlateBlueTextSecondary
                    )
                }
                Surface(
                    color = selectedSpecies.accentColor.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.border(1.dp, selectedSpecies.accentColor.copy(alpha = 0.4f), RoundedCornerShape(50))
                ) {
                    Text(
                        text = "%${selectedSpecies.baseSuccessPercent}",
                        style = LabMonoStyle,
                        color = selectedSpecies.accentColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            // 3 clean tabs: Hayvanlar | Sürükle-Bırak | Hangisine Benzer?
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
                    WorkshopTabButton(
                        label = "Hayvanlar",
                        icon = Icons.Rounded.Pets,
                        selected = activeTab == 0,
                        onClick = { activeTab = 0 },
                        tag = "workshop_tab_species",
                        modifier = Modifier.weight(1f)
                    )
                    WorkshopTabButton(
                        label = "Sürükle-Bırak",
                        icon = Icons.Rounded.Science,
                        selected = activeTab == 1,
                        onClick = { activeTab = 1 },
                        tag = "workshop_tab_builder",
                        modifier = Modifier.weight(1.1f)
                    )
                    WorkshopTabButton(
                        label = "Benzeme?",
                        icon = Icons.Rounded.AutoAwesome,
                        selected = activeTab == 2,
                        onClick = { activeTab = 2 },
                        tag = "workshop_tab_lookalike",
                        modifier = Modifier.weight(0.95f)
                    )
                }
            }

            AnimatedContent(
                targetState = activeTab,
                transitionSpec = { fadeIn(tween(200)) togetherWith fadeOut(tween(150)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                label = "workshop_tab_content"
            ) { tab ->
                when (tab) {
                    0 -> SpeciesSelectorTab(
                        selectedSpecies = selectedSpecies,
                        onSelectSpecies = { sp ->
                            selectedSpecies = sp
                            isRandomChallenge = false
                            lastResult = null
                        },
                        onGoToBuilder = {
                            isRandomChallenge = false
                            poolSpeciesFilter = selectedSpecies
                            activeTab = 1
                        }
                    )
                    1 -> DragDropBuilderTab(
                        targetSpecies = selectedSpecies,
                        isRandomChallenge = isRandomChallenge,
                        challengeRound = challengeRound,
                        poolSpeciesFilter = poolSpeciesFilter,
                        onSelectPoolSpecies = { poolSpeciesFilter = it },
                        selectedCytoplasm = selectedCytoplasm,
                        selectedDonorCell = selectedDonorCell,
                        hoveringCyto = hoveringCyto,
                        hoveringDonor = hoveringDonor,
                        dragHintMessage = dragHintMessage,
                        onCytoBounds = { cytoDropRect = it },
                        onDonorBounds = { donorDropRect = it },
                        onClearCytoplasm = {
                            selectedCytoplasm = null
                            lastResult = null
                        },
                        onClearDonorCell = {
                            selectedDonorCell = null
                            lastResult = null
                        },
                        onTapWithoutDrag = { targetLabel ->
                            dragHintMessage = "Kartı fare veya parmakla tutup üstteki $targetLabel yuvasına sürükle!"
                        },
                        onDragStart = { payload, ptr ->
                            dragHintMessage = null
                            activeDrag = payload
                            dragPointerRoot = ptr
                        },
                        onDragMove = { ptr -> dragPointerRoot = ptr },
                        onDragEnd = {
                            val payload = activeDrag
                            when {
                                payload is DragPayload.Cytoplasm && cytoDropRect?.contains(dragPointerRoot) == true -> {
                                    selectedCytoplasm = payload.option
                                    lastResult = null
                                }
                                payload is DragPayload.DonorCell && donorDropRect?.contains(dragPointerRoot) == true -> {
                                    selectedDonorCell = payload.option
                                    lastResult = null
                                }
                                payload is DragPayload.Cytoplasm -> {
                                    dragHintMessage = "Sitoplazmayı sol üstteki Sitoplazma yuvasına bırak!"
                                }
                                payload is DragPayload.DonorCell -> {
                                    dragHintMessage = "Hücreyi sağ üstteki Vücut Hücresi yuvasına bırak!"
                                }
                            }
                            activeDrag = null
                        },
                        onDragCancel = { activeDrag = null },
                        onFuseAndPreview = {
                            val cyto = selectedCytoplasm
                            val cell = selectedDonorCell
                            if (cyto != null && cell != null) {
                                val res = CloneWorkshopData.evaluateClone(selectedSpecies, cyto, cell)
                                // Reset quizzes for this new clone
                                quizSelection = null
                                failureQuizSelection = null
                                quizSubmitted = false
                                quizBonusClaimedForCurrentClone = false
                                pendingFusionResult = res
                            }
                        }
                    )
                    else -> LookalikeQuizAndOutcomeTab(
                        result = lastResult,
                        quizSelection = quizSelection,
                        failureQuizSelection = failureQuizSelection,
                        quizSubmitted = quizSubmitted,
                        watchedVideoIds = watchedVideoIds,
                        onSelectQuizOption = { opt ->
                            if (!quizSubmitted) quizSelection = opt
                        },
                        onSelectFailureOption = { opt ->
                            if (!quizSubmitted) failureQuizSelection = opt
                        },
                        onSubmitQuiz = {
                            val currentRes = lastResult ?: return@LookalikeQuizAndOutcomeTab
                            if (currentRes.succeeded) {
                                val picked = quizSelection ?: return@LookalikeQuizAndOutcomeTab
                                quizSubmitted = true
                                if (picked.isScientificallyAccurate && !quizBonusClaimedForCurrentClone) {
                                    quizBonusClaimedForCurrentClone = true
                                    onAwardXp(CloneWorkshopData.LOOKALIKE_BONUS_XP)
                                }
                            } else {
                                val picked = failureQuizSelection ?: return@LookalikeQuizAndOutcomeTab
                                quizSubmitted = true
                                if (picked == currentRes.primaryFailureReason && !quizBonusClaimedForCurrentClone) {
                                    quizBonusClaimedForCurrentClone = true
                                    onAwardXp(CloneWorkshopData.LOOKALIKE_BONUS_XP)
                                }
                            }
                        },
                        onOpenRemediationVideo = { lessonId ->
                            activeRemediationVideo = CloningVideoLibrary.findLessonById(lessonId)
                        },
                        onStartRandomChallenge = { startRandomAnimalChallenge() },
                        onGoToBuilder = { activeTab = 1 }
                    )
                }
            }
        }

        // Live floating dragged cell chip following mouse pointer or finger
        activeDrag?.let { payload ->
            val relX = (dragPointerRoot.x - rootOffset.x).roundToInt()
            val relY = (dragPointerRoot.y - rootOffset.y).roundToInt()
            Surface(
                color = payload.accent,
                shape = RoundedCornerShape(14.dp),
                shadowElevation = 12.dp,
                modifier = Modifier
                    .zIndex(50f)
                    .offset { IntOffset((relX - 90).coerceAtLeast(0), (relY - 40).coerceAtLeast(0)) }
                    .border(2.dp, Color.White, RoundedCornerShape(14.dp))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DragIndicator,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = payload.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                }
            }
        }

        // Animated Fusion Ceremony Overlay triggered on "Klonu Üret & Sonucu Gör"
        pendingFusionResult?.let { fusionRes ->
            CloneFusionAnimationOverlay(
                result = fusionRes,
                onAnimationComplete = {
                    lastResult = fusionRes
                    pendingFusionResult = null
                    onAwardXp(fusionRes.xpEarned)
                    activeTab = 2
                }
            )
        }
    }

    // Simple studio-narrated remediation video when the user misses "Neden oluşmadı?"
    activeRemediationVideo?.let { lesson ->
        TurkishVideoPlayerDialog(
            lesson = lesson,
            onDismiss = { activeRemediationVideo = null },
            isWatched = lesson.id in watchedVideoIds,
            onVideoCompleted = onVideoCompleted
        )
    }
}

@Composable
private fun WorkshopTabButton(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    tag: String,
    modifier: Modifier = Modifier
) {
    val bg by animateColorAsState(
        targetValue = if (selected) CobaltBluePrimary else Color.Transparent,
        label = "ws_tab_bg_$label"
    )
    val fg by animateColorAsState(
        targetValue = if (selected) OnCobaltBlue else SlateBlueTextSecondary,
        label = "ws_tab_fg_$label"
    )
    Row(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(12.dp))
            .background(bg)
            .clickable(onClick = onClick)
            .padding(horizontal = 4.dp, vertical = 9.dp)
            .testTag(tag),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = fg, modifier = Modifier.size(15.dp))
        Spacer(modifier = Modifier.width(3.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun SpeciesSelectorTab(
    selectedSpecies: ClonedSpecies,
    onSelectSpecies: (ClonedSpecies) -> Unit,
    onGoToBuilder: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Pinned at the TOP of Hayvanlar tab so users can jump straight to the lab without scrolling!
        Button(
            onClick = onGoToBuilder,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("workshop_start_with_species_button"),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = CobaltBluePrimary,
                contentColor = OnCobaltBlue
            )
        ) {
            Icon(imageVector = Icons.Rounded.Science, contentDescription = null, modifier = Modifier.size(19.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "${selectedSpecies.displayName} İle Laboratuvara Geç →",
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "Önce klonlamak istediğin hayvan türünü seç (her türün zorluğu farklıdır; örneğin koyun kurbağadan kolaydır):",
                style = MaterialTheme.typography.bodySmall,
                color = SlateBlueTextSecondary
            )

            ClonedSpecies.entries.forEach { species ->
            val selected = species == selectedSpecies
            Surface(
                color = if (selected) species.accentColor.copy(alpha = 0.12f) else PureWhiteCard,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(18.dp))
                    .border(
                        width = if (selected) 2.dp else 1.dp,
                        color = if (selected) species.accentColor else IceBlueBorder,
                        shape = RoundedCornerShape(18.dp)
                    )
                    .clickable { onSelectSpecies(species) }
                    .testTag("species_card_${species.id}")
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CloneAnimalPortrait(
                        species = species,
                        coatColor = when (species) {
                            ClonedSpecies.FROG -> Color(0xFF22C55E)
                            ClonedSpecies.CAT -> Color(0xFFF59E0B)
                            ClonedSpecies.HORSE -> Color(0xFF92400E)
                            ClonedSpecies.DOG -> Color(0xFFD97706)
                            ClonedSpecies.MONKEY -> Color(0xFF78350F)
                            else -> Color(0xFFF3F4F6)
                        },
                        accentColor = when (species) {
                            ClonedSpecies.COW -> Color(0xFF1F2937)
                            ClonedSpecies.FROG -> Color(0xFF14532D)
                            ClonedSpecies.MOUSE -> Color(0xFFFDA4AF)
                            ClonedSpecies.MONKEY -> Color(0xFFFDE68A)
                            ClonedSpecies.CAT -> Color(0xFF78350F)
                            else -> Color(0xFF451A03)
                        },
                        size = 54.dp
                    )
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${species.displayName} (${species.famousExample}, ${species.year})",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = InkNavyTextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            Surface(
                                color = species.accentColor.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = species.difficultyLabel,
                                    style = LabMonoStyle.copy(fontSize = 10.sp),
                                    color = species.accentColor,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            repeat(5) { idx ->
                                Box(
                                    modifier = Modifier
                                        .width(18.dp)
                                        .height(5.dp)
                                        .clip(RoundedCornerShape(3.dp))
                                        .background(
                                            if (idx < species.difficultyLevel) species.accentColor else IceBlueBorder
                                        )
                                )
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Taban %${species.baseSuccessPercent} • ${species.gestationLabel}",
                                style = LabMonoStyle.copy(fontSize = 10.sp),
                                color = SlateBlueTextSecondary
                            )
                        }
                        Text(
                            text = species.scienceNote,
                            style = MaterialTheme.typography.bodySmall,
                            color = SlateBlueTextSecondary
                        )
                    }
                }
            }
        }

        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DragDropBuilderTab(
    targetSpecies: ClonedSpecies,
    isRandomChallenge: Boolean,
    challengeRound: Int,
    poolSpeciesFilter: ClonedSpecies?,
    onSelectPoolSpecies: (ClonedSpecies?) -> Unit,
    selectedCytoplasm: CytoplasmOption?,
    selectedDonorCell: DonorCellOption?,
    hoveringCyto: Boolean,
    hoveringDonor: Boolean,
    dragHintMessage: String?,
    onCytoBounds: (Rect) -> Unit,
    onDonorBounds: (Rect) -> Unit,
    onClearCytoplasm: () -> Unit,
    onClearDonorCell: () -> Unit,
    onTapWithoutDrag: (String) -> Unit,
    onDragStart: (DragPayload, Offset) -> Unit,
    onDragMove: (Offset) -> Unit,
    onDragEnd: () -> Unit,
    onDragCancel: () -> Unit,
    onFuseAndPreview: () -> Unit
) {
    val visibleCyto = remember(poolSpeciesFilter) {
        if (poolSpeciesFilter != null) {
            CloneWorkshopData.cytoplasmPool.filter { it.species == poolSpeciesFilter }
        } else {
            CloneWorkshopData.cytoplasmPool
        }
    }
    val visibleDonors = remember(poolSpeciesFilter) {
        if (poolSpeciesFilter != null) {
            CloneWorkshopData.donorCellPool.filter { it.species == poolSpeciesFilter }
        } else {
            CloneWorkshopData.donorCellPool
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Active Random Animal Mission Banner when launched from Lookalike Quiz!
        AnimatedVisibility(visible = isRandomChallenge) {
            Surface(
                color = targetSpecies.accentColor.copy(alpha = 0.14f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.5.dp, targetSpecies.accentColor.copy(alpha = 0.6f), RoundedCornerShape(14.dp))
                    .testTag("workshop_random_mission_banner")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Pets,
                        contentDescription = null,
                        tint = targetSpecies.accentColor,
                        modifier = Modifier.size(20.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "RASTGELE GÖREV #$challengeRound • ${targetSpecies.displayName.uppercase()} (${targetSpecies.difficultyLabel})",
                            style = LabMonoStyle.copy(fontSize = 10.sp),
                            fontWeight = FontWeight.Bold,
                            color = targetSpecies.accentColor
                        )
                        Text(
                            text = "${targetSpecies.displayName} türüne ait sağlam sitoplazma ve 2n vücut hücresini bulup yuvalara sürükle!",
                            style = MaterialTheme.typography.labelSmall,
                            color = InkNavyTextPrimary
                        )
                    }
                }
            }
        }

        // PINNED Fusion Chamber at the top so BOTH drop slots are always visible while dragging!
        Surface(
            color = LabFrostSurface,
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.5.dp, CobaltBluePrimary.copy(alpha = 0.35f), RoundedCornerShape(20.dp))
        ) {
            Column(
                modifier = Modifier.padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    DropSlotBox(
                        title = "1. SİTOPLAZMA",
                        itemTitle = selectedCytoplasm?.title,
                        itemTrait = selectedCytoplasm?.shortTrait,
                        accent = selectedCytoplasm?.species?.accentColor ?: SkyAzureTertiary,
                        isTrap = selectedCytoplasm?.isTrap == true,
                        isHovering = hoveringCyto,
                        onClear = if (selectedCytoplasm != null) onClearCytoplasm else null,
                        modifier = Modifier
                            .weight(1f)
                            .onGloballyPositioned { onCytoBounds(it.boundsInRoot()) }
                            .testTag("drop_slot_cytoplasm")
                    )
                    DropSlotBox(
                        title = "2. VÜCUT HÜCRESİ",
                        itemTitle = selectedDonorCell?.title,
                        itemTrait = selectedDonorCell?.shortTrait,
                        accent = selectedDonorCell?.species?.accentColor ?: GeneticAmberSecondary,
                        isTrap = selectedDonorCell?.isTrap == true,
                        isHovering = hoveringDonor,
                        onClear = if (selectedDonorCell != null) onClearDonorCell else null,
                        modifier = Modifier
                            .weight(1f)
                            .onGloballyPositioned { onDonorBounds(it.boundsInRoot()) }
                            .testTag("drop_slot_donor")
                    )
                }

                AnimatedVisibility(visible = dragHintMessage != null) {
                    Surface(
                        color = GeneticAmberSecondary.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = dragHintMessage.orEmpty(),
                            style = MaterialTheme.typography.labelSmall,
                            color = InkNavyTextPrimary,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }

                Button(
                    onClick = onFuseAndPreview,
                    enabled = selectedCytoplasm != null && selectedDonorCell != null,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CobaltBluePrimary,
                        contentColor = OnCobaltBlue
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("workshop_fuse_button")
                ) {
                    Icon(imageVector = Icons.Rounded.Biotech, contentDescription = null, modifier = Modifier.size(19.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (selectedCytoplasm != null && selectedDonorCell != null) {
                            "Klonu Üret & Sonucu Gör"
                        } else {
                            "Yukarıdaki 2 Yuvaya Sürükleyip Bırak"
                        },
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Scrollable body below: FlowRow species chips (ZERO stuck LazyRow!) + 2-column draggable grids
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Wrapping species filter chips — switch between ANY animal with 1 tap!
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                SpeciesFilterChip(
                    label = "Tümü (${CloneWorkshopData.cytoplasmPool.size}+${CloneWorkshopData.donorCellPool.size})",
                    selected = poolSpeciesFilter == null,
                    accent = CobaltBluePrimary,
                    onClick = { onSelectPoolSpecies(null) },
                    tag = "workshop_filter_all"
                )
                ClonedSpecies.entries.forEach { sp ->
                    SpeciesFilterChip(
                        label = sp.displayName.substringBefore(" "),
                        selected = poolSpeciesFilter == sp,
                        accent = sp.accentColor,
                        onClick = { onSelectPoolSpecies(sp) },
                        tag = "workshop_filter_${sp.id}"
                    )
                }
            }

            // Pool 1: Cytoplasm Options in a clean 2-column grid (no LazyRow drag conflict!)
            Text(
                text = "Sitoplazma Havuzu (${visibleCyto.size}) — Tut ve 1. yuvaya sürükle",
                style = MaterialTheme.typography.labelLarge,
                color = InkNavyTextPrimary,
                fontWeight = FontWeight.Bold
            )
            visibleCyto.chunked(2).forEach { pair ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    pair.forEach { option ->
                        val isPlaced = selectedCytoplasm?.id == option.id
                        DraggableCellCard(
                            title = option.title,
                            subtitle = option.shortTrait,
                            speciesBadge = option.species.displayName.substringBefore(" "),
                            accent = option.species.accentColor,
                            isPlaced = isPlaced,
                            isTrap = option.isTrap,
                            onTapWithoutDrag = { onTapWithoutDrag("1. Sitoplazma") },
                            onDragStart = { ptr -> onDragStart(DragPayload.Cytoplasm(option), ptr) },
                            onDragMove = onDragMove,
                            onDragEnd = onDragEnd,
                            onDragCancel = onDragCancel,
                            tag = "cyto_option_${option.id}",
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Pool 2: Donor Body Cell / Nucleus Options in a clean 2-column grid
            Text(
                text = "Vücut Hücresi Havuzu (${visibleDonors.size}) — Tut ve 2. yuvaya sürükle",
                style = MaterialTheme.typography.labelLarge,
                color = InkNavyTextPrimary,
                fontWeight = FontWeight.Bold
            )
            visibleDonors.chunked(2).forEach { pair ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    pair.forEach { option ->
                        val isPlaced = selectedDonorCell?.id == option.id
                        DraggableCellCard(
                            title = option.title,
                            subtitle = "${option.ploidyLabel} • ${option.shortTrait}",
                            speciesBadge = option.species.displayName.substringBefore(" "),
                            accent = option.species.accentColor,
                            isPlaced = isPlaced,
                            isTrap = option.isTrap,
                            onTapWithoutDrag = { onTapWithoutDrag("2. Vücut Hücresi") },
                            onDragStart = { ptr -> onDragStart(DragPayload.DonorCell(option), ptr) },
                            onDragMove = onDragMove,
                            onDragEnd = onDragEnd,
                            onDragCancel = onDragCancel,
                            tag = "donor_option_${option.id}",
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun SpeciesFilterChip(
    label: String,
    selected: Boolean,
    accent: Color,
    onClick: () -> Unit,
    tag: String
) {
    Surface(
        color = if (selected) accent else PureWhiteCard,
        shape = RoundedCornerShape(50),
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(50))
            .border(1.dp, if (selected) accent else IceBlueBorder, RoundedCornerShape(50))
            .clickable(onClick = onClick)
            .testTag(tag)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = if (selected) Color.White else InkNavyTextPrimary,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
        )
    }
}

@Composable
private fun DropSlotBox(
    title: String,
    itemTitle: String?,
    itemTrait: String?,
    accent: Color,
    isTrap: Boolean,
    isHovering: Boolean,
    onClear: (() -> Unit)?,
    modifier: Modifier = Modifier
) {
    val borderColor = when {
        isHovering -> SapphireSuccess
        itemTitle != null -> accent
        else -> IceBlueBorder
    }
    Surface(
        color = when {
            isHovering -> SapphireSuccess.copy(alpha = 0.16f)
            itemTitle != null -> accent.copy(alpha = 0.10f)
            else -> PureWhiteCard
        },
        shape = RoundedCornerShape(15.dp),
        modifier = modifier
            .height(92.dp)
            .border(if (isHovering || itemTitle != null) 2.dp else 1.25.dp, borderColor, RoundedCornerShape(15.dp))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (isHovering) "BURAYA BIRAK!" else title,
                    style = LabMonoStyle.copy(fontSize = 9.sp),
                    color = if (isHovering) SapphireSuccess else SlateBlueTextSecondary,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )
                Spacer(modifier = Modifier.height(4.dp))
                if (itemTitle != null) {
                    Text(
                        text = itemTitle,
                        style = MaterialTheme.typography.labelMedium,
                        color = InkNavyTextPrimary,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (itemTrait != null) {
                        Text(
                            text = itemTrait,
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp),
                            color = accent,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                } else {
                    Text(
                        text = "Sürükle bırak",
                        style = MaterialTheme.typography.labelSmall,
                        color = SlateBlueTextSecondary.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center
                    )
                }
            }
            if (onClear != null) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .minimumInteractiveComponentSize()
                        .clickable(onClick = onClear)
                        .padding(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Temizle",
                        tint = SlateBlueTextSecondary,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun DraggableCellCard(
    title: String,
    subtitle: String,
    speciesBadge: String,
    accent: Color,
    isPlaced: Boolean,
    isTrap: Boolean,
    onTapWithoutDrag: () -> Unit,
    onDragStart: (Offset) -> Unit,
    onDragMove: (Offset) -> Unit,
    onDragEnd: () -> Unit,
    onDragCancel: () -> Unit,
    tag: String,
    modifier: Modifier = Modifier
) {
    var topLeftInRoot by remember { mutableStateOf(Offset.Zero) }
    var lastLocalDrag by remember { mutableStateOf(Offset.Zero) }

    Surface(
        color = if (isPlaced) accent.copy(alpha = 0.14f) else PureWhiteCard,
        shape = RoundedCornerShape(14.dp),
        modifier = modifier
            .onGloballyPositioned { topLeftInRoot = it.positionInRoot() }
            .pointerInput(tag) {
                detectDragGestures(
                    onDragStart = { startOffset ->
                        lastLocalDrag = startOffset
                        onDragStart(topLeftInRoot + startOffset)
                    },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        lastLocalDrag += dragAmount
                        onDragMove(topLeftInRoot + lastLocalDrag)
                    },
                    onDragEnd = { onDragEnd() },
                    onDragCancel = { onDragCancel() }
                )
            }
            .clip(RoundedCornerShape(14.dp))
            .border(
                width = if (isPlaced) 2.dp else 1.dp,
                color = if (isPlaced) accent else IceBlueBorder,
                shape = RoundedCornerShape(14.dp)
            )
            .clickable(onClick = onTapWithoutDrag)
            .testTag(tag)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = accent.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = speciesBadge,
                        style = LabMonoStyle.copy(fontSize = 9.sp),
                        color = accent,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                Icon(
                    imageVector = if (isPlaced) Icons.Rounded.CheckCircle else Icons.Rounded.DragIndicator,
                    contentDescription = "Tut ve Sürükle",
                    tint = if (isPlaced) accent else SlateBlueTextSecondary.copy(alpha = 0.65f),
                    modifier = Modifier.size(16.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = InkNavyTextPrimary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                color = SlateBlueTextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun LookalikeQuizAndOutcomeTab(
    result: CloneWorkshopResult?,
    quizSelection: LookalikeGuess?,
    failureQuizSelection: CloneFailureReason?,
    quizSubmitted: Boolean,
    watchedVideoIds: Set<String>,
    onSelectQuizOption: (LookalikeGuess) -> Unit,
    onSelectFailureOption: (CloneFailureReason) -> Unit,
    onSubmitQuiz: () -> Unit,
    onOpenRemediationVideo: (String) -> Unit,
    onStartRandomChallenge: () -> Unit,
    onGoToBuilder: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (result == null) {
            Surface(
                color = PureWhiteCard,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, IceBlueBorder, RoundedCornerShape(20.dp))
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Science,
                        contentDescription = null,
                        tint = CobaltBluePrimary,
                        modifier = Modifier.size(40.dp)
                    )
                    Text(
                        text = "Önce bir klon üret!",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = InkNavyTextPrimary
                    )
                    Text(
                        text = "Sürükle-Bırak sekmesinde sitoplazma ve vücut hücresini yuvalara bırakıp “Klonu Üret” düğmesine bastığında burada sonucuna göre soru açılacak.",
                        style = MaterialTheme.typography.bodySmall,
                        color = SlateBlueTextSecondary,
                        textAlign = TextAlign.Center
                    )
                    Button(
                        onClick = onGoToBuilder,
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CobaltBluePrimary, contentColor = OnCobaltBlue)
                    ) {
                        Text("Sürükle-Bırak Laboratuvarına Git", fontWeight = FontWeight.Bold)
                    }
                }
            }
            return@Column
        }

        if (result.succeeded) {
            // Success path: "Hangisine benzer?" quiz (+30 XP bonus)
            Surface(
                color = PureWhiteCard,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.5.dp, GeneticAmberSecondary.copy(alpha = 0.6f), RoundedCornerShape(20.dp))
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        color = GeneticAmberSecondary.copy(alpha = 0.18f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "SORU • +${CloneWorkshopData.LOOKALIKE_BONUS_XP} BONUS PUAN",
                            style = LabMonoStyle.copy(fontSize = 10.sp),
                            color = GeneticAmberSecondary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = "Ürettiğin bu ${result.species.displayName.lowercase()} klonu en çok hangisine benzer?",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = InkNavyTextPrimary
                    )

                    LookalikeGuess.entries.forEach { option ->
                        val isSelected = quizSelection == option
                        val showAsRight = quizSubmitted && option.isScientificallyAccurate
                        val showAsWrong = quizSubmitted && isSelected && !option.isScientificallyAccurate

                        val borderColor = when {
                            showAsRight -> SapphireSuccess
                            showAsWrong -> Color(0xFFEF4444)
                            isSelected -> CobaltBluePrimary
                            else -> IceBlueBorder
                        }
                        val bgColor = when {
                            showAsRight -> SapphireSuccess.copy(alpha = 0.14f)
                            showAsWrong -> Color(0xFFEF4444).copy(alpha = 0.12f)
                            isSelected -> CobaltBlueContainer
                            else -> LabFrostSurface
                        }

                        val optionLabel = when (option) {
                            LookalikeGuess.DONOR_OWNER -> "${option.title} (${result.donorCell.title})"
                            LookalikeGuess.CYTOPLASM_OWNER -> "${option.title} (${result.cytoplasm.title})"
                            else -> option.title
                        }

                        Surface(
                            color = bgColor,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(14.dp))
                                .border(if (isSelected || showAsRight || showAsWrong) 2.dp else 1.dp, borderColor, RoundedCornerShape(14.dp))
                                .clickable(enabled = !quizSubmitted) { onSelectQuizOption(option) }
                                .testTag("lookalike_option_${option.id}")
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(borderColor.copy(alpha = 0.2f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = option.badge,
                                        style = LabMonoStyle,
                                        fontWeight = FontWeight.Bold,
                                        color = if (borderColor == IceBlueBorder) InkNavyTextPrimary else borderColor
                                    )
                                }
                                Text(
                                    text = optionLabel,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = InkNavyTextPrimary,
                                    fontWeight = if (isSelected || showAsRight) FontWeight.Bold else FontWeight.Medium,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }

                    if (!quizSubmitted) {
                        Button(
                            onClick = onSubmitQuiz,
                            enabled = quizSelection != null,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CobaltBluePrimary,
                                contentColor = OnCobaltBlue
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("lookalike_submit_button")
                        ) {
                            Text("Cevabımı Kontrol Et", fontWeight = FontWeight.Bold)
                        }
                    } else {
                        val picked = quizSelection ?: LookalikeGuess.DONOR_OWNER
                        val isRight = picked.isScientificallyAccurate
                        Surface(
                            color = if (isRight) SapphireSuccess.copy(alpha = 0.16f) else GeneticAmberSecondary.copy(alpha = 0.16f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = CloneWorkshopData.lookalikeFeedbackFor(picked, result.donorCell),
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = InkNavyTextPrimary,
                                modifier = Modifier.padding(12.dp)
                            )
                        }

                        Button(
                            onClick = onStartRandomChallenge,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SapphireSuccess,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("workshop_random_next_game_button")
                        ) {
                            Icon(imageVector = Icons.Rounded.Pets, contentDescription = null, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Yeni Oyun: Rastgele Hayvan Klonla →",
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        } else {
            // Failure path: "Bu klon neden oluşmadı?" quiz + simple video remediation if answered wrongly!
            val actualReason = result.primaryFailureReason ?: CloneFailureReason.LOW_QUALITY_CELL
            val quizOptions = remember(result) {
                CloneWorkshopData.buildFailureQuizOptions(
                    actualReason = actualReason,
                    seed = (result.cytoplasm.id + result.donorCell.id).hashCode()
                )
            }
            val badges = listOf("A", "B", "C", "D")

            Surface(
                color = PureWhiteCard,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.5.dp, Color(0xFFEF4444).copy(alpha = 0.55f), RoundedCornerShape(20.dp))
                    .testTag("failure_reason_quiz_card")
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        color = Color(0xFFEF4444).copy(alpha = 0.14f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "KLON OLUŞMADI • +${CloneWorkshopData.LOOKALIKE_BONUS_XP} BONUS PUAN",
                            style = LabMonoStyle.copy(fontSize = 10.sp),
                            color = Color(0xFFDC2626),
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = "Bu klon neden oluşmadı?",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = InkNavyTextPrimary
                    )
                    Text(
                        text = "Seçtiğin hücreleri düşün: sence birleştirme neden başarısız oldu? Doğru bilirsen bonus puan kazanırsın; bilemezsen kısa bir videoyla anlatacağız.",
                        style = MaterialTheme.typography.bodySmall,
                        color = SlateBlueTextSecondary
                    )

                    quizOptions.forEachIndexed { idx, option ->
                        val isSelected = failureQuizSelection == option
                        val showAsRight = quizSubmitted && option == actualReason
                        val showAsWrong = quizSubmitted && isSelected && option != actualReason

                        val borderColor = when {
                            showAsRight -> SapphireSuccess
                            showAsWrong -> Color(0xFFEF4444)
                            isSelected -> CobaltBluePrimary
                            else -> IceBlueBorder
                        }
                        val bgColor = when {
                            showAsRight -> SapphireSuccess.copy(alpha = 0.14f)
                            showAsWrong -> Color(0xFFEF4444).copy(alpha = 0.12f)
                            isSelected -> CobaltBlueContainer
                            else -> LabFrostSurface
                        }

                        Surface(
                            color = bgColor,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(14.dp))
                                .border(if (isSelected || showAsRight || showAsWrong) 2.dp else 1.dp, borderColor, RoundedCornerShape(14.dp))
                                .clickable(enabled = !quizSubmitted) { onSelectFailureOption(option) }
                                .testTag("failure_option_${option.id}")
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(borderColor.copy(alpha = 0.2f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = badges.getOrElse(idx) { "?" },
                                        style = LabMonoStyle,
                                        fontWeight = FontWeight.Bold,
                                        color = if (borderColor == IceBlueBorder) InkNavyTextPrimary else borderColor
                                    )
                                }
                                Text(
                                    text = option.optionText,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = InkNavyTextPrimary,
                                    fontWeight = if (isSelected || showAsRight) FontWeight.Bold else FontWeight.Medium,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }

                    if (!quizSubmitted) {
                        Button(
                            onClick = onSubmitQuiz,
                            enabled = failureQuizSelection != null,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CobaltBluePrimary,
                                contentColor = OnCobaltBlue
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("failure_submit_button")
                        ) {
                            Text("Cevabımı Kontrol Et", fontWeight = FontWeight.Bold)
                        }
                    } else {
                        val isRight = failureQuizSelection == actualReason
                        val videoLesson = CloningVideoLibrary.findLessonById(actualReason.remediationLessonId)
                        val isWatched = actualReason.remediationLessonId in watchedVideoIds

                        Surface(
                            color = if (isRight) SapphireSuccess.copy(alpha = 0.16f) else GeneticAmberSecondary.copy(alpha = 0.18f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = if (isRight) {
                                    "Harika tespit (+${CloneWorkshopData.LOOKALIKE_BONUS_XP} XP)! ${actualReason.shortExplanation}"
                                } else {
                                    "Tam değil! Doğru neden: ${actualReason.optionText}. ${actualReason.shortExplanation}"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = InkNavyTextPrimary,
                                modifier = Modifier.padding(12.dp)
                            )
                        }

                        if (!isRight && videoLesson != null) {
                            Button(
                                onClick = { onOpenRemediationVideo(actualReason.remediationLessonId) },
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = CobaltBluePrimary,
                                    contentColor = OnCobaltBlue
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("failure_watch_video_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.PlayCircle,
                                    contentDescription = "Videoyla Anlat",
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isWatched) "Basit Videoyu Tekrar İzle (${videoLesson.title}) ✓" else "Basit Videoyla Anlat: ${videoLesson.title}",
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = onGoToBuilder,
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = LabFrostSurface,
                                    contentColor = InkNavyTextPrimary
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .border(1.dp, IceBlueBorder, RoundedCornerShape(14.dp))
                            ) {
                                Text("Tekrar Dene", fontWeight = FontWeight.Bold, maxLines = 1)
                            }
                            Button(
                                onClick = onStartRandomChallenge,
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = SapphireSuccess,
                                    contentColor = Color.White
                                ),
                                modifier = Modifier
                                    .weight(1.3f)
                                    .height(48.dp)
                                    .testTag("workshop_random_next_game_button")
                            ) {
                                Text("Rastgele Görev", fontWeight = FontWeight.Bold, maxLines = 1)
                            }
                        }
                    }
                }
            }
        }

        // Outcome Card: on failure, reveal detailed diagnosis ONLY AFTER answering "Neden oluşmadı?" so we don't spoil the quiz!
        if (result.succeeded || quizSubmitted) {
            val accent = if (result.succeeded) SapphireSuccess else Color(0xFFEF4444)
            Surface(
                color = PureWhiteCard,
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, accent.copy(alpha = 0.6f), RoundedCornerShape(22.dp))
                    .testTag("workshop_result_card")
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CloneAnimalPortrait(
                        species = result.species,
                        coatColor = result.donorCell.coatColor,
                        accentColor = result.donorCell.accentCoatColor,
                        size = 92.dp
                    )
                    Text(
                        text = result.title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = accent,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = result.verdictSummary,
                        style = MaterialTheme.typography.bodySmall,
                        color = InkNavyTextPrimary,
                        textAlign = TextAlign.Center
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(LabFrostSurface)
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        DnaContributionBar("Çekirdek DNA (Vücut Hücresi)", result.nuclearDnaPercent, CobaltBluePrimary)
                        DnaContributionBar("Mitokondriyal DNA (Sitoplazma)", result.mtDnaPercent, SkyAzureTertiary)
                        DnaContributionBar("Taşıyıcı Anne DNA", result.surrogateDnaPercent, GeneticAmberSecondary)
                    }

                    Text(
                        text = result.phenotypeNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = SlateBlueTextSecondary,
                        textAlign = TextAlign.Center
                    )

                    if (result.warnings.isNotEmpty()) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            result.warnings.forEach { warn ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(Color(0xFFEF4444).copy(alpha = 0.10f))
                                        .padding(10.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Warning,
                                        contentDescription = null,
                                        tint = Color(0xFFDC2626),
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = warn,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = InkNavyTextPrimary
                                    )
                                }
                            }
                        }
                    }

                    Surface(
                        color = CobaltBlueContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "Klon Üretimi: +${result.xpEarned} XP",
                            style = LabMonoStyle,
                            color = CobaltBluePrimary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DnaContributionBar(
    label: String,
    percent: Int,
    color: Color
) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = InkNavyTextPrimary)
            Text(text = "%$percent", style = LabMonoStyle, color = color, fontWeight = FontWeight.Bold)
        }
        LinearProgressIndicator(
            progress = { (percent / 100f).coerceIn(0f, 1f) },
            color = color,
            trackColor = IceBlueBorder,
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(4.dp))
        )
    }
}
