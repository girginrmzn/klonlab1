package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.types.VideoLesson
import com.example.types.VideoScene

data class PocketReelSpec(
    val id: String,
    val lessonId: String,
    val sceneIndex: Int,
    val tag: String,
    val hookTitle: String,
    val takeawayChip: String,
    val accentColor: Color
)

data class ResolvedPocketReel(
    val spec: PocketReelSpec,
    val lesson: VideoLesson,
    val scene: VideoScene,
    val startMs: Int,
    val endMs: Int
) {
    val durationSec: Int
        get() = ((endMs - startMs).coerceAtLeast(1000) / 1000f).toInt().coerceAtLeast(1)

    val durationLabel: String
        get() = "$durationSec sn"
}

object PocketReelsData {
    private val accentCycle = listOf(
        Color(0xFF38BDF8), // Sky
        Color(0xFFF59E0B), // Amber
        Color(0xFFFB7185), // Coral Rose
        Color(0xFF2DD4BF), // Teal
        Color(0xFFA78BFA), // Lavender
        Color(0xFF4ADE80), // Mint
        Color(0xFF60A5FA), // Blue
        Color(0xFFFBBF24)  // Gold
    )

    private fun reel(
        index: Int,
        id: String,
        lessonId: String,
        sceneIndex: Int,
        tag: String,
        hookTitle: String,
        takeawayChip: String
    ) = PocketReelSpec(
        id = id,
        lessonId = lessonId,
        sceneIndex = sceneIndex,
        tag = tag,
        hookTitle = hookTitle,
        takeawayChip = takeawayChip,
        accentColor = accentCycle[index % accentCycle.size]
    )

    // 50 unique, high-yield Cep Bilgi reels mapped 1:1 to all 50 studio-narrated scenes
    private val specs: List<PocketReelSpec> = listOf(
        // --- Opening Hook Highlights (1..12) ---
        reel(0, "reel_dolly_1996", CloningVideoLibrary.VIDEO_ID_DOLLY, 0, "DOLLY SIRRI", "1996: İmkânsız Denilen Doğum", "Yetişkin hücreden ilk memeli"),
        reel(1, "reel_three_sheep", CloningVideoLibrary.VIDEO_ID_DOLLY, 1, "3 KOYUN MODELİ", "Mutfak + Tarif + Fırın", "A yumurta • B DNA • C taşıyıcı"),
        reel(2, "reel_277_to_1", CloningVideoLibrary.VIDEO_ID_DOLLY, 5, "ŞAŞIRTICI GERÇEK", "277 Denemeden Tek 1 Kuzu!", "Klonlama verimi çok düşüktür"),
        reel(3, "reel_enucleation", CloningVideoLibrary.VIDEO_ID_SHEEP_A, 1, "A KOYUNU", "Eski Tarifi Çıkar: Enükleasyon", "Yumurtanın eski çekirdeği alınır"),
        reel(4, "reel_g0_pause", CloningVideoLibrary.VIDEO_ID_SHEEP_B, 2, "B KOYUNU", "G0 Uykusu: Duraklat Tuşu", "Besin azalır, hücre sıfırlanır"),
        reel(5, "reel_electric_spark", CloningVideoLibrary.VIDEO_ID_LAB, 1, "LABORATUVAR", "Elektrik Kıvılcımı Ne Yapar?", "Hem kaynaştırır hem başlatır"),
        reel(6, "reel_surrogate_dna", CloningVideoLibrary.VIDEO_ID_SHEEP_C, 1, "SINAV TUZAĞI", "Taşıyıcı Anne DNA Verir mi?", "C koyunu: %0 DNA katkısı"),
        reel(7, "reel_mtdna", CloningVideoLibrary.VIDEO_ID_MTDNA, 0, "%1 GİZLİ DETAY", "Hücrenin Enerji Pili: mtDNA", "Mitokondriler A koyunundan kalır"),
        reel(8, "reel_identical_twins", CloningVideoLibrary.VIDEO_ID_TWINS, 0, "DOĞA ÖRNEĞİ", "Doğal Klon: Tek Yumurta İkizi", "Tek embriyo ikiye bölünür"),
        reel(9, "reel_therapeutic", CloningVideoLibrary.VIDEO_ID_THERAPEUTIC, 0, "KARŞILAŞTIRMA", "Yeni Araba mı, Yedek Parça mı?", "Üreme vs Tedavi amaçlı klonlama"),
        reel(10, "reel_copy_vs_edit", CloningVideoLibrary.VIDEO_ID_ENGINEERING, 0, "SINAV TUZAĞI", "Kopyala vs Düzenle!", "Klonlama ≠ Genetik mühendisliği"),
        reel(11, "reel_environment", CloningVideoLibrary.VIDEO_ID_ENVIRONMENT, 0, "ÇEVRE & ETİK", "İki Tohum, İki Farklı Bahçe", "Aynı DNA ≠ aynı davranış"),

        // --- Dolly Full Story Remaining Scenes (13..17) ---
        reel(12, "reel_dolly_g0", CloningVideoLibrary.VIDEO_ID_DOLLY, 2, "DOLLY • ADIM 1", "Meme Hücresi & G0 Uykusu", "Bölünme durdurulup sıfırlanır"),
        reel(13, "reel_dolly_enuc", CloningVideoLibrary.VIDEO_ID_DOLLY, 3, "DOLLY • ADIM 2", "Mikropipetle Çekirdek Çıkarma", "Sitoplazma & mitokondri korunur"),
        reel(14, "reel_dolly_fusion", CloningVideoLibrary.VIDEO_ID_DOLLY, 4, "DOLLY • ADIM 3", "Birleştirme ve Kıvılcım", "SCNT ile bölünme başlar"),
        reel(15, "reel_dolly_identity", CloningVideoLibrary.VIDEO_ID_DOLLY, 6, "DOLLY • KİMLİK", "Dolly Kime Benzedi?", "Ana şifre B’den, mtDNA A’dan"),
        reel(16, "reel_dolly_telomere", CloningVideoLibrary.VIDEO_ID_DOLLY, 7, "DOLLY • ETİK", "Telomerler, Yaş ve Tartışmalar", "Aşınmış bağcık ucu benzetmesi"),

        // --- Sheep A Remaining Scenes (18..20) ---
        reel(17, "reel_a_why_egg", CloningVideoLibrary.VIDEO_ID_SHEEP_A, 0, "A KOYUNU", "Neden Yumurta Hücresi Gerekir?", "Donanımlı boş mutfak ortamı"),
        reel(18, "reel_a_battery", CloningVideoLibrary.VIDEO_ID_SHEEP_A, 2, "A KOYUNU • mtDNA", "Sitoplazmadaki Gizli Pil", "Enerji üreten mitokondriler"),
        reel(19, "reel_a_summary", CloningVideoLibrary.VIDEO_ID_SHEEP_A, 3, "HIZLI ÖZET", "A Koyunu Tam Olarak Ne Verir?", "Çekirdeksiz yumurta + mtDNA"),

        // --- Sheep B Remaining Scenes (21..23) ---
        reel(20, "reel_b_source", CloningVideoLibrary.VIDEO_ID_SHEEP_B, 0, "B KOYUNU", "Kopyalanan Bilgi Nereden Gelir?", "Ana yemek tarifi kitabı (DNA)"),
        reel(21, "reel_b_mammary", CloningVideoLibrary.VIDEO_ID_SHEEP_B, 1, "B KOYUNU", "Neden Deri veya Meme Hücresi?", "Tüm DNA tek vücut hücresinde"),
        reel(22, "reel_b_summary", CloningVideoLibrary.VIDEO_ID_SHEEP_B, 3, "HIZLI ÖZET", "Klon Kime Benzer?", "Genetik kopya = B koyunu"),

        // --- Lab Process Remaining Scenes (24..26) ---
        reel(23, "reel_lab_swap", CloningVideoLibrary.VIDEO_ID_LAB, 0, "LABORATUVAR", "Çipi Değiştir: Çekirdek Transferi", "B çekirdeği boş yumurtaya"),
        reel(24, "reel_lab_blastocyst", CloningVideoLibrary.VIDEO_ID_LAB, 2, "EMBRİYO", "1 → 2 → 4 → Blastosist", "Kartopu gibi hücre bölünmesi"),
        reel(25, "reel_lab_transfer", CloningVideoLibrary.VIDEO_ID_LAB, 3, "NAKİL", "Taşıyıcı Anneye Nakil Zamanı", "Blastosist rahme yerleştirilir"),

        // --- Sheep C Remaining Scenes (27..28) ---
        reel(26, "reel_c_greenhouse", CloningVideoLibrary.VIDEO_ID_SHEEP_C, 0, "C KOYUNU", "Sıcak Sera: Embriyoyu Büyütmek", "Güvenli gelişim ortamı sağlar"),
        reel(27, "reel_c_148_days", CloningVideoLibrary.VIDEO_ID_SHEEP_C, 2, "DOĞUM", "148 Gün Sonra Doğum!", "Gebelik tamamlanır, kuzu doğar"),

        // --- Cloning Basics (29..31) ---
        reel(28, "reel_basics_copy", CloningVideoLibrary.VIDEO_ID_CLONING_BASICS, 0, "TEMEL KAVRAM", "Fotokopi Benzetmesi: Klonlama", "Aynı planın kopyasını üretmek"),
        reel(29, "reel_basics_clone", CloningVideoLibrary.VIDEO_ID_CLONING_BASICS, 1, "TEMEL KAVRAM", "Elde Edilen Canlıya Klon Denir", "Aynı kalıptan çıkan ikiz gibi"),
        reel(30, "reel_basics_summary", CloningVideoLibrary.VIDEO_ID_CLONING_BASICS, 2, "HIZLI ÖZET", "Klonlamada Sperm Gerekir mi?", "Hayır, döllenme olmadan üretilir"),

        // --- DNA & Nucleus (32..34) ---
        reel(31, "reel_dna_library", CloningVideoLibrary.VIDEO_ID_DNA, 0, "HÜCRE • DNA", "Hücrenin Kütüphanesi: Çekirdek", "Şehrin yönetim binası gibidir"),
        reel(32, "reel_dna_manual", CloningVideoLibrary.VIDEO_ID_DNA, 1, "HÜCRE • DNA", "Kitapların İçindeki Yazı: DNA", "Canlının kullanım kılavuzu"),
        reel(33, "reel_dna_2n_vs_n", CloningVideoLibrary.VIDEO_ID_DNA, 2, "SINAV TUZAĞI", "Vücut (2n) vs Üreme (n) Hücresi", "Tam kitap vs yarım kitap"),

        // --- Enucleation (35..37) ---
        reel(34, "reel_enuc_space", CloningVideoLibrary.VIDEO_ID_ENUCLEATION, 0, "ENÜKLEASYON", "Yeni Dosya Önce Yer Açar", "Eski çekirdek tamamen sökülür"),
        reel(35, "reel_enuc_safe", CloningVideoLibrary.VIDEO_ID_ENUCLEATION, 1, "ENÜKLEASYON", "Sitoplazma Zarar Görmez", "Dikkatli mikropipet tekniği"),
        reel(36, "reel_enuc_risk", CloningVideoLibrary.VIDEO_ID_ENUCLEATION, 2, "KRİTİK RİSK", "Çıkarılmazsa Ne Olur?", "İki şoförlü araba: DNA fazlası!"),

        // --- G0 Phase (38..40) ---
        reel(37, "reel_g0_athlete", CloningVideoLibrary.VIDEO_ID_G0, 0, "G0 EVRESİ", "Koşan Atleti Durdurmak", "Hücre bekleme/pause moduna alınır"),
        reel(38, "reel_g0_starve", CloningVideoLibrary.VIDEO_ID_G0, 1, "G0 EVRESİ", "Az Besin → Uyku Modu", "Ekranı kilitlemek gibi duraklar"),
        reel(39, "reel_g0_reset", CloningVideoLibrary.VIDEO_ID_G0, 2, "G0 EVRESİ", "Sıfırdan Başlangıç: Fabrika Ayarı", "Hücre yeniden programlanmaya hazır"),

        // --- mtDNA Remaining (41..42) ---
        reel(40, "reel_mtdna_origin", CloningVideoLibrary.VIDEO_ID_MTDNA, 1, "mtDNA", "Mitokondri Nereden Gelir?", "Yumurtayı veren A koyunundan"),
        reel(41, "reel_mtdna_99", CloningVideoLibrary.VIDEO_ID_MTDNA, 2, "YÜZDE 99!", "Klon Neden %100 Değil ~%99?", "mtDNA küçük ama gerçek bir fark"),

        // --- Identical Twins Remaining (43..44) ---
        reel(42, "reel_twins_why", CloningVideoLibrary.VIDEO_ID_TWINS, 1, "İKİZLER", "Neden Doğal Klon Sayılırlar?", "Aynı döllenmiş yumurtadan iki eşit kitap"),
        reel(43, "reel_twins_life", CloningVideoLibrary.VIDEO_ID_TWINS, 2, "İKİZLER", "Aynı Gen, Farklı Deneyim", "Yaşam deneyimleri kişiliği ayırır"),

        // --- Therapeutic vs Reproductive Remaining (45..46) ---
        reel(44, "reel_therap_repro", CloningVideoLibrary.VIDEO_ID_THERAPEUTIC, 1, "ÜREME AMAÇLI", "Üreme Amaçlı Klonlama Nedir?", "Tam bir canlı üretmek (Dolly)"),
        reel(45, "reel_therap_cells", CloningVideoLibrary.VIDEO_ID_THERAPEUTIC, 2, "TEDAVİ AMAÇLI", "Terapötik Klonlama Nedir?", "Hasarlı doku için hücre tamiri"),

        // --- Genetic Engineering Remaining (47..48) ---
        reel(46, "reel_eng_combo", CloningVideoLibrary.VIDEO_ID_ENGINEERING, 1, "BİYOTEKNOLOJİ", "İkisi Birlikte Kullanılabilir mi?", "Önce geni düzenle, sonra çoğalt"),
        reel(47, "reel_eng_diversity", CloningVideoLibrary.VIDEO_ID_ENGINEERING, 2, "RİSK UYARISI", "Genetik Çeşitlilik Neden Önemli?", "Tek tip canlı salgına açıktır"),

        // --- Environment & Ethics Remaining (49..50) ---
        reel(48, "reel_env_behavior", CloningVideoLibrary.VIDEO_ID_ENVIRONMENT, 1, "ÇEVRE ETKİSİ", "Davranışlar Kopyalanabilir mi?", "Hayır, kişilik çevreyle şekillenir"),
        reel(49, "reel_env_ethics", CloningVideoLibrary.VIDEO_ID_ENVIRONMENT, 2, "ETİK KURALLAR", "Neden Etik Kurallar Gerekir?", "Bilim insanları güvenlik sınırı çizer")
    )

    val allReels: List<ResolvedPocketReel> by lazy {
        specs.mapNotNull { spec ->
            val lesson = CloningVideoLibrary.findLessonById(spec.lessonId) ?: return@mapNotNull null
            val scene = lesson.scenes.getOrNull(spec.sceneIndex) ?: return@mapNotNull null
            val startMs = scene.startMs
            val nextStart = lesson.scenes.getOrNull(spec.sceneIndex + 1)?.startMs ?: lesson.totalDurationMs
            val endMs = nextStart.coerceAtLeast(startMs + 4000).coerceAtMost(lesson.totalDurationMs)
            ResolvedPocketReel(
                spec = spec,
                lesson = lesson,
                scene = scene,
                startMs = startMs,
                endMs = endMs
            )
        }
    }

    val totalCount: Int
        get() = allReels.size

    /**
     * Akıllı reels sıralama algoritması:
     * - Daha önce bu oturumda görülmemiş videolara öncelik verir.
     * - Henüz tam videosu izlenmemiş konulara küçük keşif bonusu ekler.
     * - Beğenilen veya kaydedilen konulara hafif ilgi puanı verir.
     * - Aynı konudan iki videonun art arda gelmesini engellemeye çalışır.
     * - Her açılışta veya karıştırmada farklı seed kullanarak hep aynı sırayı bozar.
     */
    fun buildRankedFeed(
        seed: Long,
        likedReelIds: Set<String> = emptySet(),
        savedReelIds: Set<String> = emptySet(),
        watchedVideoIds: Set<String> = emptySet(),
        recentSeenReelIds: Set<String> = emptySet()
    ): List<ResolvedPocketReel> {
        val rng = kotlin.random.Random(seed)
        val likedLessons = allReels
            .asSequence()
            .filter { it.spec.id in likedReelIds || it.spec.id in savedReelIds }
            .map { it.lesson.id }
            .toSet()

        val scored = allReels.map { reel ->
            var score = rng.nextDouble(0.0, 4.5)
            // Keşif bonusu: Henüz bu oturumda görülmeyenler öne çıkar
            if (reel.spec.id !in recentSeenReelIds) score += 2.2
            // Tam videosu izlenmemiş konular öne çıkar
            if (reel.lesson.id !in watchedVideoIds) score += 1.4
            // Beğenilen / kaydedilen konulara hafif ilgi puanı
            if (reel.lesson.id in likedLessons) score += 0.9
            // İlk açılışta kısa ve vurucu videoların dengeli karışması için küçük rastgele sapma
            if (reel.durationSec <= 15) score += 0.35
            reel to score
        }.sortedByDescending { it.second }.map { it.first }.toMutableList()

        // Çeşitlilik geçişi: aynı dersten iki video art arda gelmesin
        val arranged = mutableListOf<ResolvedPocketReel>()
        while (scored.isNotEmpty()) {
            val lastLessonId = arranged.lastOrNull()?.lesson?.id
            val nextIdx = if (lastLessonId == null) {
                0
            } else {
                val differentIdx = scored.indexOfFirst { it.lesson.id != lastLessonId }
                if (differentIdx >= 0) differentIdx else 0
            }
            arranged += scored.removeAt(nextIdx)
        }
        return arranged
    }
}
