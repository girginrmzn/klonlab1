package com.example.data

import androidx.compose.ui.graphics.Color

enum class ClonedSpecies(
    val id: String,
    val displayName: String,
    val famousExample: String,
    val year: Int,
    val difficultyLevel: Int, // 1 (Kolay) .. 5 (Uzman)
    val difficultyLabel: String,
    val baseSuccessPercent: Int,
    val gestationLabel: String,
    val scienceNote: String,
    val accentColor: Color,
    val badgeShort: String
) {
    SHEEP(
        id = "sheep",
        displayName = "Koyun",
        famousExample = "Dolly",
        year = 1996,
        difficultyLevel = 1,
        difficultyLabel = "Kolay",
        baseSuccessPercent = 78,
        gestationLabel = "~148 gün",
        scienceNote = "Evcil koyun yumurtası dayanıklıdır; G0 eşlemesi ve nakil kurbağaya göre daha toleranslıdır.",
        accentColor = Color(0xFF2563EB),
        badgeShort = "KY"
    ),
    COW(
        id = "cow",
        displayName = "Sığır (İnek)",
        famousExample = "Noto & Kaga",
        year = 1998,
        difficultyLevel = 2,
        difficultyLabel = "Kolay–Orta",
        baseSuccessPercent = 68,
        gestationLabel = "~280 gün",
        scienceNote = "Tarımda yüksek verimli ırkları korumak için denenir; uzun gebelikte plasenta takibi önemlidir.",
        accentColor = Color(0xFF0D9488),
        badgeShort = "SG"
    ),
    CAT(
        id = "cat",
        displayName = "Kedi",
        famousExample = "CC (Copy Cat)",
        year = 2001,
        difficultyLevel = 3,
        difficultyLabel = "Orta",
        baseSuccessPercent = 58,
        gestationLabel = "~65 gün",
        scienceNote = "Kürk sürprizi: X-kromozomu inaktivasyonu nedeniyle yavrunun desenleri DNA vericisinden farklı çıkabilir!",
        accentColor = Color(0xFFF59E0B),
        badgeShort = "KD"
    ),
    MOUSE(
        id = "mouse",
        displayName = "Fare",
        famousExample = "Cumulina",
        year = 1997,
        difficultyLevel = 3,
        difficultyLabel = "Orta",
        baseSuccessPercent = 52,
        gestationLabel = "~20 gün",
        scienceNote = "Yumurta hücresi çok küçüktür; mikropipetle çekirdek transferi yüksek el hassasiyeti gerektirir.",
        accentColor = Color(0xFF6366F1),
        badgeShort = "FR"
    ),
    HORSE(
        id = "horse",
        displayName = "At",
        famousExample = "Prometea",
        year = 2003,
        difficultyLevel = 4,
        difficultyLabel = "Zor",
        baseSuccessPercent = 42,
        gestationLabel = "~340 gün",
        scienceNote = "Embriyo aktivasyonu hassastır ve uzun gebelik süresinde düşük riski yüksektir.",
        accentColor = Color(0xFFB45309),
        badgeShort = "AT"
    ),
    FROG(
        id = "frog",
        displayName = "Kurbağa",
        famousExample = "Xenopus",
        year = 1962,
        difficultyLevel = 4,
        difficultyLabel = "Zor",
        baseSuccessPercent = 36,
        gestationLabel = "~1–3 hafta larva",
        scienceNote = "Koyundan daha zordur: Suda gelişen yumurtalar sıcaklık değişimine çok hassastır ve anomali oranı yüksektir.",
        accentColor = Color(0xFF16A34A),
        badgeShort = "KR"
    ),
    DOG(
        id = "dog",
        displayName = "Köpek",
        famousExample = "Snuppy",
        year = 2005,
        difficultyLevel = 5,
        difficultyLabel = "Çok Zor",
        baseSuccessPercent = 28,
        gestationLabel = "~63 gün",
        scienceNote = "Olgun yumurta yakalamak çok güçtür; Snuppy için binden fazla embriyo denemesi yapılmıştır.",
        accentColor = Color(0xFFDC2626),
        badgeShort = "KP"
    ),
    MONKEY(
        id = "monkey",
        displayName = "Maymun",
        famousExample = "Zhong Zhong",
        year = 2018,
        difficultyLevel = 5,
        difficultyLabel = "Uzman",
        baseSuccessPercent = 19,
        gestationLabel = "~165 gün",
        scienceNote = "Primat DNA’sı yeniden programlamaya güçlü direnç gösterir; özel epigenetik destek şarttır.",
        accentColor = Color(0xFF7C3AED),
        badgeShort = "MY"
    )
}

data class CytoplasmOption(
    val id: String,
    val species: ClonedSpecies,
    val title: String,
    val shortTrait: String,
    val isEnucleated: Boolean,
    val qualityDelta: Int,
    val mtDnaTrait: String,
    val isTrap: Boolean = false,
    val warningNote: String? = null
)

data class DonorCellOption(
    val id: String,
    val species: ClonedSpecies,
    val title: String,
    val shortTrait: String,
    val ploidyLabel: String,
    val isDiploid: Boolean,
    val isG0Synced: Boolean,
    val qualityDelta: Int,
    val lookTraitLabel: String,
    val coatColor: Color,
    val accentCoatColor: Color,
    val isTrap: Boolean = false,
    val warningNote: String? = null
)

enum class LookalikeGuess(
    val id: String,
    val badge: String,
    val title: String,
    val isScientificallyAccurate: Boolean
) {
    DONOR_OWNER(
        id = "donor",
        badge = "A",
        title = "Vücut hücresini (DNA) veren canlıya",
        isScientificallyAccurate = true
    ),
    CYTOPLASM_OWNER(
        id = "cytoplasm",
        badge = "B",
        title = "Sitoplazmayı (yumurtayı) veren canlıya",
        isScientificallyAccurate = false
    ),
    SURROGATE_MOTHER(
        id = "surrogate",
        badge = "C",
        title = "Embriyoyu büyüten taşıyıcı anneye",
        isScientificallyAccurate = false
    ),
    RANDOM_LOOK(
        id = "random",
        badge = "D",
        title = "Hiçbirine, tamamen rastgele görünür",
        isScientificallyAccurate = false
    )
}

enum class CloneFailureReason(
    val id: String,
    val optionText: String,
    val shortExplanation: String,
    val remediationLessonId: String
) {
    UNENUCLEATED_EGG(
        id = "unenucleated_egg",
        optionText = "Yumurtanın eski çekirdeği çıkarılmadığı için fazla DNA (3n) oluştu",
        shortExplanation = "Enükleasyon yapılmadan yeni çekirdek eklenirse kromozom sayısı 3n olur ve embriyo bölünemez.",
        remediationLessonId = CloningVideoLibrary.VIDEO_ID_ENUCLEATION
    ),
    HAPLOID_GAMETE(
        id = "haploid_gamete",
        optionText = "Tam (2n) vücut hücresi yerine yarım (n) üreme hücresi kullanıldı",
        shortExplanation = "Klonlamada döllenme olmadığı için canlının tüm DNA planını taşıyan 2n vücut hücresi şarttır.",
        remediationLessonId = CloningVideoLibrary.VIDEO_ID_DNA
    ),
    SPECIES_MISMATCH(
        id = "species_mismatch",
        optionText = "Sitoplazma ile vücut hücresi farklı hayvan türlerinden seçildi",
        shortExplanation = "Farklı türlerin yumurta sinyalleri ve mitokondrileri birbiriyle uyum sağlamadığı için gelişim durur.",
        remediationLessonId = CloningVideoLibrary.VIDEO_ID_LAB
    ),
    CELL_NOT_G0(
        id = "cell_not_g0",
        optionText = "Vücut hücresi G0 dinlenme evresinde değildi veya yeniden programlanması zordu",
        shortExplanation = "Hücre bölünmeyi durdurup G0 evresine alınmadığında yeni DNA planı düzgün başlatılamaz.",
        remediationLessonId = CloningVideoLibrary.VIDEO_ID_G0
    ),
    LOW_QUALITY_CELL(
        id = "low_quality_cell",
        optionText = "Seçilen yumurta sitoplazması yetersiz olgunlukta, yaşlı veya çevresel stres görmüştü",
        shortExplanation = "Sağlıklı bir embriyo gelişimi için taze, sağlam zarlı ve enerjisi yüksek sitoplazma gerekir.",
        remediationLessonId = CloningVideoLibrary.VIDEO_ID_SHEEP_A
    )
}

data class CloneWorkshopResult(
    val species: ClonedSpecies,
    val cytoplasm: CytoplasmOption,
    val donorCell: DonorCellOption,
    val succeeded: Boolean,
    val successChancePercent: Int,
    val nuclearDnaPercent: Int,
    val mtDnaPercent: Int,
    val surrogateDnaPercent: Int,
    val title: String,
    val verdictSummary: String,
    val phenotypeNote: String,
    val warnings: List<String>,
    val xpEarned: Int,
    val primaryFailureReason: CloneFailureReason? = null
)

object CloneWorkshopData {
    // 32 rich cytoplasm / egg options (4 per species across all 8 species) + quality & trap varieties
    val cytoplasmPool: List<CytoplasmOption> = listOf(
        // Koyun (4)
        CytoplasmOption(
            id = "cyto_sheep_white",
            species = ClonedSpecies.SHEEP,
            title = "Beyaz Koyun Yumurtası",
            shortTrait = "Taze • Enükleasyon ✓",
            isEnucleated = true,
            qualityDelta = 12,
            mtDnaTrait = "Beyaz yüzlü koyun mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_sheep_black",
            species = ClonedSpecies.SHEEP,
            title = "Siyah Yüzlü Koyun Yumurtası",
            shortTrait = "Taze • Güçlü Mitokondri",
            isEnucleated = true,
            qualityDelta = 10,
            mtDnaTrait = "Siyah yüzlü koyun mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_sheep_unenuc",
            species = ClonedSpecies.SHEEP,
            title = "Çekirdekli Koyun Yumurtası",
            shortTrait = "Çekirdek mevcut (doğal)",
            isEnucleated = false,
            qualityDelta = -100,
            mtDnaTrait = "Eski çekirdek içeride kaldı",
            isTrap = true,
            warningNote = "Enükleasyon yapılmadığı için çifte DNA (3n) oluşur; embriyo gelişemez!"
        ),
        CytoplasmOption(
            id = "cyto_sheep_aged",
            species = ClonedSpecies.SHEEP,
            title = "Bekletilmiş Koyun Yumurtası",
            shortTrait = "Yaşlı • Düşük Enerji",
            isEnucleated = true,
            qualityDelta = -22,
            mtDnaTrait = "Zayıf mitokondri aktivitesi",
            isTrap = true,
            warningNote = "Uzun beklemiş sitoplazmada enerji düşüktür; başarı şansı ciddi azalır."
        ),
        // Sığır (4)
        CytoplasmOption(
            id = "cyto_cow_fresh",
            species = ClonedSpecies.COW,
            title = "Benekli Sığır Yumurtası",
            shortTrait = "Taze • Enükleasyon ✓",
            isEnucleated = true,
            qualityDelta = 8,
            mtDnaTrait = "Sığır mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_cow_nutrient",
            species = ClonedSpecies.COW,
            title = "Zengin Sığır Sitoplazması",
            shortTrait = "Besleyici • Yüksek Enerji",
            isEnucleated = true,
            qualityDelta = 12,
            mtDnaTrait = "Güçlü sığır mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_cow_holstein",
            species = ClonedSpecies.COW,
            title = "Holstein İnek Yumurtası",
            shortTrait = "Yüksek Uyum • Enükleasyon ✓",
            isEnucleated = true,
            qualityDelta = 10,
            mtDnaTrait = "Holstein sığır mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_cow_damaged",
            species = ClonedSpecies.COW,
            title = "İnce Zarlı Sığır Yumurtası",
            shortTrait = "Enükleasyon tamam • İnce zar",
            isEnucleated = true,
            qualityDelta = -28,
            mtDnaTrait = "Sızıntılı sitoplazma",
            isTrap = true,
            warningNote = "Yumurta zarı hasarlı olduğunda embriyo bütünlüğünü koruyamaz."
        ),
        // Kedi (4)
        CytoplasmOption(
            id = "cyto_cat_fresh",
            species = ClonedSpecies.CAT,
            title = "Tekir Kedi Yumurtası",
            shortTrait = "Taze • Enükleasyon ✓",
            isEnucleated = true,
            qualityDelta = 6,
            mtDnaTrait = "Tekir kedi mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_cat_calico",
            species = ClonedSpecies.CAT,
            title = "Sarman Kedi Sitoplazması",
            shortTrait = "Olgun • Enükleasyon ✓",
            isEnucleated = true,
            qualityDelta = 9,
            mtDnaTrait = "Sarman kedi mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_cat_siamese",
            species = ClonedSpecies.CAT,
            title = "Siyam Kedi Yumurtası",
            shortTrait = "Temiz Zar • Enükleasyon ✓",
            isEnucleated = true,
            qualityDelta = 8,
            mtDnaTrait = "Siyam kedi mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_cat_unenuc",
            species = ClonedSpecies.CAT,
            title = "Çekirdekli Kedi Yumurtası",
            shortTrait = "Çekirdek mevcut (doğal)",
            isEnucleated = false,
            qualityDelta = -100,
            mtDnaTrait = "Enükleasyon eksik",
            isTrap = true,
            warningNote = "Eski kedi çekirdeği çıkarılmadığı için kromozom sayısı bozulur (3n)."
        ),
        // Fare (4)
        CytoplasmOption(
            id = "cyto_mouse_fresh",
            species = ClonedSpecies.MOUSE,
            title = "Mikro Fare Yumurtası",
            shortTrait = "Küçük Hacim • Hassas",
            isEnucleated = true,
            qualityDelta = 4,
            mtDnaTrait = "Fare mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_mouse_lab",
            species = ClonedSpecies.MOUSE,
            title = "Stabilize Fare Sitoplazması",
            shortTrait = "Tamponlu • Enükleasyon ✓",
            isEnucleated = true,
            qualityDelta = 10,
            mtDnaTrait = "Laboratuvar faresi mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_mouse_young",
            species = ClonedSpecies.MOUSE,
            title = "Genç Fare Yumurtası",
            shortTrait = "Yüksek ATP • Enükleasyon ✓",
            isEnucleated = true,
            qualityDelta = 11,
            mtDnaTrait = "Genç fare mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_mouse_dry",
            species = ClonedSpecies.MOUSE,
            title = "Dondurulmuş Fare Yumurtası",
            shortTrait = "Çözülmüş • Mikro hacim",
            isEnucleated = true,
            qualityDelta = -24,
            mtDnaTrait = "Donma hasarlı mtDNA",
            isTrap = true,
            warningNote = "Dondurulup hızlı çözünen mikro yumurtada zar yapısı zedelenebilir."
        ),
        // At (4)
        CytoplasmOption(
            id = "cyto_horse_fresh",
            species = ClonedSpecies.HORSE,
            title = "Taze At Yumurtası",
            shortTrait = "Taze • Enükleasyon ✓",
            isEnucleated = true,
            qualityDelta = 5,
            mtDnaTrait = "At mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_horse_arabian",
            species = ClonedSpecies.HORSE,
            title = "Güçlü At Sitoplazması",
            shortTrait = "Aktivasyon Destekli ✓",
            isEnucleated = true,
            qualityDelta = 11,
            mtDnaTrait = "Seçkin at mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_horse_cool",
            species = ClonedSpecies.HORSE,
            title = "Soğutulmuş At Sitoplazması",
            shortTrait = "Korumalı • Düşük Hız",
            isEnucleated = true,
            qualityDelta = -8,
            mtDnaTrait = "Yavaşlamış at mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_horse_unenuc",
            species = ClonedSpecies.HORSE,
            title = "Çekirdekli At Yumurtası",
            shortTrait = "Çekirdek mevcut (doğal)",
            isEnucleated = false,
            qualityDelta = -100,
            mtDnaTrait = "Eski çekirdek içeride kaldı",
            isTrap = true,
            warningNote = "At yumurtasında enükleasyon atlanırsa çifte DNA nedeniyle bölünme durur."
        ),
        // Kurbağa (4)
        CytoplasmOption(
            id = "cyto_frog_fresh",
            species = ClonedSpecies.FROG,
            title = "Soğuk-Dengeli Kurbağa Yumurtası",
            shortTrait = "Suda Hassas • Enükleasyon ✓",
            isEnucleated = true,
            qualityDelta = 6,
            mtDnaTrait = "Kurbağa mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_frog_pure",
            species = ClonedSpecies.FROG,
            title = "Filtreli Xenopus Yumurtası",
            shortTrait = "Temiz Su • +10 Uyum",
            isEnucleated = true,
            qualityDelta = 10,
            mtDnaTrait = "Xenopus mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_frog_mineral",
            species = ClonedSpecies.FROG,
            title = "Mineral Dengeli Su Yumurtası",
            shortTrait = "pH 7.0 • Enükleasyon ✓",
            isEnucleated = true,
            qualityDelta = 9,
            mtDnaTrait = "Dengeli kurbağa mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_frog_warm",
            species = ClonedSpecies.FROG,
            title = "Sıcak Kurbağa Yumurtası",
            shortTrait = "28°C suda bekletilmiş",
            isEnucleated = true,
            qualityDelta = -26,
            mtDnaTrait = "Isıdan yıpranmış kurbağa mtDNA",
            isTrap = true,
            warningNote = "Kurbağa yumurtaları sıcağa çok hassastır; zar bozulması riski yüksektir."
        ),
        // Köpek (4)
        CytoplasmOption(
            id = "cyto_dog_fresh",
            species = ClonedSpecies.DOG,
            title = "Olgun Köpek Yumurtası",
            shortTrait = "Nadir • Enükleasyon ✓",
            isEnucleated = true,
            qualityDelta = 4,
            mtDnaTrait = "Köpek mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_dog_prime",
            species = ClonedSpecies.DOG,
            title = "Tam Zamanlı Köpek Yumurtası",
            shortTrait = "Metafaz II • +11 Uyum",
            isEnucleated = true,
            qualityDelta = 11,
            mtDnaTrait = "Seçkin köpek mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_dog_lab",
            species = ClonedSpecies.DOG,
            title = "Destekli Köpek Sitoplazması",
            shortTrait = "Oksijenli • Enükleasyon ✓",
            isEnucleated = true,
            qualityDelta = 8,
            mtDnaTrait = "Oksijenli köpek mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_dog_unripe",
            species = ClonedSpecies.DOG,
            title = "Erken Evre Köpek Yumurtası",
            shortTrait = "Olgunlaşmamış • Nadir",
            isEnucleated = true,
            qualityDelta = -24,
            mtDnaTrait = "Yetersiz olgunluk",
            isTrap = true,
            warningNote = "Köpeklerde yumurta olgunlaşması çok zor yakalanır; ham yumurta bölünmeyi başlatamaz."
        ),
        // Maymun (4)
        CytoplasmOption(
            id = "cyto_monkey_fresh",
            species = ClonedSpecies.MONKEY,
            title = "Destekli Maymun Yumurtası",
            shortTrait = "Epigenetik Destekli ✓",
            isEnucleated = true,
            qualityDelta = 12,
            mtDnaTrait = "Maymun mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_monkey_hdac",
            species = ClonedSpecies.MONKEY,
            title = "Enzim Takviyeli Makak Yumurtası",
            shortTrait = "Yeniden Programlama ✓",
            isEnucleated = true,
            qualityDelta = 14,
            mtDnaTrait = "Güçlü makak mtDNA (~%1)"
        ),
        CytoplasmOption(
            id = "cyto_monkey_plain",
            species = ClonedSpecies.MONKEY,
            title = "Desteksiz Maymun Yumurtası",
            shortTrait = "Standart • Enzimsiz",
            isEnucleated = true,
            qualityDelta = -10,
            mtDnaTrait = "Standart maymun mtDNA (~%1)",
            isTrap = true,
            warningNote = "Primat DNA’sı destekleyici enzim olmadan zor yeniden programlanır."
        ),
        CytoplasmOption(
            id = "cyto_monkey_unenuc",
            species = ClonedSpecies.MONKEY,
            title = "Çekirdekli Makak Yumurtası",
            shortTrait = "Çekirdek mevcut (doğal)",
            isEnucleated = false,
            qualityDelta = -100,
            mtDnaTrait = "Eski çekirdek içeride",
            isTrap = true,
            warningNote = "Enükleasyon yapılmadığında primat embriyosu ilk bölünmede durur."
        )
    )

    // 28 rich donor somatic/nucleus options across all 8 species + educational traps
    val donorCellPool: List<DonorCellOption> = listOf(
        // Koyun (4)
        DonorCellOption(
            id = "cell_sheep_white_g0",
            species = ClonedSpecies.SHEEP,
            title = "Beyaz Koyun Meme Hücresi",
            shortTrait = "2n • G0 ✓ • Dolly Tipi",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 12,
            lookTraitLabel = "Beyaz yüzlü koyun",
            coatColor = Color(0xFFF3F4F6),
            accentCoatColor = Color(0xFFD1D5DB)
        ),
        DonorCellOption(
            id = "cell_sheep_black_g0",
            species = ClonedSpecies.SHEEP,
            title = "Siyah Yüzlü Koyun Deri Hücresi",
            shortTrait = "2n • G0 ✓ • Sağlam",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 10,
            lookTraitLabel = "Siyah yüzlü koyun",
            coatColor = Color(0xFF374151),
            accentCoatColor = Color(0xFFE5E7EB)
        ),
        DonorCellOption(
            id = "cell_sheep_dividing",
            species = ClonedSpecies.SHEEP,
            title = "Aktif Bölünen Koyun Hücresi",
            shortTrait = "2n • G2/M (bölünen evre)",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = false,
            qualityDelta = -22,
            lookTraitLabel = "Koyun embriyosu",
            coatColor = Color(0xFFE5E7EB),
            accentCoatColor = Color(0xFFF59E0B),
            isTrap = true,
            warningNote = "Hücre G0 dinlenme evresinde olmadığı için DNA eşlemesi bozulabilir."
        ),
        DonorCellOption(
            id = "cell_sheep_gamete",
            species = ClonedSpecies.SHEEP,
            title = "Koyun Üreme Hücresi (n)",
            shortTrait = "n • Üreme hücresi",
            ploidyLabel = "n",
            isDiploid = false,
            isG0Synced = false,
            qualityDelta = -100,
            lookTraitLabel = "Eksik kromozom",
            coatColor = Color(0xFFEF4444),
            accentCoatColor = Color(0xFFFCA5A5),
            isTrap = true,
            warningNote = "Klonlamada tam (2n) vücut hücresi gerekir; n kromozomlu üreme hücresi yetersizdir!"
        ),
        // Sığır (4)
        DonorCellOption(
            id = "cell_cow_spotted",
            species = ClonedSpecies.COW,
            title = "Benekli İnek Deri Hücresi",
            shortTrait = "2n • G0 ✓",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 10,
            lookTraitLabel = "Siyah-beyaz benekli sığır",
            coatColor = Color(0xFFF9FAFB),
            accentCoatColor = Color(0xFF1F2937)
        ),
        DonorCellOption(
            id = "cell_cow_ear_g0",
            species = ClonedSpecies.COW,
            title = "Kahverengi İnek Kulak Hücresi",
            shortTrait = "2n • G0 ✓ • Dayanıklı",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 12,
            lookTraitLabel = "Kahverengi dağ sığırı",
            coatColor = Color(0xFF92400E),
            accentCoatColor = Color(0xFFFDE68A)
        ),
        DonorCellOption(
            id = "cell_cow_fibroblast",
            species = ClonedSpecies.COW,
            title = "Buzağı Bağ Dokusu Hücresi",
            shortTrait = "2n • G0 ✓ • Genç DNA",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 11,
            lookTraitLabel = "Açık krem buzağı",
            coatColor = Color(0xFFF3E8D2),
            accentCoatColor = Color(0xFF78350F)
        ),
        DonorCellOption(
            id = "cell_cow_gamete",
            species = ClonedSpecies.COW,
            title = "Sığır Üreme Hücresi (n)",
            shortTrait = "n • Üreme hücresi",
            ploidyLabel = "n",
            isDiploid = false,
            isG0Synced = false,
            qualityDelta = -100,
            lookTraitLabel = "Eksik kromozom",
            coatColor = Color(0xFFEF4444),
            accentCoatColor = Color(0xFFFCA5A5),
            isTrap = true,
            warningNote = "Klonlamada tam (2n) vücut hücresi şarttır; n kromozomlu üreme hücresi kullanılamaz!"
        ),
        // Kedi (4)
        DonorCellOption(
            id = "cell_cat_calico",
            species = ClonedSpecies.CAT,
            title = "Üç Renkli Kedi Hücresi",
            shortTrait = "2n • G0 ✓ • Kürk Sürprizi",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 8,
            lookTraitLabel = "Tekir / farklı benekli kedi",
            coatColor = Color(0xFFF59E0B),
            accentCoatColor = Color(0xFF78350F)
        ),
        DonorCellOption(
            id = "cell_cat_tabby_g0",
            species = ClonedSpecies.CAT,
            title = "Tekir Kedi Kulak Hücresi",
            shortTrait = "2n • G0 ✓ • Sağlam",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 11,
            lookTraitLabel = "Çizgili gri-kahve tekir kedi",
            coatColor = Color(0xFF9CA3AF),
            accentCoatColor = Color(0xFF374151)
        ),
        DonorCellOption(
            id = "cell_cat_black_g0",
            species = ClonedSpecies.CAT,
            title = "Siyah Kedi Deri Hücresi",
            shortTrait = "2n • G0 ✓ • Temiz",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 9,
            lookTraitLabel = "Parlak siyah kedi",
            coatColor = Color(0xFF1F2937),
            accentCoatColor = Color(0xFFFBBF24)
        ),
        DonorCellOption(
            id = "cell_cat_old",
            species = ClonedSpecies.CAT,
            title = "Kedi Bölünen Doku Hücresi",
            shortTrait = "2n • G2/M (bölünen evre)",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = false,
            qualityDelta = -22,
            lookTraitLabel = "Zayıf kedi embriyosu",
            coatColor = Color(0xFFD97706),
            accentCoatColor = Color(0xFFDC2626),
            isTrap = true,
            warningNote = "G0 senkronizasyonu olmayan yaşlı kedi hücresi DNA kopyalama hatası üretir."
        ),
        // Fare (3)
        DonorCellOption(
            id = "cell_mouse_albino",
            species = ClonedSpecies.MOUSE,
            title = "Albino Fare Kuyruk Hücresi",
            shortTrait = "2n • G0 ✓",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 8,
            lookTraitLabel = "Bembeyaz albino fare",
            coatColor = Color(0xFFFFFFFF),
            accentCoatColor = Color(0xFFFDA4AF)
        ),
        DonorCellOption(
            id = "cell_mouse_cumulus",
            species = ClonedSpecies.MOUSE,
            title = "Cumulina Tipi Küme Hücresi",
            shortTrait = "2n • G0 ✓ • Yüksek Uyum",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 12,
            lookTraitLabel = "Açık kahve laboratuvar faresi",
            coatColor = Color(0xFFD6B598),
            accentCoatColor = Color(0xFF78350F)
        ),
        DonorCellOption(
            id = "cell_mouse_gamete",
            species = ClonedSpecies.MOUSE,
            title = "Fare Üreme Hücresi (n)",
            shortTrait = "n • Üreme hücresi",
            ploidyLabel = "n",
            isDiploid = false,
            isG0Synced = false,
            qualityDelta = -100,
            lookTraitLabel = "Eksik kromozom",
            coatColor = Color(0xFFEF4444),
            accentCoatColor = Color(0xFFFCA5A5),
            isTrap = true,
            warningNote = "n kromozomlu üreme hücresi tek başına tam fare DNA planını sağlayamaz."
        ),
        // At (3)
        DonorCellOption(
            id = "cell_horse_chestnut",
            species = ClonedSpecies.HORSE,
            title = "Kestane At Deri Hücresi",
            shortTrait = "2n • G0 ✓",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 8,
            lookTraitLabel = "Kestane kahverengi at",
            coatColor = Color(0xFF92400E),
            accentCoatColor = Color(0xFF451A03)
        ),
        DonorCellOption(
            id = "cell_horse_white",
            species = ClonedSpecies.HORSE,
            title = "Kır At Bağ Dokusu Hücresi",
            shortTrait = "2n • G0 ✓ • Sağlam",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 11,
            lookTraitLabel = "Beyaz-gümüş kır at",
            coatColor = Color(0xFFE5E7EB),
            accentCoatColor = Color(0xFF6B7280)
        ),
        DonorCellOption(
            id = "cell_horse_stressed",
            species = ClonedSpecies.HORSE,
            title = "At Bölünen Hücresi (G2)",
            shortTrait = "2n • G2 evresi",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = false,
            qualityDelta = -20,
            lookTraitLabel = "Kestane at embriyosu",
            coatColor = Color(0xFF78350F),
            accentCoatColor = Color(0xFFEF4444),
            isTrap = true,
            warningNote = "At klonlamasında hücrenin G0 evresinde olmaması düşük riskini artırır."
        ),
        // Kurbağa (4)
        DonorCellOption(
            id = "cell_frog_tadpole",
            species = ClonedSpecies.FROG,
            title = "Kurbağa İribaş Hücresi",
            shortTrait = "2n • G0 ✓ • Daha Uyumlu",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 10,
            lookTraitLabel = "Zeytin yeşili su kurbağası",
            coatColor = Color(0xFF22C55E),
            accentCoatColor = Color(0xFF14532D)
        ),
        DonorCellOption(
            id = "cell_frog_intestine",
            species = ClonedSpecies.FROG,
            title = "İribaş Bağırsak Hücresi",
            shortTrait = "2n • Gurdon Tipi ✓",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 12,
            lookTraitLabel = "Parlak yeşil Xenopus kurbağası",
            coatColor = Color(0xFF4ADE80),
            accentCoatColor = Color(0xFF166534)
        ),
        DonorCellOption(
            id = "cell_frog_adult",
            species = ClonedSpecies.FROG,
            title = "Yetişkin Kurbağa Deri Hücresi",
            shortTrait = "2n • Yetişkin farklılaşmış",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = false,
            qualityDelta = -18,
            lookTraitLabel = "Benekli yeşil kurbağa",
            coatColor = Color(0xFF15803D),
            accentCoatColor = Color(0xFF84CC16),
            isTrap = true,
            warningNote = "Yetişkin kurbağa hücresinin çekirdeğini başa döndürmek iribaşa göre çok daha zordur."
        ),
        DonorCellOption(
            id = "cell_frog_gamete",
            species = ClonedSpecies.FROG,
            title = "Kurbağa Üreme Hücresi (n)",
            shortTrait = "n • Üreme hücresi",
            ploidyLabel = "n",
            isDiploid = false,
            isG0Synced = false,
            qualityDelta = -100,
            lookTraitLabel = "Eksik kromozom",
            coatColor = Color(0xFFEF4444),
            accentCoatColor = Color(0xFFFCA5A5),
            isTrap = true,
            warningNote = "Kurbağa klonlamasında da tam 2n vücut hücresi çekirdeği gerekir!"
        ),
        // Köpek (3)
        DonorCellOption(
            id = "cell_dog_afghan",
            species = ClonedSpecies.DOG,
            title = "Uzun Tüylü Köpek Hücresi",
            shortTrait = "2n • G0 ✓ • Nadir",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 8,
            lookTraitLabel = "Altın-kahve uzun tüylü köpek",
            coatColor = Color(0xFFD97706),
            accentCoatColor = Color(0xFF451A03)
        ),
        DonorCellOption(
            id = "cell_dog_golden",
            species = ClonedSpecies.DOG,
            title = "Altın Tüylü Köpek Kulak Hücresi",
            shortTrait = "2n • G0 ✓ • Güçlü",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 11,
            lookTraitLabel = "Sarı-altın köpek",
            coatColor = Color(0xFFFBBF24),
            accentCoatColor = Color(0xFF92400E)
        ),
        DonorCellOption(
            id = "cell_dog_dividing",
            species = ClonedSpecies.DOG,
            title = "Bölünen Köpek Hücresi",
            shortTrait = "2n • G2/M (bölünen evre)",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = false,
            qualityDelta = -18,
            lookTraitLabel = "Zorlu köpek embriyosu",
            coatColor = Color(0xFFB45309),
            accentCoatColor = Color(0xFFEF4444),
            isTrap = true,
            warningNote = "Köpek klonlaması zaten çok zordur; G0 dışı hücre başarı şansını kritik seviyeye düşürür."
        ),
        // Maymun (3)
        DonorCellOption(
            id = "cell_monkey_fetal",
            species = ClonedSpecies.MONKEY,
            title = "Makak Bağ Dokusu Hücresi",
            shortTrait = "2n • G0 ✓ • Hassas",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 10,
            lookTraitLabel = "Kahverengi makak maymunu",
            coatColor = Color(0xFF78350F),
            accentCoatColor = Color(0xFFFDE68A)
        ),
        DonorCellOption(
            id = "cell_monkey_young",
            species = ClonedSpecies.MONKEY,
            title = "Genç Makak Fibroblastı",
            shortTrait = "2n • G0 ✓ • En Yüksek Uyum",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = true,
            qualityDelta = 13,
            lookTraitLabel = "Açık kahve genç makak",
            coatColor = Color(0xFFA16207),
            accentCoatColor = Color(0xFFFEF3C7)
        ),
        DonorCellOption(
            id = "cell_monkey_adult_trap",
            species = ClonedSpecies.MONKEY,
            title = "Yetişkin Maymun Hücresi",
            shortTrait = "2n • Yetişkin doku",
            ploidyLabel = "2n",
            isDiploid = true,
            isG0Synced = false,
            qualityDelta = -22,
            lookTraitLabel = "Makak embriyosu",
            coatColor = Color(0xFF451A03),
            accentCoatColor = Color(0xFFEF4444),
            isTrap = true,
            warningNote = "Yetişkin primat çekirdeği epigenetik direnç yüzünden genç fibroblast kadar iyi yeniden programlanmaz."
        )
    )

    const val LOOKALIKE_BONUS_XP = 30

    fun pickNextRandomSpecies(
        exclude: ClonedSpecies,
        random: kotlin.random.Random = kotlin.random.Random.Default
    ): ClonedSpecies {
        val candidates = ClonedSpecies.entries.filter { it != exclude }
        return if (candidates.isEmpty()) exclude else candidates.random(random)
    }

    fun lookalikeFeedbackFor(guess: LookalikeGuess, donorCell: DonorCellOption?): String = when (guess) {
        LookalikeGuess.DONOR_OWNER ->
            "Tebrikler, doğru cevap (+$LOOKALIKE_BONUS_XP XP)! Klon yavru, çekirdek DNA’sını (%99) veren vücut hücresi sahibine (${donorCell?.lookTraitLabel ?: "DNA vericisi"}) benzer."
        LookalikeGuess.CYTOPLASM_OWNER ->
            "Tam değil: Sitoplazma yalnızca ~%1 mitokondriyal DNA verir. Klon, yumurta vericisine değil vücut hücresi (DNA) sahibine benzer."
        LookalikeGuess.SURROGATE_MOTHER ->
            "Yaygın yanılgı: Taşıyıcı anne yavruya %0 DNA aktarır; yalnızca gebeliği taşır. Doğru cevap A şıkkıdır."
        LookalikeGuess.RANDOM_LOOK ->
            "Yanlış: Klon yavrunun görünüşü rastgele değildir; %99 oranında çekirdek DNA’sını veren canlıya benzer."
    }

    fun buildFailureQuizOptions(
        actualReason: CloneFailureReason,
        seed: Int = actualReason.id.hashCode()
    ): List<CloneFailureReason> {
        val rng = kotlin.random.Random(seed)
        val distractors = CloneFailureReason.entries
            .filter { it != actualReason }
            .shuffled(rng)
            .take(3)
        return (distractors + actualReason).shuffled(rng)
    }

    fun evaluateClone(
        selectedSpecies: ClonedSpecies,
        cytoplasm: CytoplasmOption,
        donorCell: DonorCellOption
    ): CloneWorkshopResult {
        val warnings = mutableListOf<String>()
        var fatalReason: String? = null
        var primaryFailure: CloneFailureReason? = null

        if (!cytoplasm.isEnucleated) {
            fatalReason = "Yumurtanın eski çekirdeği çıkarılmadığı için 3n kromozom oluştu ve hücre bölünemedi."
            primaryFailure = CloneFailureReason.UNENUCLEATED_EGG
            warnings += cytoplasm.warningNote ?: "Enükleasyon eksik."
        }
        if (!donorCell.isDiploid) {
            fatalReason = "Vücut hücresi yerine n kromozomlu üreme hücresi seçildiği için tam DNA planı oluşamadı."
            if (primaryFailure == null) primaryFailure = CloneFailureReason.HAPLOID_GAMETE
            warnings += donorCell.warningNote ?: "Tam 2n vücut hücresi gerekli."
        }
        if (cytoplasm.species != donorCell.species) {
            fatalReason = "${cytoplasm.species.displayName} sitoplazması ile ${donorCell.species.displayName} çekirdeği birbiriyle uyumsuz!"
            if (primaryFailure == null) primaryFailure = CloneFailureReason.SPECIES_MISMATCH
            warnings += "Farklı türlerin sitoplazma sinyalleri ve mitokondrileri uyuşmadığı için embriyo durur."
        }
        if (cytoplasm.species != selectedSpecies || donorCell.species != selectedSpecies) {
            warnings += "Seçtiğin hedef tür (${selectedSpecies.displayName}) ile hücrelerin türü uyuşmuyor."
        }
        if (cytoplasm.isTrap && cytoplasm.isEnucleated && cytoplasm.warningNote != null) {
            warnings += cytoplasm.warningNote
        }
        if (donorCell.isTrap && donorCell.isDiploid && donorCell.warningNote != null) {
            warnings += donorCell.warningNote
        }

        val speciesBase = donorCell.species.baseSuccessPercent
        val chance = if (fatalReason != null) {
            0
        } else {
            (speciesBase + cytoplasm.qualityDelta + donorCell.qualityDelta).coerceIn(5, 96)
        }

        val succeeded = fatalReason == null && chance >= 30
        if (!succeeded && primaryFailure == null) {
            primaryFailure = if (!donorCell.isG0Synced) {
                CloneFailureReason.CELL_NOT_G0
            } else {
                CloneFailureReason.LOW_QUALITY_CELL
            }
        }

        val phenotypeNote = when {
            donorCell.species == ClonedSpecies.CAT && fatalReason == null ->
                "Özel Not (CC Kedisi): Kürk rengi genleri aynı olsa da X-inaktivasyonu yüzünden benek düzeni farklı çıkabilir!"
            donorCell.species == ClonedSpecies.FROG && fatalReason == null ->
                "Kurbağa Notu: Su ve sıcaklık hassasiyeti nedeniyle kurbağa klonlamak koyuna göre daha zordur."
            cytoplasm.species == donorCell.species && succeeded ->
                "Görünüm: ${donorCell.lookTraitLabel} (~%99 DNA) • ${cytoplasm.mtDnaTrait}."
            else ->
                "Gelişim engellendi — uyumlu ve sağlam hücrelerle yeniden dene!"
        }

        val xpEarned = if (succeeded) 25 else 8

        return CloneWorkshopResult(
            species = donorCell.species,
            cytoplasm = cytoplasm,
            donorCell = donorCell,
            succeeded = succeeded,
            successChancePercent = chance,
            nuclearDnaPercent = if (fatalReason == null) 99 else 0,
            mtDnaPercent = if (fatalReason == null) 1 else 0,
            surrogateDnaPercent = 0,
            title = when {
                fatalReason != null -> "Birleştirme Başarısız!"
                succeeded -> "${donorCell.species.displayName} Klonu Oluştu!"
                else -> "Embriyo Gelişimi Çok Zayıf"
            },
            verdictSummary = fatalReason
                ?: if (succeeded) {
                    "Tahmini başarı şansı %$chance (${donorCell.species.difficultyLabel} zorluk). Sağlıklı blastosist aşamasına geçildi!"
                } else {
                    "Tahmini başarı şansı yalnızca %$chance kaldı. Daha sağlıklı ve G0 senkron hücreler seçerek oranı artırabilirsin."
                },
            phenotypeNote = phenotypeNote,
            warnings = warnings.distinct(),
            xpEarned = xpEarned,
            primaryFailureReason = primaryFailure
        )
    }
}
