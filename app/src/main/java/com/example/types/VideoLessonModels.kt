package com.example.types

import androidx.annotation.DrawableRes
import androidx.annotation.RawRes

enum class VideoCategory(val label: String) {
    FEATURE_DOLLY("DOLLY ÖZEL DERS"),
    STAGE_ROLE("KLONLAMA AŞAMASI"),
    TERM_CONCEPT("TEMEL TERİM")
}

enum class VideoVisualSceneType {
    // Dolly high-school comprehensive lesson scenes
    DOLLY_INTRO_1996,
    DOLLY_THREE_SHEEP,
    DOLLY_MAMMARY_G0,
    DOLLY_ENUCLEATION_PIPE,
    DOLLY_FUSION_SPARK,
    DOLLY_FUNNEL_277_1,
    DOLLY_BIRTH_IDENTITY,
    DOLLY_TELOMERE_ETHICS,

    // Core stage analogy scenes
    SHEEP_A_KITCHEN,
    SHEEP_A_EMPTY_NOTEBOOK,
    SHEEP_A_BATTERY_MTDNA,
    SHEEP_B_RECIPE_BOOK,
    SHEEP_B_USB_CODE,
    SHEEP_B_PAUSE_G0,
    LAB_SWAP_CHIP,
    LAB_JUMP_START,
    LAB_CELL_DIVISION,
    SHEEP_C_GREENHOUSE,
    SHEEP_C_NO_DNA,

    // Core term analogy scenes
    TERM_PHOTOCOPY,
    TERM_DNA_LIBRARY,
    TERM_TWINS_SPLIT,
    TERM_CAR_VS_SPARE_PARTS,
    TERM_EDIT_VS_COPY,
    TERM_ENVIRONMENT_SEEDS
}

data class VideoScene(
    val id: String,
    val title: String,
    val visualBadge: String,
    val analogyTag: String,
    val narrationText: String,
    val subtitleText: String,
    val durationSeconds: Int,
    val sceneType: VideoVisualSceneType,
    @DrawableRes val photoRes: Int? = null,
    @RawRes val audioRes: Int? = null,
    val startMs: Int = 0
)

data class VideoLesson(
    val id: String,
    val title: String,
    val shortTitle: String,
    val durationLabel: String,
    val category: VideoCategory,
    val levelLabel: String,
    val summary: String,
    val keyTakeaway: String,
    val relatedDiagrams: Set<VisualDiagramType>,
    val scenes: List<VideoScene>,
    @DrawableRes val thumbnailRes: Int? = null,
    @RawRes val audioRes: Int? = null,
    val totalDurationMs: Int = 0
)

data class SimpleRemediationGuide(
    val shortTitle: String,
    val plainMeaning: String,
    val everydayAnalogy: String,
    val quickBullets: List<String>
)
