package com.example.data

import com.example.R
import com.example.types.SimpleRemediationGuide
import com.example.types.VideoCategory
import com.example.types.VideoLesson
import com.example.types.VideoScene
import com.example.types.VideoVisualSceneType
import com.example.types.VisualDiagramType

object CloningVideoLibrary {

    const val VIDEO_ID_DOLLY = "video_dolly_full"
    const val VIDEO_ID_SHEEP_A = "video_sheep_a"
    const val VIDEO_ID_SHEEP_B = "video_sheep_b"
    const val VIDEO_ID_LAB = "video_lab_fusion"
    const val VIDEO_ID_SHEEP_C = "video_sheep_c"
    const val VIDEO_ID_CLONING_BASICS = "video_cloning_basics"
    const val VIDEO_ID_DNA = "video_dna_nucleus"
    const val VIDEO_ID_ENUCLEATION = "video_enucleation"
    const val VIDEO_ID_G0 = "video_g0_pause"
    const val VIDEO_ID_MTDNA = "video_mtdna"
    const val VIDEO_ID_TWINS = "video_twins"
    const val VIDEO_ID_THERAPEUTIC = "video_therapeutic_vs_repro"
    const val VIDEO_ID_ENGINEERING = "video_cloning_vs_eng"
    const val VIDEO_ID_ENVIRONMENT = "video_environment_ethics"

    val dollyFeatureLesson: VideoLesson = VideoLesson(
        id = VIDEO_ID_DOLLY,
        audioRes = R.raw.audio_01_dolly,
        totalDurationMs = 144528,
        title = "Koyun Dolly: Baştan Sona Klonlama",
        shortTitle = "Koyun Dolly Süreci",
        durationLabel = "2 dk 25 sn",
        category = VideoCategory.FEATURE_DOLLY,
        levelLabel = "Türkçe Sesli • Benzetmeli Anlatım",
        summary = "1996'da dünyayı şaşırtan Dolly'nin üç koyunla nasıl üretildiğini benzetmelerle adım adım izle.",
        keyTakeaway = "Dolly, yetişkin bir vücut hücresinden klonlanan ilk memelidir; çekirdek DNA'sı B koyunundan gelir.",
        relatedDiagrams = setOf(
            VisualDiagramType.DOLLY_MAMMARY,
            VisualDiagramType.NUCLEAR_TRANSFER,
            VisualDiagramType.GENETIC_INHERITANCE
        ),
        thumbnailRes = R.drawable.img_clone_lamb_victory_1797085290841,
        scenes = listOf(
            VideoScene(
                id = "dolly_1",
                    startMs = 0,
                title = "1996: Bilim Tarihinde Dönüm Noktası",
                visualBadge = "ROSLİN • 1996",
                analogyTag = "Kilitli kitabı yeniden açmak",
                narrationText = "Bin dokuz yüz doksan altıda İskoçya'daki Roslin Enstitüsü'nde bilim insanları imkânsız sanılanı başardı. Yetişkin bir koyunun meme bezi hücresinden, yani sıradan bir vücut hücresinden, Dolly adlı kuzu doğdu. O güne kadar yalnızca embriyo hücrelerinin yeni bir canlı oluşturabileceği düşünülüyordu.",
                subtitleText = "1996'da Roslin Enstitüsü'nde yetişkin bir vücut hücresinden ilk memeli klonlandı: Dolly.",
                durationSeconds = 20,
                sceneType = VideoVisualSceneType.DOLLY_INTRO_1996,
                photoRes = R.drawable.img_clone_lamb_victory_1797085290841
            ),
            VideoScene(
                id = "dolly_2",
                    startMs = 18420,
                title = "Sahnede Üç Farklı Koyun Var",
                visualBadge = "3 KOYUN MODELİ",
                analogyTag = "Mutfak + Tarif + Fırın",
                narrationText = "Dolly'nin doğması için üç farklı koyun görev yaptı. A koyunu, yani siyah yüzlü koyun, yumurtayı verdi: buna boş mutfak diyelim. B koyunu, beyaz yüzlü Finn Dorset koyunu, çekirdek DNA'sını verdi: bu yemek tarifi kitabıdır. C koyunu ise taşıyıcı anne olarak embriyoyu rahminde büyüttü: yani sıcak fırın!",
                subtitleText = "A: Boş mutfak (yumurta) • B: Tarif kitabı (DNA) • C: Sıcak fırın (taşıyıcı anne).",
                durationSeconds = 15,
                sceneType = VideoVisualSceneType.DOLLY_THREE_SHEEP,
                photoRes = R.drawable.img_sheep_a_oocyte_1797085291545
            ),
            VideoScene(
                id = "dolly_3",
                    startMs = 38520,
                title = "B Koyunu: Meme Hücresi ve G0 Uykusu",
                visualBadge = "G0 DİNLENME EVRESİ",
                analogyTag = "Oyunu duraklatıp sıfırlamak",
                narrationText = "Bilim insanları altı yaşındaki beyaz yüzlü koyunun meme bezinden iki n kromozomlu vücut hücresi aldı. Bu hücre bölünmeye devam ettiği için besini azaltılarak G0 adı verilen dinlenme evresine alındı. Bunu, yeni görev vermeden önce bilgisayarı yeniden başlatma konumuna getirmek gibi düşünebilirsin.",
                subtitleText = "Meme bezi hücresinin besini azaltıldı ve hücre bölünmeyi durdurarak G0 evresine geçti.",
                durationSeconds = 14,
                sceneType = VideoVisualSceneType.DOLLY_MAMMARY_G0,
                photoRes = R.drawable.img_sheep_b_somatic_1797085292161
            ),
            VideoScene(
                id = "dolly_4",
                    startMs = 57780,
                title = "A Koyunu: Enükleasyon (Çekirdek Çıkarma)",
                visualBadge = "ENÜKLEASYON",
                analogyTag = "İçindeki eski çipi çıkarmak",
                narrationText = "Sıra yumurta hücresine geldi. Siyah yüzlü koyundan alınan olgun yumurtanın kendi çekirdeği, çok ince bir cam mikropipetle çıkarıldı. Bu işleme enükleasyon denir. Böylece yumurtanın kendi DNA'sı devre dışı kaldı; ama sitoplazması ve enerji üreten mitokondrileri canlı kaldı.",
                subtitleText = "Mikropipetle yumurtanın kendi çekirdeği çıkarıldı; besleyici sitoplazma ve mitokondri kaldı.",
                durationSeconds = 13,
                sceneType = VideoVisualSceneType.DOLLY_ENUCLEATION_PIPE,
                photoRes = R.drawable.img_sheep_a_oocyte_1797085291545
            ),
            VideoScene(
                id = "dolly_5",
                    startMs = 76080,
                title = "Birleştirme ve Elektrik Kıvılcımı",
                visualBadge = "SCNT • AKTİVASYON",
                analogyTag = "Yeni çipi takıp marşa basmak",
                narrationText = "Şimdi B koyununun çekirdeği, çekirdeksiz yumurta hücresine aktarıldı. Ardından hafif bir elektrik uyarısı verildi. Bu kıvılcım iki işi birden yaptı: Hücreleri kaynaştırdı ve döllenme olmuş gibi embriyo bölünmesini başlattı. İşte bu yönteme Somatik Hücre Çekirdeği Transferi denir.",
                subtitleText = "B'nin çekirdeği boş yumurtaya aktarıldı; elektrik uyarısı birleşmeyi ve bölünmeyi başlattı.",
                durationSeconds = 14,
                sceneType = VideoVisualSceneType.DOLLY_FUSION_SPARK,
                photoRes = R.drawable.img_lab_hero_1797085290481
            ),
            VideoScene(
                id = "dolly_6",
                    startMs = 94230,
                title = "277 Denemeden Yalnızca 1 Kuzu!",
                visualBadge = "277 → 29 → 1",
                analogyTag = "Zorlu eleme hunisi",
                narrationText = "Klonlama sanıldığı kadar kolay olmadı. İki yüz yetmiş yedi birleştirme denemesi yapıldı. Bunlardan sadece yirmi dokuzu embriyo olarak gelişebildi ve taşıyıcı annelere aktarıldı. Sonunda, bu zorlu huniden yalnızca tek bir sağlıklı kuzu çıktı: Dolly!",
                subtitleText = "Gerçek sonuç: 277 deneme → 29 embriyo → 1 sağlıklı kuzu (Dolly).",
                durationSeconds = 13,
                sceneType = VideoVisualSceneType.DOLLY_FUNNEL_277_1
            ),
            VideoScene(
                id = "dolly_7",
                    startMs = 109150,
                title = "Dolly Kime Benzedi? (Çekirdek + mtDNA)",
                visualBadge = "YÜZDE 99 B KOYUNU",
                analogyTag = "Tarif aynı, mutfak pili farklı",
                narrationText = "Dolly doğduğunda siyah yüzlü taşıyıcı anneye değil, çekirdek DNA'sını aldığı beyaz yüzlü B koyununa benzedi! Çünkü kalıtsal özelliklerin yaklaşık yüzde doksan dokuzu çekirdek DNA'sından gelir. Küçük bir fark olarak mitokondriyal DNA'sı ise yumurtayı veren A koyunundan geldi.",
                subtitleText = "Dolly beyaz yüzlü B koyununun genetik kopyasıydı; mitokondri DNA'sı A koyunundan geldi.",
                durationSeconds = 14,
                sceneType = VideoVisualSceneType.DOLLY_BIRTH_IDENTITY,
                photoRes = R.drawable.img_clone_lamb_victory_1797085290841
            ),
            VideoScene(
                id = "dolly_8",
                    startMs = 127960,
                title = "Telomerler, Yaş ve Etik Tartışmalar",
                visualBadge = "BİLİM VE ETİK",
                analogyTag = "Aşınmış ayakkabı bağcığı ucu",
                narrationText = "Dolly'nin kromozom uçlarındaki koruyucu telomerler beklenenden biraz kısa bulundu; çünkü çekirdek altı yaşındaki yetişkin bir koyundan gelmişti. Bu olay aynı zamanda şu soruyu gündeme getirdi: Bilim insanları bu gücü tedavi için mi kullanmalı, yoksa sınırlar ne olmalı?",
                subtitleText = "Yetişkin hücre kaynaklı telomer kısalması ve klonlamanın etik sınırları bilim gündemine girdi.",
                durationSeconds = 12,
                sceneType = VideoVisualSceneType.DOLLY_TELOMERE_ETHICS
            )
        )
    )

    val stageRoleLessons: List<VideoLesson> = listOf(
        VideoLesson(
            id = VIDEO_ID_SHEEP_A,
        audioRes = R.raw.audio_02_sheep_a,
        totalDurationMs = 50064,
            title = "A Koyunu: Yumurta Vericisi",
            shortTitle = "A • Yumurta Vericisi",
            durationLabel = "50 sn",
            category = VideoCategory.STAGE_ROLE,
            levelLabel = "Benzetmeli • Türkçe Sesli",
            summary = "A koyununun yumurta hücresini boş bir mutfak ve güç kaynağı benzetmesiyle öğren.",
            keyTakeaway = "A koyunu çekirdek DNA'sı vermez; sitoplazma ve mitokondriyal DNA sağlar.",
            relatedDiagrams = setOf(VisualDiagramType.SHEEP_A_OOCYTE, VisualDiagramType.ENUCLEATION),
            thumbnailRes = R.drawable.img_sheep_a_oocyte_1797085291545,
            scenes = listOf(
                VideoScene(
                    id = "a_1",
                    startMs = 0,
                    title = "Neden Yumurta Hücresi Gerekir?",
                    visualBadge = "A KOYUNU",
                    analogyTag = "Donanımlı boş mutfak",
                    narrationText = "Yumurta hücresini, içinde tencere, ocak ve bolca malzeme bulunan dev bir mutfak gibi düşün. Yeni bir canlıya başlangıç yapabilmek için bu zengin ortama, yani yumurta sitoplazmasına ihtiyacımız var.",
                    subtitleText = "Yumurta hücresi, embriyonun ilk günleri için gerekli tüm malzemeyi taşıyan dev mutfaktır.",
                    durationSeconds = 12,
                    sceneType = VideoVisualSceneType.SHEEP_A_KITCHEN,
                    photoRes = R.drawable.img_sheep_a_oocyte_1797085291545
                ),
                VideoScene(
                    id = "a_2",
                    startMs = 12170,
                    title = "Eski Tarifi Çıkar: Enükleasyon",
                    visualBadge = "ÇEKİRDEK ÇIKARILIR",
                    analogyTag = "Defteri temizlemek",
                    narrationText = "Ama mutfakta A koyununun kendi yemek tarifi kitabı, yani kendi çekirdeği duruyor. Eğer kopyalamak istediğimiz canlı B koyunuysa, A'nın kendi tarif defterini dışarı çıkarmalıyız. İşte çekirdeği çıkarma işlemine enükleasyon diyoruz.",
                    subtitleText = "A koyununun kendi çekirdek DNA'sı çıkarılır; yoksa yavru A'nın özelliklerini de alır.",
                    durationSeconds = 12,
                    sceneType = VideoVisualSceneType.SHEEP_A_EMPTY_NOTEBOOK
                ),
                VideoScene(
                    id = "a_3",
                    startMs = 27980,
                    title = "Sitoplazmadaki Gizli Pil: Mitokondri",
                    visualBadge = "mtDNA KATKISI",
                    analogyTag = "Mutfaktaki hazır pil paketi",
                    narrationText = "Çekirdek çıkarılsa bile yumurtanın içinde enerji üreten mitokondriler kalır. Mitokondrilerin kendi küçük DNA'sı vardır. Bu yüzden doğan kuzu görünüşte B'ye benzer ama enerji pilleri A koyunundan gelir.",
                    subtitleText = "Yumurtada kalan mitokondriler, yavruya küçük bir mitokondriyal DNA katkısı yapar.",
                    durationSeconds = 12,
                    sceneType = VideoVisualSceneType.SHEEP_A_BATTERY_MTDNA
                ),
                VideoScene(
                    id = "a_4",
                    startMs = 40770,
                    title = "Özet: A Koyunu Ne Verir?",
                    visualBadge = "HATIRLA",
                    analogyTag = "Boş mutfak + enerji",
                    narrationText = "Kısaca hatırla: A koyunu yavruya çekirdek DNA'sını vermez. Ona büyümeye başlayacağı sitoplazmayı ve enerji üreten mitokondrilerini verir.",
                    subtitleText = "A Koyunu: Sitoplazma + Mitokondri verir | Çekirdek DNA'sı VERMEZ.",
                    durationSeconds = 9,
                    sceneType = VideoVisualSceneType.DOLLY_ENUCLEATION_PIPE,
                    photoRes = R.drawable.img_sheep_a_oocyte_1797085291545
                )
            )
        ),
        VideoLesson(
            id = VIDEO_ID_SHEEP_B,
        audioRes = R.raw.audio_03_sheep_b,
        totalDurationMs = 47448,
            title = "B Koyunu: Vücut Hücresi (DNA Vericisi)",
            shortTitle = "B • Vücut Hücresi",
            durationLabel = "47 sn",
            category = VideoCategory.STAGE_ROLE,
            levelLabel = "Benzetmeli • Türkçe Sesli",
            summary = "Klon kuzunun kime benzeyeceğini belirleyen B koyununu USB bellek ve tarif kitabı benzetmesiyle izle.",
            keyTakeaway = "Doğan klon kuzu çekirdek DNA'sını B koyunundan alır ve genetik olarak ona benzer.",
            relatedDiagrams = setOf(VisualDiagramType.SHEEP_B_SOMATIC, VisualDiagramType.G0_SYNCHRONIZATION),
            thumbnailRes = R.drawable.img_sheep_b_somatic_1797085292161,
            scenes = listOf(
                VideoScene(
                    id = "b_1",
                    startMs = 0,
                    title = "Kopyalanan Bilgi Nereden Gelir?",
                    visualBadge = "B KOYUNU",
                    analogyTag = "Ana tarif kitabı",
                    narrationText = "B koyununu ana yemek tarifi kitabı gibi düşün. Rengi, tüy yapısı ve vücut planının neredeyse tamamı B koyununun sıradan bir vücut hücresi çekirdeğinde yazılıdır.",
                    subtitleText = "Vücut hücresi (somatik hücre), B koyununun tam 2n genetik planını taşır.",
                    durationSeconds = 11,
                    sceneType = VideoVisualSceneType.SHEEP_B_RECIPE_BOOK,
                    photoRes = R.drawable.img_sheep_b_somatic_1797085292161
                ),
                VideoScene(
                    id = "b_2",
                    startMs = 10170,
                    title = "Neden Meme veya Deri Hücresi Yeterli?",
                    visualBadge = "USB BELLEK GİBİ",
                    analogyTag = "Tüm dosya tek bellekte",
                    narrationText = "Bir insanın ya da koyunun neredeyse her vücut hücresinde aynı tam DNA dosyası vardır. Tıpkı aynı USB belleğin farklı odalardaki bilgisayarlarda durması gibi. Bu yüzden sperm yerine meme bezi hücresi kullanıldı.",
                    subtitleText = "Her vücut hücresinde aynı tam DNA bulunur; bu yüzden üreme hücresi şart değildir.",
                    durationSeconds = 12,
                    sceneType = VideoVisualSceneType.SHEEP_B_USB_CODE
                ),
                VideoScene(
                    id = "b_3",
                    startMs = 24290,
                    title = "G0 Uykusu: Duraklat Düğmesi",
                    visualBadge = "G0 EVRESİ",
                    analogyTag = "Oyunu duraklatmak",
                    narrationText = "Aktarım öncesi bu hücreye az besin verilerek G0 dinlenme evresine alınır. Tıpkı bir oyunu duraklatıp ana menüye dönmek gibi. Böylece yumurta hücresi, bu DNA'yı baştan okuyup sıfırdan embriyo yapabilir.",
                    subtitleText = "Besin azaltılınca hücre G0 evresinde dinlenir; DNA yeniden programlanmaya hazır olur.",
                    durationSeconds = 12,
                    sceneType = VideoVisualSceneType.SHEEP_B_PAUSE_G0
                ),
                VideoScene(
                    id = "b_4",
                    startMs = 37910,
                    title = "Özet: Klon Kime Benzer?",
                    visualBadge = "HATIRLA",
                    analogyTag = "DNA sahibi = B",
                    narrationText = "Sonuç çok net: Doğan klon kuzu, çekirdek DNA'sını B koyunundan aldığı için yaklaşık yüzde doksan dokuz oranında B koyununun ikizi gibi olur.",
                    subtitleText = "B Koyunu: Çekirdek DNA'sını verir → Klon kuzu B koyununa benzer.",
                    durationSeconds = 9,
                    sceneType = VideoVisualSceneType.DOLLY_BIRTH_IDENTITY,
                    photoRes = R.drawable.img_clone_lamb_victory_1797085290841
                )
            )
        ),
        VideoLesson(
            id = VIDEO_ID_LAB,
        audioRes = R.raw.audio_04_lab,
        totalDurationMs = 41784,
            title = "Laboratuvar: Çekirdek Transferi & Aktivasyon",
            shortTitle = "Lab • Aktarım",
            durationLabel = "42 sn",
            category = VideoCategory.STAGE_ROLE,
            levelLabel = "Benzetmeli • Türkçe Sesli",
            summary = "Mikropipetle çekirdek aktarımını ve elektrik uyarısıyla bölünme başlangıcını gör.",
            keyTakeaway = "Aktarılan çekirdek elektrik/kimyasal uyarıyla aktifleşir ve mitozla embriyoya dönüşür.",
            relatedDiagrams = setOf(
                VisualDiagramType.LAB_CULTURE,
                VisualDiagramType.NUCLEAR_TRANSFER,
                VisualDiagramType.ELECTROFUSION_ACTIVATION,
                VisualDiagramType.EMBRYO_DIVISION
            ),
            thumbnailRes = R.drawable.img_lab_hero_1797085290481,
            scenes = listOf(
                VideoScene(
                    id = "lab_1",
                    startMs = 0,
                    title = "Çipi Değiştir: Çekirdek Transferi",
                    visualBadge = "MİKROPİPET",
                    analogyTag = "Yeni çipi kasaya takmak",
                    narrationText = "Laboratuvarı bir tamir atölyesi gibi düşün. İçi boşaltılmış A yumurtasına, B koyununun çekirdeği çok ince cam bir iğneyle nazikçe yerleştirilir. Yeni hafıza çipi artık boş kasadadır.",
                    subtitleText = "B'nin çekirdeği, boşaltılmış A yumurtasına mikroskop altında dikkatle yerleştirilir.",
                    durationSeconds = 11,
                    sceneType = VideoVisualSceneType.LAB_SWAP_CHIP,
                    photoRes = R.drawable.img_lab_hero_1797085290481
                ),
                VideoScene(
                    id = "lab_2",
                    startMs = 11720,
                    title = "Marşa Bas: Elektriksel Aktivasyon",
                    visualBadge = "ELEKTRİK UYARISI",
                    analogyTag = "Aküye takviye vermek",
                    narrationText = "Sadece parçayı takmak yetmez; hücreye çalış komutu vermek gerekir. Kısa ve ölçülü bir elektrik akımı, tıpkı arabaya marş basmak gibi iki hücreyi kaynaştırır ve bölünmeyi başlatır.",
                    subtitleText = "Küçük bir elektrik uyarısı kaynaşmayı ve embriyo bölünmesini tetikler.",
                    durationSeconds = 11,
                    sceneType = VideoVisualSceneType.LAB_JUMP_START
                ),
                VideoScene(
                    id = "lab_3",
                    startMs = 20810,
                    title = "1 → 2 → 4 → Blastosist",
                    visualBadge = "MİTOZ BÖLÜNME",
                    analogyTag = "Kartopu gibi büyüme",
                    narrationText = "Uyarılan tek hücre artık mitozla bölünmeye başlar. İki, dört, sekiz derken yaklaşık bir hafta içinde yüzlerce hücreli minik bir top olur. Buna blastosist evresi denir.",
                    subtitleText = "Hücre 5–7 gün mitoz bölünmeler geçirerek embriyo (blastosist) halini alır.",
                    durationSeconds = 11,
                    sceneType = VideoVisualSceneType.LAB_CELL_DIVISION
                ),
                VideoScene(
                    id = "lab_4",
                    startMs = 32320,
                    title = "Sıra Taşıyıcı Anneye Nakilde",
                    visualBadge = "TRANSFER HAZIR",
                    analogyTag = "Fırına vermeye hazır",
                    narrationText = "Embriyo laboratuvarda güvenli boyuta ulaştığında artık kendi başına gelişebileceği sıcak bir ortama, yani taşıyıcı annenin rahmine nakledilmeye hazırdır.",
                    subtitleText = "Gelişen embriyo, taşıyıcı C koyununun rahmine aktarılmak üzere hazırlanır.",
                    durationSeconds = 9,
                    sceneType = VideoVisualSceneType.SHEEP_C_GREENHOUSE
                )
            )
        ),
        VideoLesson(
            id = VIDEO_ID_SHEEP_C,
        audioRes = R.raw.audio_05_sheep_c,
        totalDurationMs = 30048,
            title = "C Koyunu: Taşıyıcı Anne",
            shortTitle = "C • Taşıyıcı Anne",
            durationLabel = "30 sn",
            category = VideoCategory.STAGE_ROLE,
            levelLabel = "Benzetmeli • Türkçe Sesli",
            summary = "Taşıyıcı annenin rolünü sıcak bir sera benzetmesiyle kolayca kavra.",
            keyTakeaway = "Taşıyıcı anne embriyoyu büyütür ve doğurur; klon kuzuya DNA katkısı YAPMAZ.",
            relatedDiagrams = setOf(VisualDiagramType.SHEEP_C_SURROGATE),
            thumbnailRes = R.drawable.img_clone_lamb_victory_1797085290841,
            scenes = listOf(
                VideoScene(
                    id = "c_1",
                    startMs = 0,
                    title = "Sıcak Sera: Embriyoyu Büyütmek",
                    visualBadge = "C KOYUNU",
                    analogyTag = "Bitki için sıcak sera",
                    narrationText = "C koyununu sıcak bir sera gibi düşün. Tohum başka bir bitkiden gelir ama sıcak toprak, su ve koruma seradan sağlanır. C koyunu embriyoya tam olarak bu yaşam ortamını sunar.",
                    subtitleText = "Taşıyıcı anne rahmi, embriyonun güvenle büyüdüğü sıcak bir sera gibidir.",
                    durationSeconds = 12,
                    sceneType = VideoVisualSceneType.SHEEP_C_GREENHOUSE
                ),
                VideoScene(
                    id = "c_2",
                    startMs = 10740,
                    title = "C Koyunu DNA Verir mi? HAYIR!",
                    visualBadge = "SIFIR DNA KATKISI",
                    analogyTag = "Saksı çiçeğin genini değiştirmez",
                    narrationText = "Çok karıştırılan nokta şudur: C koyunu yavruyu karnında taşısa ve doğursa bile kendi DNA'sını vermez. Bir saksı içine ektiğiniz gül tohumunu papatyaya çeviremez!",
                    subtitleText = "C koyunu gebelik sağlar ama yavruya hiçbir genetik DNA vermez.",
                    durationSeconds = 12,
                    sceneType = VideoVisualSceneType.SHEEP_C_NO_DNA
                ),
                VideoScene(
                    id = "c_3",
                    startMs = 19880,
                    title = "148 Gün Sonra Doğum",
                    visualBadge = "KLON KUZU",
                    analogyTag = "Sera görevini tamamladı",
                    narrationText = "Koyunlarda gebelik yaklaşık yüz kırk sekiz gün sürer. Doğum zamanı geldiğinde C koyunu dünyaya sağlıklı ama genetik olarak B koyununa benzeyen bir kuzu getirir.",
                    subtitleText = "~148 gün sonunda doğan kuzu, B koyununun genetik kopyasıdır.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.DOLLY_BIRTH_IDENTITY,
                    photoRes = R.drawable.img_clone_lamb_victory_1797085290841
                )
            )
        )
    )

    val termConceptLessons: List<VideoLesson> = listOf(
        VideoLesson(
            id = VIDEO_ID_CLONING_BASICS,
        audioRes = R.raw.audio_06_cloning,
        totalDurationMs = 29808,
            title = "Klonlama ve Klon Nedir?",
            shortTitle = "Klonlama",
            durationLabel = "30 sn",
            category = VideoCategory.TERM_CONCEPT,
            levelLabel = "Benzetmeli • Türkçe Sesli",
            summary = "Klonlamayı bir belgenin fotokopisini çekmeye benzeterek 30 saniyede kavra.",
            keyTakeaway = "Klonlama genetik kopya üretmektir; oluşan canlıya klon denir.",
            relatedDiagrams = setOf(VisualDiagramType.CLONING_OVERVIEW, VisualDiagramType.TERMS_CELL_ANATOMY),
            scenes = listOf(
                VideoScene(
                    id = "cb_1",
                    startMs = 0,
                    title = "Fotokopi Benzetmesi",
                    visualBadge = "KLONLAMA",
                    analogyTag = "Birebir fotokopi",
                    narrationText = "Bir sayfayı fotokopi makinesine koyduğunda aynı yazıdan yeni bir kopya çıkar. Klonlama da canlı dünyasında benzer DNA bilgisine sahip yeni bir hücre ya da birey üretmektir.",
                    subtitleText = "Klonlama, aynı genetik bilgiye sahip yeni bir kopya oluşturma işlemidir.",
                    durationSeconds = 11,
                    sceneType = VideoVisualSceneType.TERM_PHOTOCOPY
                ),
                VideoScene(
                    id = "cb_2",
                    startMs = 10940,
                    title = "Elde Edilen Canlıya Klon Denir",
                    visualBadge = "KLON",
                    analogyTag = "Aynı kalıptan çıkan ikiz",
                    narrationText = "Bu işlem sonunda oluşan canlıya klon adı verilir. Klonun genleri ana canlıyla neredeyse aynıdır; ama yaşadığı ortam farklıysa davranışları farklı olabilir.",
                    subtitleText = "Oluşan kopya canlıya 'klon' denir; genetik yapısı vericiye çok benzer.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.DOLLY_BIRTH_IDENTITY,
                    photoRes = R.drawable.img_clone_lamb_victory_1797085290841
                ),
                VideoScene(
                    id = "cb_3",
                    startMs = 21210,
                    title = "Özet",
                    visualBadge = "AKILDA TUT",
                    analogyTag = "Sperm gerekmez",
                    narrationText = "Klonlamada döllenme yerine mevcut bir vücut hücresindeki tam DNA kullanılır. Bu yüzden kopya canlı tek bir genetik kaynaktan gelir.",
                    subtitleText = "Klonlama: Döllenmesiz genetik kopyalama | Ürün: Klon canlı.",
                    durationSeconds = 9,
                    sceneType = VideoVisualSceneType.TERM_PHOTOCOPY
                )
            )
        ),
        VideoLesson(
            id = VIDEO_ID_DNA,
        audioRes = R.raw.audio_07_dna,
        totalDurationMs = 28368,
            title = "DNA ve Hücre Çekirdeği",
            shortTitle = "DNA & Çekirdek",
            durationLabel = "28 sn",
            category = VideoCategory.TERM_CONCEPT,
            levelLabel = "Benzetmeli • Türkçe Sesli",
            summary = "Hücre çekirdeğini kütüphane, DNA'yı ise yaşam kitabı olarak gör.",
            keyTakeaway = "DNA kalıtsal bilgiyi taşır ve hücrenin yönetim merkezi çekirdekte bulunur.",
            relatedDiagrams = setOf(VisualDiagramType.DNA_NUCLEUS, VisualDiagramType.SOMATIC_VS_GERM),
            scenes = listOf(
                VideoScene(
                    id = "dna_1",
                    startMs = 0,
                    title = "Hücrenin Kütüphanesi: Çekirdek",
                    visualBadge = "ÇEKİRDEK",
                    analogyTag = "Şehrin yönetim binası",
                    narrationText = "Her hücreyi küçük bir şehir gibi düşün. Bu şehrin merkezindeki kütüphane ve yönetim binası çekirdektir. Canlının tüm planı burada saklanır.",
                    subtitleText = "Çekirdek, hücrenin yönetim merkezidir ve kalıtsal bilgiyi korur.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.TERM_DNA_LIBRARY
                ),
                VideoScene(
                    id = "dna_2",
                    startMs = 8400,
                    title = "Kitapların İçindeki Yazı: DNA",
                    visualBadge = "DNA",
                    analogyTag = "Yaşamın kullanım kılavuzu",
                    narrationText = "Kütüphanedeki kitapların içindeki yazılar ise DNA'dır. Göz rengi, tüy tipi, boy uzunluğu gibi tüm kalıtsal şifreler DNA'da yazılıdır.",
                    subtitleText = "DNA, canlının tüm kalıtsal özelliklerini şifreleyen moleküldür.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.SHEEP_B_USB_CODE
                ),
                VideoScene(
                    id = "dna_3",
                    startMs = 17300,
                    title = "Vücut Hücresi vs Üreme Hücresi",
                    visualBadge = "2n vs n",
                    analogyTag = "Tam kitap vs yarım kitap",
                    narrationText = "Vücut hücrelerinde yani somatik hücrelerde tam kitap vardır, yani iki n kromozom. Üreme hücrelerinde ise yarım kitap bulunur. Klonlamada tam plan için vücut hücresi seçilir.",
                    subtitleText = "Somatik (vücut) hücre 2n tam DNA taşır; üreme hücresi ise n yarım DNA taşır.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.TERM_DNA_LIBRARY
                )
            )
        ),
        VideoLesson(
            id = VIDEO_ID_ENUCLEATION,
        audioRes = R.raw.audio_08_enucleation,
        totalDurationMs = 28368,
            title = "Enükleasyon (Çekirdek Çıkarma)",
            shortTitle = "Enükleasyon",
            durationLabel = "28 sn",
            category = VideoCategory.TERM_CONCEPT,
            levelLabel = "Benzetmeli • Türkçe Sesli",
            summary = "Yumurtanın eski çekirdeğinin neden çıkarıldığını tek bakışta öğren.",
            keyTakeaway = "Enükleasyon, alıcı yumurtanın kendi çekirdek DNA'sının çıkarılması işlemidir.",
            relatedDiagrams = setOf(VisualDiagramType.TERMS_SCNT_TOOLS, VisualDiagramType.ENUCLEATION),
            scenes = listOf(
                VideoScene(
                    id = "en_1",
                    startMs = 0,
                    title = "Yeni Dosya Önce Yer Açar",
                    visualBadge = "ENÜKLEASYON",
                    analogyTag = "Eski çipi sökmek",
                    narrationText = "Bir telefona yeni hafıza kartı takmadan önce eskisini çıkarırsın. Klonlamada da alıcı yumurtanın kendi çekirdek DNA'sını çıkararak yeni çekirdeğe yer açarız.",
                    subtitleText = "Yumurtanın kendi çekirdeği çıkarılarak yeni DNA'ya temiz alan açılır.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.SHEEP_A_EMPTY_NOTEBOOK
                ),
                VideoScene(
                    id = "en_2",
                    startMs = 9670,
                    title = "Sitoplazma Zarar Görmez",
                    visualBadge = "MİKROPİPET",
                    analogyTag = "Dikkatli cerrah",
                    narrationText = "Çok ince cam uçlu bir mikropipetle sadece çekirdek alınır. Yumurtanın içi, yani sitoplazma ve enerji organelleri sağlam kalmalıdır.",
                    subtitleText = "Mikropipetle yalnızca çekirdek çıkarılır; sitoplazma canlı tutulur.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.DOLLY_ENUCLEATION_PIPE,
                    photoRes = R.drawable.img_sheep_a_oocyte_1797085291545
                ),
                VideoScene(
                    id = "en_3",
                    startMs = 18580,
                    title = "Çıkarılmazsa Ne Olur?",
                    visualBadge = "DİKKAT",
                    analogyTag = "İki şoförlü araba",
                    narrationText = "Eğer eski çekirdek çıkarılmazsa içeride çift DNA takımı olur. İki şoförün aynı direksiyonu tutması gibi hücre dengesi bozulur ve embriyo gelişemez.",
                    subtitleText = "Eski çekirdek kalırsa fazla kromozom oluşur ve sağlıklı gelişim durur.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.LAB_SWAP_CHIP
                )
            )
        ),
        VideoLesson(
            id = VIDEO_ID_G0,
        audioRes = R.raw.audio_09_g0,
        totalDurationMs = 28968,
            title = "G0 Dinlenme Evresi",
            shortTitle = "G0 Evresi",
            durationLabel = "29 sn",
            category = VideoCategory.TERM_CONCEPT,
            levelLabel = "Benzetmeli • Türkçe Sesli",
            summary = "Vücut hücresini klonlamaya hazırlayan uyku molasını öğren.",
            keyTakeaway = "G0 evresi, DNA'nın yumurtayla uyum içinde yeniden programlanmasını kolaylaştırır.",
            relatedDiagrams = setOf(VisualDiagramType.G0_SYNCHRONIZATION),
            scenes = listOf(
                VideoScene(
                    id = "g0_1",
                    startMs = 0,
                    title = "Koşan Atleti Durdurmak",
                    visualBadge = "G0 EVRESİ",
                    analogyTag = "Bekleme / pause modu",
                    narrationText = "Hızlı bölünen bir hücre, çalışan bir oyun gibidir. İçindeki bilgiyi sıfırlamak için önce oyunu duraklatmak gerekir. İşte bu duraklama molasına G0 evresi denir.",
                    subtitleText = "G0, hücrenin bölünmeyi durdurup beklemeye geçtiği dinlenme evresidir.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.SHEEP_B_PAUSE_G0
                ),
                VideoScene(
                    id = "g0_2",
                    startMs = 10150,
                    title = "Az Besin → Uyku Modu",
                    visualBadge = "SENKRONİZASYON",
                    analogyTag = "Ekranı kilitlemek",
                    narrationText = "Bilim insanları hücrenin besinini biraz azaltarak onu nazikçe dinlenmeye alır. Böylece çekirdek DNA'sı, boş yumurtaya geçtiğinde baştan okunmaya hazır hale gelir.",
                    subtitleText = "Besin azaltıldığında hücre G0'a geçer ve yumurtayla senkronize olur.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.DOLLY_MAMMARY_G0,
                    photoRes = R.drawable.img_sheep_b_somatic_1797085292161
                ),
                VideoScene(
                    id = "g0_3",
                    startMs = 20660,
                    title = "Sıfırdan Başlangıç",
                    visualBadge = "YENİDEN PROGRAMLAMA",
                    analogyTag = "Fabrika ayarı",
                    narrationText = "G0 molası sayesinde uzmanlaşmış bir meme hücresi bile, sanki yeni bir hayatın ilk günüymüş gibi embriyo programına dönebilir.",
                    subtitleText = "G0 evresi sayesinde yetişkin DNA'sı embriyo gibi yeniden çalışmaya başlar.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.LAB_JUMP_START
                )
            )
        ),
        VideoLesson(
            id = VIDEO_ID_MTDNA,
        audioRes = R.raw.audio_10_mtdna,
        totalDurationMs = 31320,
            title = "Mitokondriyal DNA (mtDNA)",
            shortTitle = "Mitokondri DNA",
            durationLabel = "31 sn",
            category = VideoCategory.TERM_CONCEPT,
            levelLabel = "Benzetmeli • Türkçe Sesli",
            summary = "Klonun neden %100 değil %99 benzer olduğunu pil benzetmesiyle gör.",
            keyTakeaway = "Mitokondriyal DNA yumurta vericisi A koyunundan gelir; çekirdek DNA'sı B'dendir.",
            relatedDiagrams = setOf(VisualDiagramType.MITOCHONDRIAL_DNA, VisualDiagramType.GENETIC_INHERITANCE),
            scenes = listOf(
                VideoScene(
                    id = "mt_1",
                    startMs = 0,
                    title = "Hücrenin Enerji Pilleri",
                    visualBadge = "MİTOKONDRİ",
                    analogyTag = "Küçük enerji pilleri",
                    narrationText = "Sitoplazmanın içinde enerji üreten küçük piller vardır: mitokondriler. Bu pillerin üzerinde kendi küçük kullanım kılavuzları, yani mitokondriyal DNA bulunur.",
                    subtitleText = "Mitokondriler sitoplazmada bulunur ve kendi küçük DNA'larını taşır.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.SHEEP_A_BATTERY_MTDNA
                ),
                VideoScene(
                    id = "mt_2",
                    startMs = 9930,
                    title = "Nereden Gelir?",
                    visualBadge = "A KOYUNU",
                    analogyTag = "Mutfaktaki eski pil",
                    narrationText = "Klonlamada biz A koyununun sadece çekirdeğini çıkardık, mutfaktaki pilleri yani mitokondrileri bırakmıştık. Bu yüzden mtDNA yumurtayı veren A koyunundan gelir.",
                    subtitleText = "Çekirdek DNA'sı B'den, mitokondriyal DNA ise A yumurtasından gelir.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.DOLLY_BIRTH_IDENTITY
                ),
                VideoScene(
                    id = "mt_3",
                    startMs = 21170,
                    title = "Yüzde 99 Kopya!",
                    visualBadge = "%99 B • %1 A",
                    analogyTag = "Küçük ama gerçek fark",
                    narrationText = "İşte bu yüzden klon kuzular yüzde yüz değil, yaklaşık yüzde doksan dokuz oranında B koyununa benzer. Kalan küçük fark sitoplazmadaki mtDNA'dandır.",
                    subtitleText = "Sonuç: Çekirdek DNA'sı B'nin, küçük mtDNA payı A'nın!",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.SHEEP_A_BATTERY_MTDNA
                )
            )
        ),
        VideoLesson(
            id = VIDEO_ID_TWINS,
        audioRes = R.raw.audio_11_twins,
        totalDurationMs = 25488,
            title = "Doğal Klon: Tek Yumurta İkizleri",
            shortTitle = "Doğal Klonlar",
            durationLabel = "25 sn",
            category = VideoCategory.TERM_CONCEPT,
            levelLabel = "Benzetmeli • Türkçe Sesli",
            summary = "Doğanın kendi klonlama örneğini saniyeler içinde anla.",
            keyTakeaway = "Tek yumurta ikizleri aynı zigotun bölünmesiyle oluşan doğal klonlardır.",
            relatedDiagrams = setOf(VisualDiagramType.IDENTICAL_TWINS),
            scenes = listOf(
                VideoScene(
                    id = "tw_1",
                    startMs = 0,
                    title = "Bir Hamur İkiye Bölünürse",
                    visualBadge = "TEK ZİGOT",
                    analogyTag = "Aynı hamurdan iki simit",
                    narrationText = "Tek yumurta ikizleri tek bir döllenmiş yumurtadan başlar. Bu hücre erken dönemde ikiye ayrılır ve her parça aynı tarifle birer bebek olur.",
                    subtitleText = "Tek yumurta ikizleri, aynı zigotun ikiye bölünmesiyle oluşur.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.TERM_TWINS_SPLIT
                ),
                VideoScene(
                    id = "tw_2",
                    startMs = 8810,
                    title = "Neden Doğal Klon Sayılırlar?",
                    visualBadge = "AYNI DNA",
                    analogyTag = "İki eşit kitap",
                    narrationText = "İki ikiz de aynı çekirdek DNA'sına sahip olduğu için doğada kendiliğinden oluşan birer doğal klon örneği sayılırlar.",
                    subtitleText = "Aynı genetik bilgiyi paylaştıkları için doğal klonlara en güzel örnektir.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.TERM_TWINS_SPLIT
                ),
                VideoScene(
                    id = "tw_3",
                    startMs = 16240,
                    title = "Aynı Gen, Farklı Deneyim",
                    visualBadge = "ÇEVRE ETKİSİ",
                    analogyTag = "Farklı anılar",
                    narrationText = "DNA'ları aynı olsa bile parmak izleri, hobileri ve davranışları zamanla farklılaşabilir. Çünkü hayat deneyimleri ve çevre de bizi şekillendirir.",
                    subtitleText = "DNA aynı olsa da çevre ve yaşam deneyimleri kişilikleri farklılaştırır.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.TERM_ENVIRONMENT_SEEDS
                )
            )
        ),
        VideoLesson(
            id = VIDEO_ID_THERAPEUTIC,
        audioRes = R.raw.audio_12_therapeutic,
        totalDurationMs = 25680,
            title = "Üreme vs Terapötik Klonlama",
            shortTitle = "Üreme vs Terapi",
            durationLabel = "26 sn",
            category = VideoCategory.TERM_CONCEPT,
            levelLabel = "Benzetmeli • Türkçe Sesli",
            summary = "İki klonlama türünü yeni araba üretmek ve yedek parça benzetmesiyle ayır.",
            keyTakeaway = "Üreme amaçlı klonlama yeni birey, terapötik klonlama hücre ve doku araştırması içindir.",
            relatedDiagrams = setOf(VisualDiagramType.THERAPEUTIC_VS_REPRODUCTIVE),
            scenes = listOf(
                VideoScene(
                    id = "th_1",
                    startMs = 0,
                    title = "Yeni Araba mı, Yedek Parça mı?",
                    visualBadge = "İKİ AMAÇ",
                    analogyTag = "Araba vs yedek parça",
                    narrationText = "Üreme amaçlı klonlamayı baştan yepyeni bir araba üretmek gibi düşün. Terapötik klonlamayı ise bozulan bir kapıyı onarmak için yedek parça üretmek gibi düşünebilirsin.",
                    subtitleText = "Üreme = yeni birey (araba) | Terapötik = hücre/doku (yedek parça).",
                    durationSeconds = 12,
                    sceneType = VideoVisualSceneType.TERM_CAR_VS_SPARE_PARTS
                ),
                VideoScene(
                    id = "th_2",
                    startMs = 9620,
                    title = "Üreme Amaçlı Klonlama",
                    visualBadge = "YENİ BİREY",
                    analogyTag = "Dolly örneği",
                    narrationText = "Üreme amaçlı klonlamada embriyo taşıyıcı anneye aktarılır ve Dolly gibi yeni bir canlı dünyaya gelir.",
                    subtitleText = "Amaç: Taşıyıcı anneyle yeni bir birey doğurmak (ör. Dolly).",
                    durationSeconds = 11,
                    sceneType = VideoVisualSceneType.DOLLY_BIRTH_IDENTITY
                ),
                VideoScene(
                    id = "th_3",
                    startMs = 16020,
                    title = "Terapötik Klonlama",
                    visualBadge = "KÖK HÜCRE & TEDAVİ",
                    analogyTag = "Hücre tamiri",
                    narrationText = "Terapötik klonlamada ise amaç yeni bir birey doğurmak değildir. Laboratuvarda kök hücre ve doku elde edip hastalık araştırmaları ve tedaviler için kullanmaktır.",
                    subtitleText = "Amaç: Hastalık araştırmaları ve tedavi için kök hücre/doku elde etmek.",
                    durationSeconds = 11,
                    sceneType = VideoVisualSceneType.TERM_CAR_VS_SPARE_PARTS
                )
            )
        ),
        VideoLesson(
            id = VIDEO_ID_ENGINEERING,
        audioRes = R.raw.audio_13_engineering,
        totalDurationMs = 26472,
            title = "Klonlama vs Genetik Mühendisliği",
            shortTitle = "Gen Mühendisliği",
            durationLabel = "26 sn",
            category = VideoCategory.TERM_CONCEPT,
            levelLabel = "Benzetmeli • Türkçe Sesli",
            summary = "Yazıyı kopyalamak ile yazıyı düzenlemek arasındaki farkı gör.",
            keyTakeaway = "Klonlama mevcut DNA'yı kopyalar; genetik mühendisliği DNA üzerinde değişiklik yapar.",
            relatedDiagrams = setOf(VisualDiagramType.CLONING_VS_ENGINEERING),
            scenes = listOf(
                VideoScene(
                    id = "ge_1",
                    startMs = 0,
                    title = "Kopyala vs Düzenle",
                    visualBadge = "TEMEL FARK",
                    analogyTag = "Fotokopi vs metin editörü",
                    narrationText = "Bilgisayarda bir metni olduğu gibi kopyalarsan bu klonlamadır. Metnin içindeki bir cümleyi silip yerine yeni özellik eklersen bu genetik mühendisliğidir.",
                    subtitleText = "Klonlama = Kopyala | Genetik mühendisliği = Değiştir / Düzenle.",
                    durationSeconds = 11,
                    sceneType = VideoVisualSceneType.TERM_EDIT_VS_COPY
                ),
                VideoScene(
                    id = "ge_2",
                    startMs = 9300,
                    title = "İkisi Birlikte de Kullanılabilir",
                    visualBadge = "BİLİMDE KULLANIM",
                    analogyTag = "Düzenle sonra çoğalt",
                    narrationText = "Bilim insanları bazen önce bir DNA parçasını düzenler, sonra klonlama ile bu özellikli canlıları çoğaltır. Yine de tanımları birbirinden farklıdır.",
                    subtitleText = "Önce gen değiştirilip sonra klonlanabilir; ancak ikisi farklı işlemlerdir.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.TERM_EDIT_VS_COPY
                ),
                VideoScene(
                    id = "ge_3",
                    startMs = 18750,
                    title = "Çeşitlilik Uyarısı",
                    visualBadge = "GENETİK ÇEŞİTLİLİK",
                    analogyTag = "Tek tip ürün riski",
                    narrationText = "Klonlama tek başına genetik çeşitliliği artırmaz. Herkes aynı genlere sahip olursa tek bir hastalık tüm sürüyü etkileyebilir.",
                    subtitleText = "Klonlama genetik çeşitliliği artırmaz; bu yüzden doğal üreme çok değerlidir.",
                    durationSeconds = 9,
                    sceneType = VideoVisualSceneType.TERM_ENVIRONMENT_SEEDS
                )
            )
        ),
        VideoLesson(
            id = VIDEO_ID_ENVIRONMENT,
        audioRes = R.raw.audio_14_environment,
        totalDurationMs = 28200,
            title = "Çevre Etkisi ve Etik",
            shortTitle = "Çevre & Etik",
            durationLabel = "28 sn",
            category = VideoCategory.TERM_CONCEPT,
            levelLabel = "Benzetmeli • Türkçe Sesli",
            summary = "Aynı DNA'nın farklı ortamlarda neden farklı sonuçlar verebildiğini keşfet.",
            keyTakeaway = "Davranış ve görünüşü yalnız DNA değil; çevre, beslenme ve deneyimler de belirler.",
            relatedDiagrams = setOf(
                VisualDiagramType.ENVIRONMENT_PHENOTYPE,
                VisualDiagramType.GENETIC_DIVERSITY_RISK,
                VisualDiagramType.ETHICS_CONSERVATION
            ),
            scenes = listOf(
                VideoScene(
                    id = "ev_1",
                    startMs = 0,
                    title = "İki Tohum, İki Farklı Bahçe",
                    visualBadge = "ÇEVRE ETKİSİ",
                    analogyTag = "Güneş vs gölge bahçe",
                    narrationText = "Aynı bitkiden iki özdeş tohum al. Birini güneşli ve bol sulu bahçeye, diğerini gölgeye ek. Aynı DNA'ya sahip olsalar bile boyları ve sağlıkları farklı olur.",
                    subtitleText = "Aynı DNA'ya sahip iki canlı, farklı çevrelerde farklı özellikler gösterebilir.",
                    durationSeconds = 11,
                    sceneType = VideoVisualSceneType.TERM_ENVIRONMENT_SEEDS
                ),
                VideoScene(
                    id = "ev_2",
                    startMs = 10380,
                    title = "Davranışlar Kopyalanamaz",
                    visualBadge = "ÖĞRENME",
                    analogyTag = "Aynı gitar, farklı şarkı",
                    narrationText = "Bir klonun anıları ve huyu kopyalanamaz. Aynı marka iki gitardan farklı müzikler çalmak gibi, her klon kendi hayatını yaşar ve öğrenir.",
                    subtitleText = "Klonlama DNA'yı kopyalar; anıları, eğitimi ve deneyimleri kopyalamaz.",
                    durationSeconds = 10,
                    sceneType = VideoVisualSceneType.TERM_ENVIRONMENT_SEEDS
                ),
                VideoScene(
                    id = "ev_3",
                    startMs = 19410,
                    title = "Neden Etik Kurallar Gerekir?",
                    visualBadge = "ETİK & SORUMLULUK",
                    analogyTag = "Güçlü araç, güvenli kural",
                    narrationText = "Klonlama güçlü bir bilim aracıdır. Canlı sağlığı, çeşitlilik ve toplumsal etkiler yüzünden bilimde etik kurallar ve sınırlar büyük önem taşır.",
                    subtitleText = "Bilimsel ve toplumsal sonuçları nedeniyle klonlama etik kurallarla değerlendirilir.",
                    durationSeconds = 9,
                    sceneType = VideoVisualSceneType.DOLLY_TELOMERE_ETHICS
                )
            )
        )
    )

    val allLessons: List<VideoLesson> =
        listOf(dollyFeatureLesson) + stageRoleLessons + termConceptLessons

    fun findLessonById(id: String): VideoLesson? = allLessons.find { it.id == id }

    fun findLessonForDiagram(diagramType: VisualDiagramType): VideoLesson {
        val exactMatch = (termConceptLessons + stageRoleLessons + listOf(dollyFeatureLesson))
            .firstOrNull { diagramType in it.relatedDiagrams }
        return exactMatch ?: dollyFeatureLesson
    }

    /**
     * Ultra-clear, high-school friendly everyday explanation shown when a player misses a question.
     * Replaces dense jargon with short, memorable, visual language.
     */
    fun simpleGuideFor(diagramType: VisualDiagramType): SimpleRemediationGuide = when (diagramType) {
        VisualDiagramType.CLONING_OVERVIEW, VisualDiagramType.TERMS_CELL_ANATOMY -> SimpleRemediationGuide(
            shortTitle = "Basitçe Anlayalım: Klonlama",
            plainMeaning = "Klonlama, bir canlının genetik olarak neredeyse aynı kopyasını üretmektir. Çıkan canlıya 'klon' denir.",
            everydayAnalogy = "Fotokopi makinesi gibi: Elindeki sayfanın (DNA'nın) aynısından bir tane daha üretirsin.",
            quickBullets = listOf(
                "Sperm ve döllenme olmadan vücut hücresinden kopya yapılır.",
                "Oluşan yeni canlı, DNA'yı veren canlıya çok benzer."
            )
        )
        VisualDiagramType.DOLLY_MAMMARY -> SimpleRemediationGuide(
            shortTitle = "Basitçe Anlayalım: Koyun Dolly",
            plainMeaning = "Dolly, yetişkin bir koyunun meme bezi (vücut) hücresinden klonlanan ilk memelidir.",
            everydayAnalogy = "Vücudun herhangi bir odasındaki (meme bezi) raftan tam yemek kitabı (DNA) almak gibidir.",
            quickBullets = listOf(
                "Çekirdek 6 yaşındaki yetişkin beyaz yüzlü koyundan alındı.",
                "Bu deney memelilerin yetişkin hücreden kopyalanabileceğini kanıtladı."
            )
        )
        VisualDiagramType.DNA_NUCLEUS, VisualDiagramType.SOMATIC_VS_GERM -> SimpleRemediationGuide(
            shortTitle = "Basitçe Anlayalım: Çekirdek ve DNA",
            plainMeaning = "DNA canlının tüm özellik şifrelerini taşır ve hücrenin çekirdeğinde durur.",
            everydayAnalogy = "Çekirdek kütüphanedir, DNA içindeki yaşam kitabıdır.",
            quickBullets = listOf(
                "Vücut (somatik) hücresinde tam DNA (2n) bulunur.",
                "Üreme hücresinde ise yarım DNA (n) vardır."
            )
        )
        VisualDiagramType.ENUCLEATION, VisualDiagramType.TERMS_SCNT_TOOLS, VisualDiagramType.SHEEP_A_OOCYTE -> SimpleRemediationGuide(
            shortTitle = "Basitçe Anlayalım: Yumurta ve Enükleasyon",
            plainMeaning = "Alıcı yumurtanın kendi çekirdeği çıkarılır; böylece sadece yeni aktaracağımız DNA çalışır.",
            everydayAnalogy = "Boş bir mutfaktan eski tarif defterini çıkarıp sadece yeni tarifi koymak gibidir.",
            quickBullets = listOf(
                "Eski çekirdek çıkarılmazsa iki DNA karışır, gelişim bozulur.",
                "Yumurtanın içi (sitoplazma) canlı tutulur."
            )
        )
        VisualDiagramType.G0_SYNCHRONIZATION, VisualDiagramType.SHEEP_B_SOMATIC -> SimpleRemediationGuide(
            shortTitle = "Basitçe Anlayalım: B Koyunu ve G0 Uykusu",
            plainMeaning = "B koyununun vücut hücresi, besini azaltılarak G0 dinlenme evresine alınır ki yumurta onu sıfırdan okuyabilsin.",
            everydayAnalogy = "Oyunu duraklatıp ana menüye dönmek gibi: Yeniden başlatmak kolaylaşır.",
            quickBullets = listOf(
                "Klon kuzu çekirdek DNA'sını B koyunundan alır.",
                "G0 molası uyumsuzluk hatasını azaltır."
            )
        )
        VisualDiagramType.NUCLEAR_TRANSFER, VisualDiagramType.ELECTROFUSION_ACTIVATION, VisualDiagramType.LAB_CULTURE, VisualDiagramType.STAGES_FUSION_TIMELINE -> SimpleRemediationGuide(
            shortTitle = "Basitçe Anlayalım: Aktarım ve Elektrik Uyarısı",
            plainMeaning = "B'nin çekirdeği boş A yumurtasına konur; elektrik uyarısı ile birleştirilir ve bölünme başlar.",
            everydayAnalogy = "Yeni çipi takıp arabaya marş basmak gibidir.",
            quickBullets = listOf(
                "Elektrik uyarısı döllenme yerine 'başla!' komutu verir.",
                "Hücre bölünerek 5–7 günde embriyo (blastosist) olur."
            )
        )
        VisualDiagramType.EMBRYO_DIVISION -> SimpleRemediationGuide(
            shortTitle = "Basitçe Anlayalım: Embriyo Gelişimi",
            plainMeaning = "Aktive edilen hücre mitozla 2, 4, 8 diye bölünerek embriyo haline gelir; sonra rahme konur.",
            everydayAnalogy = "Küçük bir kartopunun yuvarlanıp büyümesi gibidir.",
            quickBullets = listOf(
                "Embriyo henüz yetişkin değildir; gelişimin erken halidir.",
                "Rahme nakilden önce uygun bölünme aşamasına ulaşmalıdır."
            )
        )
        VisualDiagramType.SHEEP_C_SURROGATE, VisualDiagramType.STAGES_BIRTH_OUTCOME -> SimpleRemediationGuide(
            shortTitle = "Basitçe Anlayalım: Taşıyıcı Anne (C)",
            plainMeaning = "C koyunu sadece embriyoyu rahminde büyütür ve doğurur; DNA vermez.",
            everydayAnalogy = "Sıcak bir sera gibidir: Tohumu büyütür ama tohumun türünü değiştirmez.",
            quickBullets = listOf(
                "Taşıyıcı anne besin, koruma ve gelişim ortamı sağlar.",
                "Doğan yavru C'ye değil, çekirdeği veren B'ye benzer."
            )
        )
        VisualDiagramType.MITOCHONDRIAL_DNA, VisualDiagramType.GENETIC_INHERITANCE -> SimpleRemediationGuide(
            shortTitle = "Basitçe Anlayalım: Mitokondriyal DNA",
            plainMeaning = "Çekirdek DNA'sı B'den gelir (%99), ama sitoplazmadaki mitokondri DNA'sı yumurtayı veren A'dan gelir.",
            everydayAnalogy = "Tarif kitabı B'den, mutfaktaki hazır enerji pilleri A'dandır.",
            quickBullets = listOf(
                "Yumurtanın çekirdeği alınsa da mitokondriler içinde kalır.",
                "Bu yüzden klon kuzu %100 değil, ~%99 B koyununa benzer."
            )
        )
        VisualDiagramType.IDENTICAL_TWINS -> SimpleRemediationGuide(
            shortTitle = "Basitçe Anlayalım: Doğal Klonlar",
            plainMeaning = "Tek yumurta ikizleri tek bir yumurtadan bölündüğü için aynı DNA'yı taşıyan doğal klonlardır.",
            everydayAnalogy = "Aynı hamurun ikiye bölünüp iki eşit ekmek olması gibidir.",
            quickBullets = listOf(
                "Aynı kromozom sayısı ve benzer genetik bilgi taşırlar.",
                "Yaşam deneyimleri farklı olduğu için huyları değişebilir."
            )
        )
        VisualDiagramType.THERAPEUTIC_VS_REPRODUCTIVE -> SimpleRemediationGuide(
            shortTitle = "Basitçe Anlayalım: İki Klonlama Türü",
            plainMeaning = "Üreme amaçlı klonlama yeni birey doğurur; terapötik klonlama sadece hücre/doku araştırması içindir.",
            everydayAnalogy = "Biri yeni araba üretmek, diğeri bozulan parça için yedek parça üretmek gibidir.",
            quickBullets = listOf(
                "Üreme amaçlı: Dolly gibi yeni canlı.",
                "Terapötik: Hastalık tedavisi ve kök hücre araştırması."
            )
        )
        VisualDiagramType.CLONING_VS_ENGINEERING -> SimpleRemediationGuide(
            shortTitle = "Basitçe Anlayalım: Kopyala vs Değiştir",
            plainMeaning = "Klonlama DNA'yı kopyalamaktır; genetik mühendisliği ise DNA üzerinde değişiklik yapmaktır.",
            everydayAnalogy = "Yazıyı fotokopi çekmek klonlama, cümleyi silip yeniden yazmak gen mühendisliğidir.",
            quickBullets = listOf(
                "Klonlama = var olan genetik yapıyı çoğaltır.",
                "Genetik mühendisliği = yeni özellik ekler veya değiştirir."
            )
        )
        VisualDiagramType.ENVIRONMENT_PHENOTYPE -> SimpleRemediationGuide(
            shortTitle = "Basitçe Anlayalım: Çevre Etkisi",
            plainMeaning = "Aynı DNA'ya sahip canlılar farklı ortam ve beslenmede farklı görünüş veya davranış gösterebilir.",
            everydayAnalogy = "Aynı tohumdan biri güneşli, biri gölge bahçede büyürse farklı görünür.",
            quickBullets = listOf(
                "Davranışlar DNA ile birlikte öğrenme ve deneyimle oluşur.",
                "Hastalık direnci ve fiziksel görünüş çevreden etkilenir."
            )
        )
        VisualDiagramType.GENETIC_DIVERSITY_RISK -> SimpleRemediationGuide(
            shortTitle = "Basitçe Anlayalım: Genetik Çeşitlilik",
            plainMeaning = "Klonlama aynı DNA'yı tekrar ettiği için genetik çeşitliliği artırmaz.",
            everydayAnalogy = "Tüm futbolcular aynı özellikte olursa her taktiğe karşı savunmasız kalırsın.",
            quickBullets = listOf(
                "Çeşitlilik doğal üremede farklı genler birleşince artar.",
                "Tek tip genler aynı hastalığa aynı anda yakalanma riskini artırır."
            )
        )
        VisualDiagramType.ETHICS_CONSERVATION, VisualDiagramType.STAGE_BOXES_WORKFLOW -> SimpleRemediationGuide(
            shortTitle = "Basitçe Anlayalım: Bilim ve Etik",
            plainMeaning = "Klonlama güçlü bir teknoloji olduğu için toplumsal, ahlaki ve sağlık sonuçları nedeniyle etik kurallar gerekir.",
            everydayAnalogy = "Güçlü bir araba yapıyorsan trafik kuralları da koymak zorundasın.",
            quickBullets = listOf(
                "Hayvan sağlığı, doğa dengesi ve insan onuru korunmalıdır.",
                "Etik tartışmalar bilimin güvenli ilerlemesini sağlar."
            )
        )
    }
}
