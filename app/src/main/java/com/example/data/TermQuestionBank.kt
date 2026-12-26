package com.example.data

import com.example.types.BiologyTerm
import com.example.types.QuestionDifficulty
import com.example.types.QuestionFormat
import com.example.types.RemediationCard
import com.example.types.TermOption
import com.example.types.VisualDiagramType

internal object TermQuestionBank {

    internal fun buildMcTerm(
        id: String,
        title: String,
        subtitle: String,
        difficulty: QuestionDifficulty,
        format: QuestionFormat,
        diagramType: VisualDiagramType,
        question: String,
        options: List<Pair<String, Boolean>>,
        correctFeedback: String,
        wrongFeedback: String,
        remediationTitle: String,
        remediationSummary: String,
        remediationPoints: List<String>,
        analogy: String
    ): BiologyTerm {
        return BiologyTerm(
            id = id,
            title = title,
            subtitle = subtitle,
            difficulty = difficulty,
            questionFormat = format,
            question = question,
            options = options.mapIndexed { idx, (label, isCorrect) ->
                TermOption(
                    id = "${id}_opt_$idx",
                    label = label,
                    isCorrect = isCorrect,
                    quickFeedback = if (isCorrect) correctFeedback else wrongFeedback
                )
            },
            remediation = RemediationCard(
                title = remediationTitle,
                summary = remediationSummary,
                schematicPoints = remediationPoints,
                analogy = analogy,
                diagramType = diagramType
            )
        )
    }

    internal fun buildTfTerm(
        id: String,
        title: String,
        subtitle: String,
        diagramType: VisualDiagramType,
        statement: String,
        answerIsTrue: Boolean,
        correctFeedback: String,
        wrongFeedback: String,
        remediationTitle: String,
        remediationSummary: String,
        remediationPoints: List<String>,
        analogy: String
    ): BiologyTerm {
        return BiologyTerm(
            id = id,
            title = title,
            subtitle = subtitle,
            difficulty = QuestionDifficulty.TRUE_FALSE,
            questionFormat = QuestionFormat.TRUE_FALSE,
            question = "Doğru mu Yanlış mı?: \"$statement\"",
            options = listOf(
                TermOption(
                    id = "${id}_true",
                    label = "Doğru",
                    isCorrect = answerIsTrue,
                    quickFeedback = if (answerIsTrue) correctFeedback else wrongFeedback
                ),
                TermOption(
                    id = "${id}_false",
                    label = "Yanlış",
                    isCorrect = !answerIsTrue,
                    quickFeedback = if (!answerIsTrue) correctFeedback else wrongFeedback
                )
            ),
            remediation = RemediationCard(
                title = remediationTitle,
                summary = remediationSummary,
                schematicPoints = remediationPoints,
                analogy = analogy,
                diagramType = diagramType
            )
        )
    }

    val easyQuestions: List<BiologyTerm> = listOf(
        buildMcTerm(
            id = "q_easy_01",
            title = "Klonlama Kavramı",
            subtitle = "Temel Bilgi",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.CLONING_OVERVIEW,
            question = "Klonlama nedir?",
            options = listOf(
                "Bir canlının beslenmesini değiştirme işlemi" to false,
                "Genetik olarak aynı veya çok benzer kopyalar oluşturma işlemi" to true,
                "Canlıların yaşını belirleme işlemi" to false,
                "Hücreleri yok etme işlemi" to false
            ),
            correctFeedback = "Doğru! Klonlama, genetik olarak aynı veya çok benzer kopyalar oluşturma işlemidir.",
            wrongFeedback = "Klonlama beslenme ya da yaş belirleme değil, genetik kopya oluşturma sürecidir.",
            remediationTitle = "Klonlama Nedir?",
            remediationSummary = "Klonlama, bir hücre ya da canlının kalıtsal bilgisi esas alınarak genetik olarak aynı veya çok benzer kopyalarının üretilmesidir.",
            remediationPoints = listOf(
                "Eşeyli üreme yerine vücut hücresi çekirdeği kullanılır.",
                "Oluşan birey çekirdek DNA'sı yönünden verici canlıya benzer."
            ),
            analogy = "Bir belgenin birebir fotokopisini almak gibidir; içerik aynı kalır."
        ),
        buildMcTerm(
            id = "q_easy_02",
            title = "Klon Kavramı",
            subtitle = "Temel Bilgi",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.CLONING_OVERVIEW,
            question = "Klonlama sonucunda oluşturulan canlıya ne denir?",
            options = listOf(
                "Klon" to true,
                "Mutasyon" to false,
                "Hibrit" to false,
                "Fosil" to false
            ),
            correctFeedback = "Harika! Klonlama yöntemiyle elde edilen canlıya klon adı verilir.",
            wrongFeedback = "Mutasyon DNA değişimi, hibrit melez, fosil ise kalıntıdır; doğru yanıt klondur.",
            remediationTitle = "Klon Ne Demektir?",
            remediationSummary = "Klonlama sonucunda ortaya çıkan ve genetik yapısı verici canlıyla neredeyse aynı olan yeni bireye 'klon' denir.",
            remediationPoints = listOf(
                "Klon, İngilizce 'clone' kelimesinden gelir ve kopya canlıyı ifade eder.",
                "Doğal tek yumurta ikizleri de birer doğal klon örneğidir."
            ),
            analogy = "Aynı kalıptan çıkan iki heykel gibi; ikincisi birincisinin klonudur."
        ),
        buildMcTerm(
            id = "q_easy_03",
            title = "Dolly'nin Yöntemi",
            subtitle = "Klonlama Tarihi",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.PROCESS_SEQUENCE,
            diagramType = VisualDiagramType.NUCLEAR_TRANSFER,
            question = "Dünyaca tanınan koyun Dolly hangi yöntemle klonlanmıştır?",
            options = listOf(
                "Yapay seçilim" to false,
                "Somatik hücre çekirdeği transferi" to true,
                "Aşılama" to false,
                "Döllenme" to false
            ),
            correctFeedback = "Tebrikler! Dolly, somatik hücre çekirdeği transferi (SCNT) yöntemiyle üretildi.",
            wrongFeedback = "Dolly spermle döllenmeyle değil, vücut hücresi çekirdeğinin yumurtaya aktarılmasıyla üretildi.",
            remediationTitle = "Somatik Hücre Çekirdeği Transferi",
            remediationSummary = "1996 yılında klonlanan Dolly, yetişkin bir koyunun vücut hücresi çekirdeğinin çekirdeksiz yumurtaya aktarılmasıyla dünyaya gelmiştir.",
            remediationPoints = listOf(
                "Yetişkin bir memelinin vücut hücresinden ilk kez yeni bir canlı elde edildi.",
                "Bu teknikte sperm ve döllenme kullanılmaz."
            ),
            analogy = "Eski bir arabanın motorunu (çekirdeğini) başka bir gövdeye (yumurtaya) takıp yeniden çalıştırmak gibidir."
        ),
        buildMcTerm(
            id = "q_easy_04",
            title = "Dolly'nin Hücre Kaynağı",
            subtitle = "B Koyunu Vericisi",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.DOLLY_MAMMARY,
            question = "Dolly'nin klonlanmasında çekirdek hangi hücreden alınmıştır?",
            options = listOf(
                "Yumurta hücresi" to false,
                "Sinir hücresi" to false,
                "Yetişkin koyunun meme bezi hücresi" to true,
                "Kan hücresi" to false
            ),
            correctFeedback = "Doğru! Dolly'nin genetik bilgisi yetişkin bir koyunun meme bezi hücresinden alındı.",
            wrongFeedback = "Dolly deneyinde çekirdek vericisi olarak yetişkin bir koyunun meme bezi hücresi kullanıldı.",
            remediationTitle = "Meme Bezi Hücresi Kullanımı",
            remediationSummary = "Dolly deneyinde 6 yaşındaki yetişkin bir koyunun meme bezinden alınan vücut hücresi çekirdek kaynağı olarak kullanıldı.",
            remediationPoints = listOf(
                "Meme bezi hücresi bir vücut (somatik) hücresidir.",
                "2n kromozomlu çekirdek tüm vücut genetik bilgisini taşır."
            ),
            analogy = "Vücudun herhangi bir bölümündeki kütüphaneden (meme bezi hücresi) tam ansiklopedi setini almak gibidir."
        ),
        buildMcTerm(
            id = "q_easy_05",
            title = "Çekirdekteki Kalıtım",
            subtitle = "Hücre Yapısı",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.DNA_NUCLEUS,
            question = "Hücre çekirdeğinde ağırlıklı olarak hangi kalıtsal bilgi bulunur?",
            options = listOf(
                "DNA" to true,
                "Su" to false,
                "Yağ" to false,
                "Glikoz" to false
            ),
            correctFeedback = "Kesinlikle! Kalıtsal özellikleri belirleyen DNA molekülü hücre çekirdeğinde yer alır.",
            wrongFeedback = "Su, yağ ve glikoz kalıtsal bilgi taşımaz; kalıtsal bilgi DNA'dadır.",
            remediationTitle = "Çekirdek ve DNA",
            remediationSummary = "Ökaryot hücrelerde canlının kalıtsal özelliklerini kodlayan DNA molekülleri kromozomlar halinde çekirdeğin içinde korunur.",
            remediationPoints = listOf(
                "DNA canlının genetik şifresini taşır.",
                "Klonlamada aktarılan şey aslında bu çekirdek DNA'sıdır."
            ),
            analogy = "Çekirdek kasa, DNA ise o kasanın içindeki ana şifre defteridir."
        ),
        buildMcTerm(
            id = "q_easy_06",
            title = "Somatik Hücre Tanımı",
            subtitle = "Hücre Çeşitleri",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.SOMATIC_VS_GERM,
            question = "Somatik hücre neyi ifade eder?",
            options = listOf(
                "Üreme hücresi" to false,
                "Vücut hücresi" to true,
                "Sadece yumurta hücresi" to false,
                "Sadece sperm hücresi" to false
            ),
            correctFeedback = "Doğru! Somatik hücre, sperm ve yumurta dışındaki tüm vücut hücreleridir.",
            wrongFeedback = "Yumurta ve sperm üreme hücresidir; somatik hücre vücut hücresi anlamına gelir.",
            remediationTitle = "Somatik (Vücut) Hücre",
            remediationSummary = "Canlının deri, kas, meme bezi veya karaciğer gibi dokularını oluşturan ve tam kromozom sayısına (2n) sahip hücrelere somatik hücre denir.",
            remediationPoints = listOf(
                "Üreme hücreleri (n) değil, vücut hücreleridir (2n).",
                "Klonlamada çekirdek kaynağı olarak kullanılırlar."
            ),
            analogy = "Bir binanın duvarlarını oluşturan standart tuğlalar vücut hücreleridir."
        ),
        buildMcTerm(
            id = "q_easy_07",
            title = "Çekirdek Çıkarma Amacı",
            subtitle = "A Koyunu İşlemi",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.PROCESS_SEQUENCE,
            diagramType = VisualDiagramType.ENUCLEATION,
            question = "Klonlama çalışmalarında yumurta hücresinin çekirdeğinin çıkarılmasının temel amacı nedir?",
            options = listOf(
                "Hücreyi büyütmek" to false,
                "Yumurta hücresinin kendi çekirdek DNA'sını devre dışı bırakmak" to true,
                "Hücreyi renklendirmek" to false,
                "DNA'yı tamamen yok etmek" to false
            ),
            correctFeedback = "Doğru! Yumurta hücresinin kendi DNA'sı çıkarılır ki yerine klonlanacak DNA konabilsin.",
            wrongFeedback = "Amaç yumurta hücresinin kendi çekirdek DNA'sını ortamdan uzaklaştırıp yeni çekirdeğe yer açmaktır.",
            remediationTitle = "Yumurtanın Çekirdeği Neden Çıkarılır?",
            remediationSummary = "Yumurta hücresinin kendi çekirdeği kalırsa yeni aktarılan çekirdekle kromozomlar üst üste biner. Bu yüzden yumurtanın kendi çekirdek DNA'sı çıkarılır.",
            remediationPoints = listOf(
                "Yumurta hücresi boşaltılmış olur ama besleyici sitoplazması korunur.",
                "Böylece yeni canlı yumurta vericisinin değil, çekirdek vericisinin özelliklerini taşır."
            ),
            analogy = "Eski çizimi tahtadan silip üzerine yeni resmi çizmeye benzer."
        ),
        buildMcTerm(
            id = "q_easy_08",
            title = "Çekirdeksiz Yumurtaya Aktarım",
            subtitle = "Transfer Adımı",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.PROCESS_SEQUENCE,
            diagramType = VisualDiagramType.NUCLEAR_TRANSFER,
            question = "Klonlama işleminde çekirdeği çıkarılmış yumurta hücresine ne aktarılır?",
            options = listOf(
                "Bir somatik hücre çekirdeği" to true,
                "Bir kemik parçası" to false,
                "Bir bakteri" to false,
                "Bir kan damlası" to false
            ),
            correctFeedback = "Harika! Çekirdeği çıkarılmış yumurtaya kopyalanacak canlının somatik hücre çekirdeği aktarılır.",
            wrongFeedback = "Çekirdeksiz yumurta hücresine klonlanacak bireyin somatik (vücut) hücre çekirdeği yerleştirilir.",
            remediationTitle = "Çekirdek Transferi",
            remediationSummary = "Çekirdeği çıkarılan yumurta hücresi alıcı görevi görür. İçine kopyalanmak istenen canlıdan alınan bir vücut hücresi çekirdeği aktarılır.",
            remediationPoints = listOf(
                "Alıcı: Çekirdeği çıkarılmış yumurta hücresi.",
                "Verici: Tam DNA taşıyan somatik hücre çekirdeği."
            ),
            analogy = "Boş kasetin içine yeni bir müzik kaydı yüklemek gibidir."
        ),
        buildMcTerm(
            id = "q_easy_09",
            title = "Taşıyıcı Annenin Görevi",
            subtitle = "C Koyunu Rolü",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.SHEEP_C_SURROGATE,
            question = "Klonlama çalışmalarında taşıyıcı anne ne işe yarar?",
            options = listOf(
                "DNA'yı üretir" to false,
                "Embriyonun gelişeceği ortamı sağlar" to true,
                "Yumurta hücresini oluşturur" to false,
                "Klonun genlerini değiştirir" to false
            ),
            correctFeedback = "Doğru! Taşıyıcı anne rahminde embriyonun beslenip doğuma kadar gelişmesini sağlar.",
            wrongFeedback = "Taşıyıcı anne DNA vermez veya gen değiştirmez; yalnızca embriyonun gelişeceği rahim ortamını sağlar.",
            remediationTitle = "Taşıyıcı Anne (C Koyunu)",
            remediationSummary = "Laboratuvarda bölünmeye başlayan embriyo, büyümesi ve doğuma ulaşması için taşıyıcı bir annenin rahmine yerleştirilir.",
            remediationPoints = listOf(
                "Çekirdek DNA'sına katkı yapmaz.",
                "Gebelik süresince besin, oksijen ve güvenli gelişim ortamı sunar."
            ),
            analogy = "Tohum başka bitkiden gelse de onu büyüten verimli toprak ve sera gibidir."
        ),
        buildMcTerm(
            id = "q_easy_10",
            title = "Klonların Özellikleri",
            subtitle = "Genetik & Çevre",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.ENVIRONMENT_PHENOTYPE,
            question = "Klonlama ile ilgili aşağıdakilerden hangisi doğrudur?",
            options = listOf(
                "Her klon tamamen aynı davranışlara sahip olur" to false,
                "Klonların genetik özellikleri benzer olabilir" to true,
                "Klonlama yalnızca bitkilerde yapılır" to false,
                "Klonlama için DNA gerekli değildir" to false
            ),
            correctFeedback = "Doğru! Klonların genetik özellikleri büyük ölçüde benzerdir; ancak davranışlar çevreden etkilenir.",
            wrongFeedback = "Klonlama hayvanlarda da yapılır ve DNA gerektirir; doğru ifade genetik özelliklerin benzer olabileceğidir.",
            remediationTitle = "Klonlarda Genetik Benzerlik",
            remediationSummary = "Klon canlılar aynı çekirdek DNA'sını paylaştıkları için genetik özellikleri çok benzerdir; fakat çevre ve yaşam deneyimleri farklı olabilir.",
            remediationPoints = listOf(
                "DNA olmadan klonlama yapılamaz.",
                "Bitki ve hayvanlarda farklı klonlama teknikleri uygulanabilir."
            ),
            analogy = "Aynı nota kağıdını çalan iki müzisyenin farklı salonlarda biraz farklı tını vermesi gibidir."
        ),
        buildMcTerm(
            id = "q_easy_11",
            title = "Doğal Klon Örneği",
            subtitle = "Tek Yumurta İkizleri",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.IDENTICAL_TWINS,
            question = "Tek yumurta ikizleri hangi açıdan doğal klonlara örnek gösterilebilir?",
            options = listOf(
                "Benzer genetik bilgi taşımaları" to true,
                "Farklı türlerden olmaları" to false,
                "Farklı kromozom sayılarına sahip olmaları" to false,
                "Birbirlerinden farklı yumurtalardan oluşmaları" to false
            ),
            correctFeedback = "Doğru! Tek yumurta ikizleri aynı zigottan bölündüğü için aynı genetik bilgiyi taşır.",
            wrongFeedback = "Tek yumurta ikizleri tek bir döllenmiş yumurtadan oluşur ve benzer genetik bilgi taşır.",
            remediationTitle = "Doğal Klonlar: Tek Yumurta İkizleri",
            remediationSummary = "Tek yumurta ikizleri, başlangıçtaki tek bir embriyonun erken dönemde ikiye ayrılmasıyla oluştuğu için genetik yapıları birbirinin kopyasıdır.",
            remediationPoints = listOf(
                "Aynı türdendirler ve kromozom sayıları eşittir.",
                "Genetik bilgi ortak olduğu için doğadaki klon örneğidirler."
            ),
            analogy = "Tek bir hamurun iki eşit parçaya bölünüp aynı tarifle pişirilmesi gibidir."
        ),
        buildMcTerm(
            id = "q_easy_12",
            title = "Kullanım Alanları",
            subtitle = "Bilim & Biyoteknoloji",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.THERAPEUTIC_VS_REPRODUCTIVE,
            question = "Klonlama işlemi aşağıdaki alanlardan hangisinde kullanılabilir?",
            options = listOf(
                "Bilimsel araştırmalar" to true,
                "Yalnızca ulaşım" to false,
                "Yalnızca inşaat" to false,
                "Yalnızca meteoroloji" to false
            ),
            correctFeedback = "Doğru! Klonlama tıp, genetik ve biyoloji alanındaki bilimsel araştırmalarda kullanılır.",
            wrongFeedback = "Klonlama biyolojik bir teknik olup ulaşım ya da inşaat değil, bilimsel araştırmalarda kullanılır.",
            remediationTitle = "Klonlamanın Kullanım Alanı",
            remediationSummary = "Klonlama; hastalıkların incelenmesi, hücre yenilenmesi ve genetik çalışmalar gibi bilimsel araştırmalarda önemli bir araçtır.",
            remediationPoints = listOf(
                "Tıp ve biyoteknoloji araştırmalarında yararlanılır.",
                "Hücrelerin nasıl geliştiğini anlamaya yardımcı olur."
            ),
            analogy = "Bir mekanizmayı anlamak için laboratuvarda kontrollü modeller üretmek gibidir."
        ),
        buildMcTerm(
            id = "q_easy_13",
            title = "Terapötik Klonlama",
            subtitle = "Tedavi Araştırmaları",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.THERAPEUTIC_VS_REPRODUCTIVE,
            question = "Terapötik klonlamanın temel amacı nedir?",
            options = listOf(
                "Yeni bir birey doğurmak" to false,
                "Hücre ve doku araştırmaları için hücre elde etmek" to true,
                "Canlıların rengini değiştirmek" to false,
                "Canlıların yaşını artırmak" to false
            ),
            correctFeedback = "Harika! Terapötik (tedavi amaçlı) klonlamada hedef yeni bir birey değil, araştırma ve doku hücreleri üretmektir.",
            wrongFeedback = "Yeni bir birey doğurtmak üreme amaçlı klonlamadır; terapötik klonlama hücre ve doku elde etmeyi hedefler.",
            remediationTitle = "Terapötik (Tedavi Amaçlı) Klonlama",
            remediationSummary = "Terapötik klonlamada embriyo taşıyıcı anneye verilmez; laboratuvarda kök hücre ve doku araştırmaları için hücreler elde edilir.",
            remediationPoints = listOf(
                "Amaç doğurtmak değil, hücre ve doku üretmektir.",
                "Hasarlı dokuların onarımı üzerine araştırmalara zemin hazırlar."
            ),
            analogy = "Yeni bir araç üretmek yerine bozulan parça için yedek parça (doku) geliştirmeye benzer."
        ),
        buildMcTerm(
            id = "q_easy_14",
            title = "Üreme Amaçlı Klonlama",
            subtitle = "Klonlama Türleri",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.SHEEP_C_SURROGATE,
            question = "Üreme amaçlı klonlamanın hedefi nedir?",
            options = listOf(
                "Yeni bir birey oluşturmak" to true,
                "Sadece DNA'yı incelemek" to false,
                "Hücreleri dondurmak" to false,
                "Hastalıkları doğrudan tedavi etmek" to false
            ),
            correctFeedback = "Doğru! Üreme amaçlı klonlamada embriyo taşıyıcı anneye aktarılır ve yeni bir birey doğması hedeflenir.",
            wrongFeedback = "Dolly deneyinde olduğu gibi üreme amaçlı klonlamanın temel hedefi yeni bir canlı birey oluşturmaktır.",
            remediationTitle = "Üreme Amaçlı Klonlama",
            remediationSummary = "Üreme amaçlı klonlamada oluşturulan embriyo taşıyıcı anne rahmine yerleştirilir ve genetik olarak benzer yeni bir bireyin dünyaya gelmesi amaçlanır.",
            remediationPoints = listOf(
                "Sonuçta canlı bir organizma (örneğin klon kuzu) doğar.",
                "Taşıyıcı anne aşamasını içerir."
            ),
            analogy = "Bir bitkinin dalından yeni bir saksıda bağımsız bir ağaç yetiştirmek gibidir."
        ),
        buildMcTerm(
            id = "q_easy_15",
            title = "DNA'nın Görevi",
            subtitle = "Temel Genetik",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.DNA_NUCLEUS,
            question = "DNA'nın temel görevi nedir?",
            options = listOf(
                "Kalıtsal bilgiyi taşımak" to true,
                "Vücut sıcaklığını ölçmek" to false,
                "Besinleri sindirmek" to false,
                "Oksijen taşımak" to false
            ),
            correctFeedback = "Doğru! DNA canlının tüm kalıtsal bilgisini taşır ve nesilden nesile aktarır.",
            wrongFeedback = "Sindirim enzimlerle, oksijen taşıma ise hemoglobinle olur; DNA'nın görevi kalıtsal bilgiyi taşımaktır.",
            remediationTitle = "DNA Ne İş Yapar?",
            remediationSummary = "DNA, hücredeki protein sentezini ve canlıya özgü kalıtsal özellikleri şifreleyen ana genetik moleküldür.",
            remediationPoints = listOf(
                "Göz renginden organ yapısına kadar pek çok bilginin kodunu taşır.",
                "Hücre bölünürken yeni hücrelere aktarılır."
            ),
            analogy = "Canlının tüm yapı planını içinde barındıran ana yazılım kodudur."
        ),
        buildMcTerm(
            id = "q_easy_16",
            title = "Embriyo Tanımı",
            subtitle = "Gelişim Biyolojisi",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.EMBRYO_DIVISION,
            question = "Embriyo nedir?",
            options = listOf(
                "Gelişimin erken dönemindeki canlı" to true,
                "Yetişkin bir hayvan" to false,
                "Bir çeşit bakteri" to false,
                "Bir organ" to false
            ),
            correctFeedback = "Doğru! Embriyo, bir canlının gelişim sürecindeki en erken dönemidir.",
            wrongFeedback = "Embriyo bir bakteri ya da yetişkin canlı değil, gelişimin erken dönemindeki canlıdır.",
            remediationTitle = "Embriyo Evresi",
            remediationSummary = "Döllenme ya da çekirdek transferi sonrasında ilk hücre bölünmeleriyle oluşan erken dönem gelişim aşamasına embriyo denir.",
            remediationPoints = listOf(
                "Tek hücreden çok hücreli yapıya doğru hızla bölünür.",
                "Taşıyıcı anne rahmine bu dönemde aktarılır."
            ),
            analogy = "Büyük bir ağacın ilk filiz vermeye başladığı başlangıç evresi gibidir."
        ),
        buildMcTerm(
            id = "q_easy_17",
            title = "Hücre Bölünmesi",
            subtitle = "Büyüme ve Gelişme",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.PROCESS_SEQUENCE,
            diagramType = VisualDiagramType.EMBRYO_DIVISION,
            question = "Hücre bölünmesi canlılarda hangi süreç için gereklidir?",
            options = listOf(
                "Büyüme ve gelişme" to true,
                "Sadece ses üretme" to false,
                "Işık yayma" to false,
                "Yer çekimini değiştirme" to false
            ),
            correctFeedback = "Doğru! Tek hücreli embriyonun çok hücreli canlıya dönüşmesi hücre bölünmeleri sayesinde olur.",
            wrongFeedback = "Hücre bölünmesi canlılarda büyüme, gelişme ve doku yenilenmesi için gereklidir.",
            remediationTitle = "Hücre Bölünmesinin Önemi",
            remediationSummary = "Klonlanan tek bir hücre ancak ardışık mitoz bölünmeler geçirerek embriyoyu, ardından organları ve yeni bir canlıyı oluşturabilir.",
            remediationPoints = listOf(
                "Bölünme olmadan embriyo büyüyemez.",
                "Canlılarda büyüme ve gelişmenin temelidir."
            ),
            analogy = "Tek bir tuğlanın çoğalarak koca bir duvar örmesine benzer."
        ),
        buildMcTerm(
            id = "q_easy_18",
            title = "Yanlış İfadeyi Bul",
            subtitle = "Klonlama Gerçekleri",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.SCENARIO_TROUBLESHOOT,
            diagramType = VisualDiagramType.IDENTICAL_TWINS,
            question = "Klonlama ile ilgili aşağıdakilerden hangisi yanlıştır?",
            options = listOf(
                "Bilimsel araştırmalarda kullanılabilir" to false,
                "Genetik benzerlik sağlayabilir" to false,
                "Her zaman doğal yolla gerçekleşir" to true,
                "Farklı canlı türlerinde araştırılmıştır" to false
            ),
            correctFeedback = "Doğru tespit! Somatik hücre çekirdeği transferi gibi klonlama yöntemleri laboratuvarda yapay olarak da uygulanır.",
            wrongFeedback = "Dikkat! Soru 'hangisi yanlıştır' diye soruyor. Klonlama her zaman doğal yolla gerçekleşmez; laboratuvarda da yapılır.",
            remediationTitle = "Doğal ve Yapay Klonlama",
            remediationSummary = "Tek yumurta ikizleri doğal klon örneğiyken, koyun Dolly gibi örnekler laboratuvar ortamında bilim insanları tarafından gerçekleştirilmiştir.",
            remediationPoints = listOf(
                "Bilimsel araştırmalarda kullanılır ve genetik benzerlik sağlar.",
                "Her zaman doğal yolla gerçekleştiği iddiası yanlıştır."
            ),
            analogy = "Doğa bazen kendiliğinden ikiz üretir, laboratuvarda ise insanlar kontrollü şekilde aynı süreci taklit eder."
        ),
        buildMcTerm(
            id = "q_easy_19",
            title = "Yumurta Hücresi Kaynağı",
            subtitle = "Tür Uyumu",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.SHEEP_A_OOCYTE,
            question = "Klonlama çalışmalarında kullanılan yumurta hücresi hangi canlıya ait olabilir?",
            options = listOf(
                "Klonlanacak türle aynı türe ait bir canlıya" to true,
                "Yalnızca bitkilere" to false,
                "Yalnızca bakterilere" to false,
                "Her zaman insana" to false
            ),
            correctFeedback = "Doğru! Koyun klonlarken aynı türden (bir dişi koyundan) alınan yumurta hücresi kullanılır.",
            wrongFeedback = "Çekirdek ile yumurta sitoplazmasının uyumlu çalışabilmesi için yumurta hücresi klonlanacak türle aynı türden olmalıdır.",
            remediationTitle = "Türler Arası Uyum",
            remediationSummary = "Aktarılan çekirdeğin sorunsuz çalışabilmesi için alıcı yumurta hücresi genellikle klonlanacak canlıyla aynı türden seçilir.",
            remediationPoints = listOf(
                "Koyun klonlamak için A koyunu da bir koyundur.",
                "Sitoplazma ve organel uyumu gelişim için şarttır."
            ),
            analogy = "Aynı marka cihazın yedek bataryasını kullanmak gibi; sistem parçaları birbirine uymalıdır."
        ),
        buildMcTerm(
            id = "q_easy_20",
            title = "Etik Tartışmalar",
            subtitle = "Bilim ve Toplum",
            difficulty = QuestionDifficulty.EASY,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.ETHICS_CONSERVATION,
            question = "Klonlama konusunda etik tartışmaların yapılmasının temel nedeni nedir?",
            options = listOf(
                "Bilimsel ve toplumsal sonuçlarının bulunması" to true,
                "DNA'nın renksiz olması" to false,
                "Hücrelerin mikroskopta görülmesi" to false,
                "Canlıların suya ihtiyaç duyması" to false
            ),
            correctFeedback = "Doğru! Klonlama teknolojisi sağlık, canlı hakları ve toplum düzeni üzerinde önemli sonuçlar doğurabileceği için etik açıdan tartışılır.",
            wrongFeedback = "Etik tartışmalar hücrelerin görünümüyle değil, bilimsel ve toplumsal etkileriyle ilgilidir.",
            remediationTitle = "Klonlama ve Bilim Etiği",
            remediationSummary = "Klonlama çalışmaları biyolojik çeşitlilik, hayvan refahı ve insan hakları gibi konularda önemli toplumsal ve bilimsel sonuçlar doğurur.",
            remediationPoints = listOf(
                "Düşük başarı oranları ve sağlık sorunları etik soruları gündeme getirir.",
                "Bilimsel ilerleme toplum kurallarıyla birlikte değerlendirilir."
            ),
            analogy = "Güçlü bir teknolojinin nasıl ve hangi sınırlar içinde kullanılacağına karar vermek gibidir."
        )
    )

    val mediumQuestions: List<BiologyTerm> = listOf(
        buildMcTerm(
            id = "q_med_21",
            title = "SCNT Çekirdek Kaynağı",
            subtitle = "Çekirdek Transferi",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.SOMATIC_VS_GERM,
            question = "Somatik hücre çekirdeği transferinde çekirdek hangi kaynaktan alınır?",
            options = listOf(
                "Yumurta hücresinden" to false,
                "Vücut hücresinden" to true,
                "Sperm hücresinden" to false,
                "Bakteri hücresinden" to false
            ),
            correctFeedback = "Doğru! Adından da anlaşılacağı gibi somatik (vücut) hücresinden alınır.",
            wrongFeedback = "Somatik hücre demek vücut hücresi demektir; üreme hücreleri bu rolü üstlenmez.",
            remediationTitle = "Somatik Çekirdek Vericisi",
            remediationSummary = "Klonlanmak istenen canlının vücut hücresinden (2n) alınan çekirdek, tam genetik seti taşıdığı için çekirdek kaynağı olur.",
            remediationPoints = listOf(
                "Yumurtanın kendi çekirdeği ise çıkarılıp atılır.",
                "Sperm hücresi sürece katılmaz."
            ),
            analogy = "Mevcut canlının vücudundaki tam DNA dosyasını kopyalamak gibidir."
        ),
        buildMcTerm(
            id = "q_med_22",
            title = "Aktarılan Çekirdeğin İşlevi",
            subtitle = "Kalıtsal Yönetim",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.PROCESS_SEQUENCE,
            diagramType = VisualDiagramType.NUCLEAR_TRANSFER,
            question = "Çekirdeği çıkarılmış yumurta hücresine aktarılan somatik hücre çekirdeğinin temel işlevi nedir?",
            options = listOf(
                "Hücreye kalıtsal çekirdek bilgisini sağlamak" to true,
                "Hücreyi beslemek" to false,
                "Hücreyi oksijensiz bırakmak" to false,
                "Hücre zarını parçalamak" to false
            ),
            correctFeedback = "Doğru! Aktarılan somatik çekirdek, yeni embriyonun tüm kalıtsal yönetim merkezini oluşturur.",
            wrongFeedback = "Beslemeyi sitoplazma sağlar; aktarılan çekirdeğin görevi hücreye kalıtsal çekirdek bilgisini vermektir.",
            remediationTitle = "Yeni Yönetim Merkezi",
            remediationSummary = "Yumurta kendi çekirdeğini kaybettikten sonra yeni bir genetik komuta merkezine ihtiyaç duyar. Bunu aktarılan vücut hücresi çekirdeği sağlar.",
            remediationPoints = listOf(
                "Sitoplazma besin ve organel desteği verir.",
                "Çekirdek ise kalıtsal bilgiyi (DNA) yönetir."
            ),
            analogy = "Fabrikanın (yumurtanın) içine yeni yönetim kurulunu (çekirdeği) yerleştirmek gibidir."
        ),
        buildMcTerm(
            id = "q_med_23",
            title = "Gelişimi Başlatma",
            subtitle = "Aktivasyon Adımı",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.PROCESS_SEQUENCE,
            diagramType = VisualDiagramType.ELECTROFUSION_ACTIVATION,
            question = "Somatik hücre çekirdeği transferinde yeniden oluşturulan hücrenin gelişimini başlatmak için bazı yöntemlerde hangi işlem uygulanır?",
            options = listOf(
                "Hücreyi kurutma" to false,
                "Elektriksel uyarı veya kimyasal aktivasyon" to true,
                "Hücreyi dondurup parçalama" to false,
                "DNA'yı tamamen çıkarma" to false
            ),
            correctFeedback = "Mükemmel! Elektrik uyarısı ve kimyasal aktivasyon, sperm olmadan bölünme sürecini tetikler.",
            wrongFeedback = "Hücreyi kurutmak ya da parçalamak canlılığı bitirir; bölünmeyi başlatmak için elektriksel uyarı veya kimyasal aktivasyon gerekir.",
            remediationTitle = "Elektrik Uyarısı ve Aktivasyon",
            remediationSummary = "Doğal üremede yumurtayı uyandıran sinyal spermden gelir. Klonlamada sperm olmadığı için hafif elektrik uyarısı veya kimyasal aktivasyon uygulanır.",
            remediationPoints = listOf(
                "Zarların kaynaşmasını ve ilk bölünmenin başlamasını sağlar.",
                "Hücre bu uyarıyla embriyo gelişimine geçer."
            ),
            analogy = "Kontak anahtarını çevirip motorun ilk kıvılcımını vermek gibidir."
        ),
        buildMcTerm(
            id = "q_med_24",
            title = "Çekirdek DNA'sı Kime Benzer?",
            subtitle = "Genetik Köken",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.GENETIC_INHERITANCE,
            question = "Klonlanan canlının çekirdek DNA'sı hangi canlıya büyük ölçüde benzer?",
            options = listOf(
                "Çekirdek donörüne" to true,
                "Taşıyıcı anneye" to false,
                "Her zaman yumurta donörüne" to false,
                "Besin kaynağına" to false
            ),
            correctFeedback = "Doğru! Çekirdek DNA'sını veren canlı hangisiyse, klonun çekirdek DNA'sı da ona benzer.",
            wrongFeedback = "Yumurtanın kendi çekirdeği çıkarılmıştır, taşıyıcı anne de sadece rahim sağlar; çekirdek DNA'sı çekirdek donörüne benzer.",
            remediationTitle = "Çekirdek DNA'sının Sahibi",
            remediationSummary = "Klonlamada B koyunundan alınan vücut hücresi çekirdeği embriyonun çekirdeğini oluşturduğu için klon canlı çekirdek DNA'sı bakımından B'ye benzer.",
            remediationPoints = listOf(
                "A koyunu çekirdeği çıkarıldığı için çekirdek DNA'sı vermez.",
                "C koyunu yalnızca gebeliği taşır."
            ),
            analogy = "Hangi ustanın projesi kullanıldıysa bina o projeye göre yükselir."
        ),
        buildMcTerm(
            id = "q_med_25",
            title = "Görünüş Farklılıkları",
            subtitle = "Fenotip & Çevre",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.SCENARIO_TROUBLESHOOT,
            diagramType = VisualDiagramType.ENVIRONMENT_PHENOTYPE,
            question = "Klonlanan canlının fiziksel görünüşünün çekirdek donörüyle tamamen aynı olmamasının olası nedeni nedir?",
            options = listOf(
                "Çevresel koşullar ve genlerin çalışma biçimi" to true,
                "DNA'nın kalıtsal bilgi taşımaması" to false,
                "Hücrelerin çekirdeksiz olması" to false,
                "Kromozomların canlılarda bulunmaması" to false
            ),
            correctFeedback = "Doğru! Beslenme, sıcaklık, rahim koşulları ve genlerin aktifleşme biçimi dış görünüşte küçük farklar yaratabilir.",
            wrongFeedback = "Genetik benzerlik çok yüksek olsa da çevre koşulları ve genlerin çalışma biçimi nedeniyle görünüş birebir aynı olmayabilir.",
            remediationTitle = "Genetik ve Çevre Etkisi",
            remediationSummary = "Aynı DNA'ya sahip canlılarda bile beslenme, iklim, gelişim ortamı ve genlerin çalışma düzeyi fiziksel özellikleri etkileyebilir.",
            remediationPoints = listOf(
                "Klonlarda kürk deseni veya kilo gibi özellikler hafifçe değişebilir.",
                "Tek yumurta ikizlerinde de zamanla küçük farklar görülebilir."
            ),
            analogy = "Aynı tohumdan çıkan iki fidanın güneş ve suya bağlı olarak farklı boyda büyümesi gibidir."
        ),
        buildMcTerm(
            id = "q_med_26",
            title = "Mitokondriyal DNA Kaynağı",
            subtitle = "Sitoplazma Mirası",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.MITOCHONDRIAL_DNA,
            question = "Somatik hücre çekirdeği transferiyle klonlamada mitokondriyal DNA çoğunlukla hangi kaynaktan gelir?",
            options = listOf(
                "Çekirdek donörünün hücresinden" to false,
                "Çekirdeği çıkarılmış yumurta hücresinden" to true,
                "Taşıyıcı annenin kanından" to false,
                "Sperm hücresinden" to false
            ),
            correctFeedback = "Çok iyi! Mitokondriler sitoplazmada bulunduğu için mitokondriyal DNA çoğunlukla alıcı yumurta hücresinden gelir.",
            wrongFeedback = "Yumurtanın çekirdeği çıkarılır ama sitoplazması korunur; mitokondriler sitoplazmada yer alır!",
            remediationTitle = "Mitokondriyal DNA Nereden Gelir?",
            remediationSummary = "Yumurta hücresi çekirdeği çıkarılsa bile çok sayıda mitokondri içeren zengin sitoplazması korunur. Bu nedenle mitokondriyal DNA ağırlıklı olarak A koyunundan gelir.",
            remediationPoints = listOf(
                "Çekirdek DNA'sı B koyunundan, mitokondriyal DNA çoğunlukla A koyunundan gelir.",
                "Bu durum gerçek hayatta %100 yerine en fazla %99'luk benzerlik oluşmasının bilimsel nedenlerinden biridir."
            ),
            analogy = "Bilgisayarın işlemcisi B'den, güç üniteleri (mitokondriler) ise A'dan gelir."
        ),
        buildMcTerm(
            id = "q_med_27",
            title = "Üreme vs Terapötik Farkı",
            subtitle = "Amaç Karşılaştırması",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.THERAPEUTIC_VS_REPRODUCTIVE,
            question = "Üreme amaçlı klonlama ile terapötik klonlama arasındaki temel fark nedir?",
            options = listOf(
                "Kullanılan bütün hücrelerin farklı olması" to false,
                "Birinin yeni birey oluşturmayı, diğerinin hücre ve doku elde etmeyi hedeflemesi" to true,
                "Birinin DNA kullanmaması" to false,
                "Birinin yalnızca bitkilerde yapılması" to false
            ),
            correctFeedback = "Doğru! Başlangıç teknikleri benzer olsa da hedefleri farklıdır: biri birey doğurtur, diğeri doku/hücre üretir.",
            wrongFeedback = "İkisinde de DNA kullanılır; temel fark hedefledikleri sonuçtur (yeni birey vs hücre ve doku).",
            remediationTitle = "İki Klonlama Amacı",
            remediationSummary = "Üreme amaçlı klonlamada embriyo taşıyıcı anneye aktarılıp yeni bir canlı elde edilir; terapötik klonlamada ise tedavi/araştırma için kök hücreler alınır.",
            remediationPoints = listOf(
                "Üreme amaçlı: Taşıyıcı anne ile doğum hedeflenir.",
                "Terapötik: Hücre ve doku araştırmaları hedeflenir."
            ),
            analogy = "Aynı temel mutfak malzemeleriyle birinde bütün bir pasta, diğerinde özel dolgu kreması hazırlamaya benzer."
        ),
        buildMcTerm(
            id = "q_med_28",
            title = "Hastalık Dayanıklılığı",
            subtitle = "Genetik ve Çevre",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.SCENARIO_TROUBLESHOOT,
            diagramType = VisualDiagramType.ENVIRONMENT_PHENOTYPE,
            question = "Klonlama sonucunda elde edilen canlıların hastalıklara karşı tamamen aynı dayanıklılığa sahip olacağı söylenebilir mi?",
            options = listOf(
                "Evet, her zaman" to false,
                "Hayır, genetik ve çevresel etkenler farklı sonuçlar doğurabilir" to true,
                "Evet, çünkü çevre etkisizdir" to false,
                "Hayır, çünkü klonların DNA'sı bulunmaz" to false
            ),
            correctFeedback = "Doğru! Beslenme, geçirilen enfeksiyonlar ve çevresel etkenler bağışıklık yanıtını değiştirebilir.",
            wrongFeedback = "Çevre, bağışıklık gelişimi ve epigenetik etkenler nedeniyle her klon hastalıklara birebir aynı direnci göstermeyebilir.",
            remediationTitle = "Klonlarda Sağlık ve Bağışıklık",
            remediationSummary = "Genetik yapı benzer olsa bile bakım şartları, stres, beslenme ve aşılanma gibi çevresel faktörler hastalıklara karşı direnci farklılaştırır.",
            remediationPoints = listOf(
                "Çevre etkisiz değildir; bağışıklık sistemini şekillendirir.",
                "Klonların elbette DNA'sı vardır, ancak çevreyle etkileşimi farklıdır."
            ),
            analogy = "Aynı model iki telefonun kullanım şartlarına göre farklı pil ömrü göstermesi gibidir."
        ),
        buildMcTerm(
            id = "q_med_29",
            title = "Transfer Öncesi Gelişim",
            subtitle = "Embriyo Hazırlığı",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.PROCESS_SEQUENCE,
            diagramType = VisualDiagramType.EMBRYO_DIVISION,
            question = "Klonlama sürecinde embriyonun taşıyıcı anneye aktarılmasından önce hangi gelişim gerçekleşmelidir?",
            options = listOf(
                "Hücre bölünmeleriyle uygun embriyo aşamasına ulaşması" to true,
                "Yetişkin hâle gelmesi" to false,
                "Organlarının tamamının oluşması" to false,
                "Doğum yapabilecek duruma gelmesi" to false
            ),
            correctFeedback = "Doğru! Hücre laboratuvarda birkaç gün bölünerek uygun embriyo aşamasına ulaştıktan sonra rahme aktarılır.",
            wrongFeedback = "Organlar ve yetişkinlik rahimde gelişir; taşıyıcı anneye aktarım öncesi hücre bölünmeleriyle uygun embriyo aşamasına ulaşması gerekir.",
            remediationTitle = "Taşıyıcıya Aktarım Zamanı",
            remediationSummary = "Kaynaşma sonrası embriyo birkaç gün laboratuvar ortamında bölünerek çok hücreli uygun embriyo aşamasına gelir, ardından taşıyıcıya aktarılır.",
            remediationPoints = listOf(
                "Önce 2, 4, 8 hücreli aşamalar ve erken embriyo oluşur.",
                "Sonra taşıyıcı annenin rahmine yerleştirilir."
            ),
            analogy = "Fideyi bahçeye dikmeden önce küçük saksıda ilk köklerini vermesini beklemek gibidir."
        ),
        buildMcTerm(
            id = "q_med_30",
            title = "Dolly'nin Bilimsel Önemi",
            subtitle = "Bilim Tarihi",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.DOLLY_MAMMARY,
            question = "Dolly'nin klonlanması bilim dünyası açısından neden önemli kabul edilmiştir?",
            options = listOf(
                "Bir memelinin yetişkin vücut hücresi çekirdeği kullanılarak klonlanabileceğini göstermesi" to true,
                "DNA'nın ilk kez keşfedilmesi" to false,
                "İlk bakterinin üretilmesi" to false,
                "İlk yumurta hücresinin bulunması" to false
            ),
            correctFeedback = "Doğru! Dolly, özelleşmiş yetişkin bir vücut hücresinin sıfırlanıp tam bir memeli oluşturabileceğini kanıtladı.",
            wrongFeedback = "DNA çok daha önce biliniyordu; Dolly'nin önemi yetişkin bir memeli vücut hücresinden klon üretilebilmesini kanıtlamasıdır.",
            remediationTitle = "Dolly Neden Çığır Açtı?",
            remediationSummary = "Bilim insanları uzun süre yetişkin vücut hücrelerinin artık sıfırlanamayacağını düşünüyordu. Dolly bunun mümkün olduğunu gösterdi.",
            remediationPoints = listOf(
                "Yetişkin bir meme bezi hücresinin çekirdeği embriyonik programa geri döndürüldü.",
                "Hücre biyolojisi ve kök hücre araştırmalarına yeni bir kapı açtı."
            ),
            analogy = "Artık sadece tek iş için ayarlanmış bir bilgisayarı fabrika ayarlarına döndürüp yeniden kurmaya benzer."
        ),
        buildMcTerm(
            id = "q_med_31",
            title = "Enükleasyon Terimi",
            subtitle = "Laboratuvar Terimi",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.ENUCLEATION,
            question = "Klonlama sırasında yumurta hücresinin çekirdeğinin çıkarılması işlemi hangi terimle ifade edilir?",
            options = listOf(
                "Döllenme" to false,
                "Enükleasyon" to true,
                "Fotosentez" to false,
                "Fermantasyon" to false
            ),
            correctFeedback = "Tebrikler! Çekirdek çıkarma işlemine enükleasyon denir.",
            wrongFeedback = "Fotosentez ve fermantasyon enerji olaylarıdır; yumurta çekirdeğinin çıkarılmasına enükleasyon denir.",
            remediationTitle = "Enükleasyon",
            remediationSummary = "Latince 'çekirdekten arındırma' anlamına gelen enükleasyon, alıcı yumurta hücresinin kendi çekirdeğinin mikropipetle çıkarılmasıdır.",
            remediationPoints = listOf(
                "Yumurtanın kendi genetik yükünü temizler.",
                "Sitoplazma sağlam bırakılır."
            ),
            analogy = "Kirazın sadece çekirdeğini meyveyi ezmeden çıkarmaya benzer."
        ),
        buildMcTerm(
            id = "q_med_32",
            title = "Embriyonik Kök Hücreler",
            subtitle = "Hücre Dönüşümü",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.THERAPEUTIC_VS_REPRODUCTIVE,
            question = "Klonlama çalışmalarında kullanılan embriyonik kök hücrelerin önemli özelliği nedir?",
            options = listOf(
                "Farklı hücre türlerine dönüşebilme potansiyelleri" to true,
                "Yalnızca kan hücresine dönüşmeleri" to false,
                "DNA taşımamaları" to false,
                "Hücre bölünmesi yapamamaları" to false
            ),
            correctFeedback = "Doğru! Embriyonik kök hücreler sinir, kas veya kalp gibi pek çok farklı hücre türüne dönüşebilir.",
            wrongFeedback = "Embriyonik kök hücrelerin en büyük değeri hızla bölünebilmeleri ve farklı hücre türlerine dönüşebilmeleridir.",
            remediationTitle = "Embriyonik Kök Hücre Gücü",
            remediationSummary = "Erken embriyodan elde edilen kök hücreler henüz tek bir göreve özelleşmemiştir; uygun koşullarda vücuttaki pek çok doku hücresine dönüşebilir.",
            remediationPoints = listOf(
                "Hem bölünerek çoğalabilir hem farklılaşabilirler.",
                "Terapötik klonlama araştırmalarının odağındadırlar."
            ),
            analogy = "Henüz şekil verilmemiş oyun hamuru gibi istenen organ hücresine dönüşebilme potansiyeli taşır."
        ),
        buildMcTerm(
            id = "q_med_33",
            title = "Klonlama vs Genetik Mühendisliği",
            subtitle = "Kavram Ayrımı",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.CLONING_VS_ENGINEERING,
            question = "Klonlama ile genetik mühendisliği arasındaki temel fark nedir?",
            options = listOf(
                "Klonlama genetik kopya oluşturmayı, genetik mühendisliği DNA üzerinde değişiklik yapmayı hedefleyebilir" to true,
                "İkisi de her zaman aynı işlemdir" to false,
                "Genetik mühendisliği DNA kullanmaz" to false,
                "Klonlama yalnızca bitki yetiştirmektir" to false
            ),
            correctFeedback = "Doğru! Klonlama mevcut genetik yapıyı kopyalarken, genetik mühendisliği gen ekleyip çıkararak DNA'yı değiştirir.",
            wrongFeedback = "Klonlama var olan DNA'nın kopyasını çıkarır; genetik mühendisliği ise DNA dizilimi üzerinde değişiklik yapabilir.",
            remediationTitle = "Kopyalama mı, Değiştirme mi?",
            remediationSummary = "Klonlama bir canlının genetik bilgisini değiştirmeden kopyasını üretir. Genetik mühendisliği ise gen aktarımı veya gen düzenleme ile DNA'yı değiştirir.",
            remediationPoints = listOf(
                "Klonlama = Mevcut DNA'yı kopyalama.",
                "Genetik Mühendisliği = DNA'da yeni özellikler oluşturma/değiştirme."
            ),
            analogy = "Bir kitabı aynen çoğaltmak klonlama, kitabın bazı cümlelerini yeniden yazmak genetik mühendisliğidir."
        ),
        buildMcTerm(
            id = "q_med_34",
            title = "Davranış Farklılıkları",
            subtitle = "Çevre ve Öğrenme",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.SCENARIO_TROUBLESHOOT,
            diagramType = VisualDiagramType.ENVIRONMENT_PHENOTYPE,
            question = "Bir klonun davranışlarının çekirdek donöründen farklı olabilmesinin nedeni nedir?",
            options = listOf(
                "Öğrenme, çevre ve yaşam deneyimlerinin farklı olması" to true,
                "Klonların hücrelerinin bulunmaması" to false,
                "DNA'nın her gün tamamen değişmesi" to false,
                "Kromozomların yalnızca davranışları belirlemesi" to false
            ),
            correctFeedback = "Doğru! Davranışlar sadece genlerle değil, büyütüldüğü ortam, öğrenme ve deneyimlerle şekillenir.",
            wrongFeedback = "DNA her gün değişmez; davranışların farklılaşması öğrenme, çevre ve yaşam deneyimlerinin sonucudur.",
            remediationTitle = "Klonların Kişiliği ve Davranışları",
            remediationSummary = "Klon canlı, çekirdek donörüyle aynı zamanda ve aynı yerde yaşamaz. Farklı deneyimler, farklı davranışlar doğurur.",
            remediationPoints = listOf(
                "Genler temel eğilimleri verse de öğrenme ve çevre belirleyicidir.",
                "Anılar ve tecrübeler DNA ile kopyalanmaz."
            ),
            analogy = "İki özdeş piyanonun farklı öğretmenlerle farklı ezgiler öğrenen öğrencilere verilmesi gibidir."
        ),
        buildMcTerm(
            id = "q_med_35",
            title = "Düşük Başarı Oranı",
            subtitle = "Biyolojik Zorluklar",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.SCENARIO_TROUBLESHOOT,
            diagramType = VisualDiagramType.EMBRYO_DIVISION,
            question = "Klonlama yöntemlerinin başarı oranlarının düşük olabilmesinin nedenlerinden biri nedir?",
            options = listOf(
                "Embriyonik gelişimde hatalar oluşabilmesi" to true,
                "DNA'nın suda çözünmesi" to false,
                "Bütün hücrelerin aynı büyüklükte olması" to false,
                "Hücrelerin enerji kullanmaması" to false
            ),
            correctFeedback = "Doğru! Yetişkin çekirdeğin sıfırlanması ve erken embriyonik bölünmelerde sık sık gelişim hataları oluşabilir.",
            wrongFeedback = "Klonlamada başarı oranını düşüren ana sebep, çekirdek uyumu ve embriyonik gelişimde hatalar meydana gelebilmesidir.",
            remediationTitle = "Neden Her Deneme Başarılı Olmaz?",
            remediationSummary = "Dolly deneyinde dahi yüzlerce denemeden yalnızca biri sağlıklı doğuma ulaşabilmiştir; çünkü embriyo gelişimi çok hassastır.",
            remediationPoints = listOf(
                "Çekirdek sıfırlanırken veya hücreler bölünürken aksaklıklar çıkabilir.",
                "Bu yüzden hiçbir klonlama %100 başarı garantisi taşımaz."
            ),
            analogy = "Çok hassas bir saati yüzlerce küçük dişliyle hatasız kurmaya benzer; küçük bir aksaklık sistemi durdurabilir."
        ),
        buildMcTerm(
            id = "q_med_36",
            title = "Genetik Çeşitlilik Etkisi",
            subtitle = "Ekoloji & Genetik",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.GENETIC_DIVERSITY_RISK,
            question = "Klonlama ile genetik çeşitlilik arasındaki ilişki için hangisi doğrudur?",
            options = listOf(
                "Klonlama tek başına genetik çeşitliliği artırmaz" to true,
                "Klonlama her zaman yeni mutasyon oluşturur" to false,
                "Klonlama bütün canlıların DNA'sını değiştirir" to false,
                "Klonlama mayoz bölünmeyi zorunlu kılar" to false
            ),
            correctFeedback = "Doğru! Klonlama var olan genetik yapıyı kopyaladığı için yeni çeşitlilik üretmez.",
            wrongFeedback = "Genetik çeşitlilik mayoz ve döllenmeyle artar; klonlama ise aynı genetik bilgiyi çoğalttığı için çeşitliliği artırmaz.",
            remediationTitle = "Klonlama ve Genetik Çeşitlilik",
            remediationSummary = "Eşeyli üreme anne ve babadan farklı gen kombinasyonları oluşturur. Klonlama ise tek kaynaktan kopya ürettiği için çeşitliliği artırmaz.",
            remediationPoints = listOf(
                "Aynı özellikte çok sayıda birey üretilir.",
                "Mayoz bölünme olmadan vücut hücresiyle gerçekleşir."
            ),
            analogy = "Aynı kitaptan 100 tane basmak kütüphanedeki farklı kitap çeşidini artırmaz."
        ),
        buildMcTerm(
            id = "q_med_37",
            title = "Yumurta Donörü DNA Farkı",
            subtitle = "A Koyunu Rolü",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.ENUCLEATION,
            question = "Bir klonun çekirdek DNA'sı ile yumurta donörünün çekirdek DNA'sı neden aynı değildir?",
            options = listOf(
                "Yumurta donörünün çekirdeği işlem sırasında çıkarılmıştır" to true,
                "Yumurta hücresi DNA taşımaz" to false,
                "Yumurta hücresi canlı değildir" to false,
                "Çekirdek DNA'sı yalnızca taşıyıcı anneden gelir" to false
            ),
            correctFeedback = "Doğru! A koyununun kendi çekirdeği çıkarıldığı için klon yavrunun çekirdeğinde A koyununa ait DNA kalmaz.",
            wrongFeedback = "Normal yumurta canlıdır ve DNA taşır; ancak klonlama işleminde yumurta donörünün çekirdeği çıkarılır.",
            remediationTitle = "Neden Yumurta Vericisine Benzemez?",
            remediationSummary = "İşlem başında yumurta vericisi olan A koyununun kendi çekirdeği mikropipetle çıkarılır. Yerine B koyununun çekirdeği konur.",
            remediationPoints = listOf(
                "Yumurtanın normalde yarı (n) kromozomlu çekirdeği vardır ama o çıkarılır.",
                "Yeni bireyin çekirdek DNA'sı B koyunundan gelir."
            ),
            analogy = "Başkasından aldığınız boş zarfın içine kendi mektubunuzu koyarsanız, mektup size ait olur."
        ),
        buildMcTerm(
            id = "q_med_38",
            title = "Taşıyıcı Anne Katkısı",
            subtitle = "C Koyunu Gerçeği",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.SHEEP_C_SURROGATE,
            question = "Klonlama çalışmalarında taşıyıcı annenin genetik katkısı için hangisi doğrudur?",
            options = listOf(
                "Klonun çekirdek DNA'sının temel kaynağıdır" to false,
                "Embriyonun gelişeceği ortamı sağlar; çekirdek DNA'sının temel kaynağı değildir" to true,
                "Klonun bütün kromozomlarını oluşturur" to false,
                "Embriyoya sperm hücresi sağlar" to false
            ),
            correctFeedback = "Doğru! Taşıyıcı anne yavruyu rahminde büyütür ama çekirdek DNA'sının kaynağı değildir.",
            wrongFeedback = "Taşıyıcı anne sadece gelişim ortamı (rahim) sağlar; kromozomları ve çekirdek DNA'yı oluşturmaz.",
            remediationTitle = "Taşıyıcı Annenin Genetik Rolü",
            remediationSummary = "C koyunu (taşıyıcı anne) embriyonun rahme tutunup büyümesini sağlar; yavrunun çekirdek genlerini belirlemez.",
            remediationPoints = listOf(
                "Siyah yüzlü veya farklı cinsten bir koyun, beyaz yüzlü bir klon kuzu doğurabilir.",
                "Çekirdek DNA'sı tamamen B koyunundan gelir."
            ),
            analogy = "Farklı bir şehirdeki fidanlıkta yetişen zeytin fidanının yine zeytin vermesi gibidir."
        ),
        buildMcTerm(
            id = "q_med_39",
            title = "Nesli Tükenen Türler",
            subtitle = "Doğa Koruma",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.SCENARIO_TROUBLESHOOT,
            diagramType = VisualDiagramType.ETHICS_CONSERVATION,
            question = "Klonlama teknolojisi nesli tükenme tehlikesindeki türler için neden tek başına yeterli bir çözüm değildir?",
            options = listOf(
                "Yaşam alanı kaybı ve genetik çeşitlilik gibi sorunları çözmez" to true,
                "Hiçbir canlıda hücre bölünmesi gerçekleşmez" to false,
                "Klonlanan canlılar beslenemez" to false,
                "DNA yalnızca laboratuvarda bulunur" to false
            ),
            correctFeedback = "Doğru! Türleri korumak için doğal yaşam alanlarının korunması ve sağlıklı genetik çeşitlilik şarttır.",
            wrongFeedback = "Klonlama birey sayısını artırmaya yardım edebilse de yaşam alanı kaybı ve genetik çeşitlilik sorunlarını tek başına çözemez.",
            remediationTitle = "Tür Koruma ve Klonlamanın Sınırları",
            remediationSummary = "Aynı bireyi kopyalamak topluluğun genetik çeşitliliğini artırmaz; ayrıca yaşam alanı ve besin olmadan canlılar doğada tutunamaz.",
            remediationPoints = listOf(
                "Doğa koruma için habitat (yaşam alanı) korunmalıdır.",
                "Genetik çeşitlilik hastalık direnci için hayati önem taşır."
            ),
            analogy = "Orman yangınını durdurmadan sadece yeni fidan dikmeye benzer; önce ortam korunmalıdır."
        ),
        buildMcTerm(
            id = "q_med_40",
            title = "Araştırmalarda Klon Kullanımı",
            subtitle = "Bilimsel Katkı",
            difficulty = QuestionDifficulty.MEDIUM,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.ENVIRONMENT_PHENOTYPE,
            question = "Klonlama ile genetik olarak benzer bireyler elde edilmesi, bilim insanlarına hangi konuda yardımcı olabilir?",
            options = listOf(
                "Kalıtsal ve çevresel etkileri araştırmada" to true,
                "Yer çekimini ortadan kaldırmada" to false,
                "Güneş ışığını üretmede" to false,
                "Hücreleri cansız hâle getirmede" to false
            ),
            correctFeedback = "Doğru! Genetik yapıları aynı bireyler farklı ortamlarda incelenerek çevrenin etkisi net biçimde ölçülebilir.",
            wrongFeedback = "Genetik olarak benzer canlılar özellikle kalıtsal özellikler ile çevre şartlarının etkilerini karşılaştırmakta değerlidir.",
            remediationTitle = "Kalıtım ve Çevre Araştırmaları",
            remediationSummary = "Bilim insanları genetik olarak benzer bireyleri karşılaştırarak hangi özelliğin genlerden, hangisinin çevreden kaynaklandığını daha net inceleyebilir.",
            remediationPoints = listOf(
                "Genetik faktör sabit tutulunca çevresel farklar daha net gözlenir.",
                "Biyoloji ve tıp araştırmalarında kontrollü veri sağlar."
            ),
            analogy = "İki özdeş deneyi aynı başlangıç şartıyla kurup yalnızca tek bir değişkeni değiştirmeye benzer."
        )
    )
}
