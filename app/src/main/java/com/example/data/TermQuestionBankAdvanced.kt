package com.example.data

import com.example.types.BiologyTerm
import com.example.types.QuestionDifficulty
import com.example.types.QuestionFormat
import com.example.types.VisualDiagramType

internal object TermQuestionBankAdvanced {

    val hardQuestions: List<BiologyTerm> = listOf(
        TermQuestionBank.buildMcTerm(
            id = "q_hard_41",
            title = "Mitokondri Mirası Senaryosu",
            subtitle = "A ve B Koyunu Ayrımı",
            difficulty = QuestionDifficulty.HARD,
            format = QuestionFormat.SCENARIO_TROUBLESHOOT,
            diagramType = VisualDiagramType.MITOCHONDRIAL_DNA,
            question = "Bir klonun çekirdek DNA'sı A canlısından, yumurta hücresi B canlısından alınmıştır. Bu durumda klonun mitokondriyal DNA'sı için en olası açıklama hangisidir?",
            options = listOf(
                "Tamamı A canlısından gelir" to false,
                "Çoğunlukla B canlısından gelir" to true,
                "Tamamı taşıyıcı anneden gelir" to false,
                "Mitokondriyal DNA bulunmaz" to false
            ),
            correctFeedback = "Harika analiz! Çekirdek A'dan alınsa bile yumurta hücresi B'ye ait olduğu için mitokondriyal DNA çoğunlukla B'den gelir.",
            wrongFeedback = "Dikkat: Soruda harfler değişmiş! Yumurta hücresi B'den alındığı için sitoplazmadaki mitokondriyal DNA çoğunlukla B canlısından gelir.",
            remediationTitle = "Harflere Dikkat: Mitokondri Yumurtadadır",
            remediationSummary = "Kimden ne alındığını takip etmek gerekir: Çekirdek DNA'sı çekirdek vericisinden, mitokondriyal DNA ise çoğunlukla yumurta hücresini veren canlının sitoplazmasından gelir.",
            remediationPoints = listOf(
                "Çekirdeği A verdi → Çekirdek DNA'sı A'dan.",
                "Yumurta hücresini B verdi → Mitokondriyal DNA çoğunlukla B'den."
            ),
            analogy = "Hangi kargodan kutu (yumurta sitoplazması) geldiyse içindeki piller (mitokondriler) de o kutudan çıkar."
        ),
        TermQuestionBank.buildMcTerm(
            id = "q_hard_42",
            title = "Embriyonun Gelişememe Nedeni",
            subtitle = "Yeniden Programlama",
            difficulty = QuestionDifficulty.HARD,
            format = QuestionFormat.SCENARIO_TROUBLESHOOT,
            diagramType = VisualDiagramType.G0_SYNCHRONIZATION,
            question = "Somatik hücre çekirdeği transferiyle elde edilen bir embriyonun gelişememesinin olası nedenlerinden biri hangisidir?",
            options = listOf(
                "Çekirdek yeniden programlamasının eksik veya hatalı gerçekleşmesi" to true,
                "Hücrede DNA bulunması" to false,
                "Yumurta hücresinin sitoplazmaya sahip olması" to false,
                "Hücrelerin enerji kullanması" to false
            ),
            correctFeedback = "Kesinlikle! Yetişkin hücre çekirdeği embriyonik duruma tam döndürülemezse embriyo gelişimi durur.",
            wrongFeedback = "Hücrede DNA, sitoplazma ve enerji olması zaten gereklidir; gelişimi durduran sorun çekirdeğin yeniden programlanmasındaki hatalardır.",
            remediationTitle = "Çekirdek Yeniden Programlaması",
            remediationSummary = "Yetişkin bir vücut hücresinde sadece o dokuya ait genler açıktır. Embriyonun gelişebilmesi için yumurta sitoplazmasının bu çekirdeği başlangıç ayarına (yeniden programlamaya) çevirmesi gerekir.",
            remediationPoints = listOf(
                "Bu sıfırlama eksik kalırsa gerekli embriyo genleri açılamaz.",
                "Klonlamada kayıpların büyük kısmı bu aşamada görülür."
            ),
            analogy = "Eski programı silip yeni işletim sistemini kurarken kurulumun yarıda kalması gibidir."
        ),
        TermQuestionBank.buildMcTerm(
            id = "q_hard_43",
            title = "İki Klon Arasındaki Fark",
            subtitle = "Gen İfadesi ve Çevre",
            difficulty = QuestionDifficulty.HARD,
            format = QuestionFormat.SCENARIO_TROUBLESHOOT,
            diagramType = VisualDiagramType.ENVIRONMENT_PHENOTYPE,
            question = "Aynı çekirdek donöründen elde edilen iki klonun farklı fiziksel özellikler göstermesi hangi kavramlarla açıklanabilir?",
            options = listOf(
                "Çevresel etkiler ve gen ifadesindeki farklılıklar" to true,
                "DNA'nın tamamen yok olması" to false,
                "Kromozom sayısının her hücrede sıfırlanması" to false,
                "Hücre zarının kalıtsal bilgiyi taşıması" to false
            ),
            correctFeedback = "Doğru! Aynı DNA'ya sahip olsalar bile genlerin aktifleşme düzeyi ve çevre koşulları fiziksel görünüşü etkileyebilir.",
            wrongFeedback = "DNA yok olmaz ve kromozom sayısı sıfırlanmaz; farkı oluşturan etkenler çevre ve gen ifadesindeki (genlerin çalışma biçimindeki) değişimlerdir.",
            remediationTitle = "Gen İfadesi ve Çevresel Etkenler",
            remediationSummary = "İki klon aynı genetik bilgiye sahip olsa da gelişim sırasındaki çevre şartları ve bazı genlerin ne kadar çalışacağı (gen ifadesi) ufak farklılıklar ortaya çıkarabilir.",
            remediationPoints = listOf(
                "DNA dizisi aynı kalır ama genlerin çalışma derecesi değişebilir.",
                "Bu da klonlar arasında küçük görünüş farkları yaratır."
            ),
            analogy = "Aynı yemek tarifini iki farklı aşçının pişirmesiyle kıvamın hafifçe değişmesine benzer."
        ),
        TermQuestionBank.buildMcTerm(
            id = "q_hard_44",
            title = "Sitoplazmanın Korunması",
            subtitle = "Yumurta İçeriği",
            difficulty = QuestionDifficulty.HARD,
            format = QuestionFormat.PROCESS_SEQUENCE,
            diagramType = VisualDiagramType.MITOCHONDRIAL_DNA,
            question = "Klonlama sırasında yumurta hücresinin çekirdeği çıkarıldığı hâlde sitoplazmasının korunmasının temel nedeni nedir?",
            options = listOf(
                "Gelişimi destekleyen hücresel yapıları ve molekülleri korumak" to true,
                "Yumurta hücresini cansızlaştırmak" to false,
                "Hücre zarını ortadan kaldırmak" to false,
                "Embriyoya taşıyıcı annenin DNA'sını aktarmak" to false
            ),
            correctFeedback = "Mükemmel! Yumurta sitoplazması ilk bölünmeleri besleyecek enerjiyi, organelleri ve yeniden programlama moleküllerini taşır.",
            wrongFeedback = "Yumurta canlı kalmalı ve zarı korunmalıdır; sitoplazmanın korunma nedeni gelişimi başlatan molekülleri ve yapıları saklamaktır.",
            remediationTitle = "Sitoplazma Neden Korunur?",
            remediationSummary = "Yumurta sitoplazması sadece sıvı değildir; enerji üreten mitokondriler, besin depoları ve aktarılan çekirdeği embriyonik hâle döndüren proteinlerle doludur.",
            remediationPoints = listOf(
                "Sitoplazma olmadan aktarılan vücut çekirdeği tek başına embriyo oluşturamaz.",
                "Gelişimin ilk günlerindeki enerji ve molekül desteğini sağlar."
            ),
            analogy = "Sadece eski sürücüyü çıkarıp bilgisayarın güç kaynağını, belleğini ve anakartını korumak gibidir."
        ),
        TermQuestionBank.buildMcTerm(
            id = "q_hard_45",
            title = "Beslenme Deneyi Değişkeni",
            subtitle = "Fenotip & Çevre",
            difficulty = QuestionDifficulty.HARD,
            format = QuestionFormat.SCENARIO_TROUBLESHOOT,
            diagramType = VisualDiagramType.ENVIRONMENT_PHENOTYPE,
            question = "Bir araştırmacı, klonlanan iki canlının farklı beslenme koşullarında yetiştirildiğini gözlemliyor. Bu deneyde hangi değişkenin etkisi araştırılmaktadır?",
            options = listOf(
                "Çevresel koşulların fenotip üzerindeki etkisi" to true,
                "Çekirdek donörünün türü" to false,
                "Kromozom sayısının sabitliği" to false,
                "DNA'nın kimyasal yapısı" to false
            ),
            correctFeedback = "Doğru! Genetik yapı aynı tutulup sadece beslenme değiştirildiğine göre çevresel koşulların dış görünüşe (fenotipe) etkisi incelenmektedir.",
            wrongFeedback = "İki klonun DNA'sı zaten aynıdır; değiştirilen tek faktör beslenme (çevre) olduğu için incelenen şey çevresel koşulların fenotipe etkisidir.",
            remediationTitle = "Genotip Sabit, Çevre Değişken",
            remediationSummary = "Bilimsel bir deneyde genotipi aynı olan iki klon farklı beslenme koşullarına konursa, aradaki farkların çevreden kaynaklandığı test edilmiş olur.",
            remediationPoints = listOf(
                "Fenotip = Genetik yapı + Çevre koşulları.",
                "Beslenme önemli bir çevresel faktördür."
            ),
            analogy = "İki özdeş arabaya farklı yakıtlar koyup performans farkını ölçmek gibidir."
        ),
        TermQuestionBank.buildMcTerm(
            id = "q_hard_46",
            title = "Topluluk Sağlığı Riski",
            subtitle = "Düşük Genetik Çeşitlilik",
            difficulty = QuestionDifficulty.HARD,
            format = QuestionFormat.SCENARIO_TROUBLESHOOT,
            diagramType = VisualDiagramType.GENETIC_DIVERSITY_RISK,
            question = "Klonlama yoluyla elde edilen bireylerin genetik çeşitliliğinin sınırlı olması, bir hayvan topluluğu açısından hangi riski artırabilir?",
            options = listOf(
                "Ortak hastalıklara karşı toplu duyarlılık riskini" to true,
                "Her bireyin farklı tür olmasını" to false,
                "Genetik çeşitliliğin sürekli artmasını" to false,
                "Üreme hücrelerinin ortadan kalkmasını" to false
            ),
            correctFeedback = "Doğru! Tüm bireyler aynı genetik zayıflığı paylaşırsa tek bir salgın hastalık bütün sürüyü tehdit edebilir.",
            wrongFeedback = "Genetik çeşitlilik azaldığında sürünün farklı hastalıklara dayanıklı bireyler barındırma şansı düşer ve toplu hastalık riski artar.",
            remediationTitle = "Tektip Genetiğin Riski",
            remediationSummary = "Doğal topluluklarda genetik çeşitlilik sayesinde bazı bireyler bir hastalığa dayanıklı çıkabilir. Klonlardan oluşan bir grupta ise ortak hassasiyet toplu kayıplara yol açabilir.",
            remediationPoints = listOf(
                "Çeşitlilik azaldıkça uyum gücü düşer.",
                "Tek bir mikrop tüm genetik kopyaları aynı anda etkileyebilir."
            ),
            analogy = "Bütün kapılarda aynı kilidin kullanılması gibidir; bir anahtar hepsini birden açabilir."
        ),
        TermQuestionBank.buildMcTerm(
            id = "q_hard_47",
            title = "Terapötik Embriyonun Amacı",
            subtitle = "Hücre & Tedavi",
            difficulty = QuestionDifficulty.HARD,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.THERAPEUTIC_VS_REPRODUCTIVE,
            question = "Terapötik klonlamada oluşturulan embriyonik yapının amacı aşağıdakilerden hangisidir?",
            options = listOf(
                "Yeni bir bireyin doğmasını sağlamak" to false,
                "Araştırma ve olası tedavi çalışmaları için hücre elde etmek" to true,
                "Taşıyıcı anneye mutlaka aktarılmak" to false,
                "Genetik çeşitliliği artırmak" to false
            ),
            correctFeedback = "Doğru! Terapötik klonlamada amaç embriyoyu taşıyıcıya aktarmak değil, tedavi araştırmaları için kök hücre elde etmektir.",
            wrongFeedback = "Taşıyıcı anneye aktarmak ve yeni birey doğurtmak üreme amaçlı klonlamadır; terapötik amaç araştırma ve tedavi hücresidir.",
            remediationTitle = "Terapötik Amaçlı Embriyo",
            remediationSummary = "Terapötik klonlamada elde edilen erken embriyonik yapıdan hastayla uyumlu hücreler üretilerek hastalıkların araştırılması ve tedavisi hedeflenir.",
            remediationPoints = listOf(
                "Taşıyıcı anneye transfer edilmez.",
                "Doku ve hücre temelli tıp araştırmalarına kaynak sağlar."
            ),
            analogy = "Arızalı organ dokusunu incelemek ve onarmak için laboratuvarda uyumlu hücre geliştirmek gibidir."
        ),
        TermQuestionBank.buildMcTerm(
            id = "q_hard_48",
            title = "Çekirdek DNA'sının Sınırları",
            subtitle = "Kesin Sonuç Analizi",
            difficulty = QuestionDifficulty.HARD,
            format = QuestionFormat.CONCEPT_DEFINITION,
            diagramType = VisualDiagramType.GENETIC_INHERITANCE,
            question = "Bir klonun çekirdek DNA'sının donörle aynı olması, aşağıdakilerden hangisini kesin olarak göstermez?",
            options = listOf(
                "Çekirdek DNA'sının benzerliğini" to false,
                "Kalıtsal bilginin çekirdekte bulunduğunu" to false,
                "Bireylerin tüm özelliklerinin ve davranışlarının aynı olacağını" to true,
                "Genetik benzerlik bulunduğunu" to false
            ),
            correctFeedback = "Çok doğru! Aynı çekirdek DNA'sı tüm özelliklerin ve davranışların birebir aynı olacağını garanti etmez.",
            wrongFeedback = "Çekirdek DNA'sının aynı olması genetik benzerliği gösterir; ancak çevre ve deneyimlerden etkilenen tüm özellik ve davranışların aynı olacağını göstermez.",
            remediationTitle = "DNA Her Şeyi Tek Başına Belirlemez",
            remediationSummary = "Klonun çekirdek DNA'sı donörle aynı olsa da mitokondriyal DNA, büyüme ortamı, beslenme ve öğrenme farklılıkları özellik ve davranışları değiştirir.",
            remediationPoints = listOf(
                "Genetik benzerlik yüksek olsa bile doğruluk hiçbir zaman %100 değildir.",
                "Davranışlar çevre ve eğitimle de şekillenir."
            ),
            analogy = "Aynı mimari plana sahip iki evin içindeki eşyaların ve yaşanmışlıkların farklı olması gibidir."
        ),
        TermQuestionBank.buildMcTerm(
            id = "q_hard_49",
            title = "Çekirdek Sıfırlama Süreci",
            subtitle = "Hücresel Dönüşüm",
            difficulty = QuestionDifficulty.HARD,
            format = QuestionFormat.PROCESS_SEQUENCE,
            diagramType = VisualDiagramType.NUCLEAR_TRANSFER,
            question = "Somatik hücre çekirdeği transferinde yetişkin bir vücut hücresinin çekirdeğinin embriyonik gelişimi başlatabilecek hâle gelmesi hangi süreci gerektirir?",
            options = listOf(
                "Yeniden programlama" to true,
                "Fotosentez" to false,
                "Fermantasyon" to false,
                "Proteinlerin tamamen yok edilmesi" to false
            ),
            correctFeedback = "Harika! Özelleşmiş hücre çekirdeğinin tüm genleri yeniden kullanabilir hâle gelmesine yeniden programlama denir.",
            wrongFeedback = "Fotosentez ve fermantasyon metabolik olaylardır; vücut çekirdeğinin embriyonik başlangıca dönmesi için yeniden programlama gerekir.",
            remediationTitle = "Yeniden Programlama",
            remediationSummary = "Bir meme bezi veya deri hücresinin çekirdeği normalde sadece o dokunun genlerini çalıştırır. Yumurta sitoplazması bu çekirdeği sıfırlayarak yeniden programlar.",
            remediationPoints = listOf(
                "Embriyonun ilk gelişim genleri yeniden aktif hâle gelir.",
                "Başarılı klonlamanın en kritik biyolojik adımıdır."
            ),
            analogy = "Sadece fotoğraf düzenlemeye ayarlı bir cihazı her işi yapabilecek başlangıç durumuna sıfırlamak gibidir."
        ),
        TermQuestionBank.buildMcTerm(
            id = "q_hard_50",
            title = "Tür Korumada Bütüncül Bakış",
            subtitle = "Ekoloji & Uygulama",
            difficulty = QuestionDifficulty.HARD,
            format = QuestionFormat.SCENARIO_TROUBLESHOOT,
            diagramType = VisualDiagramType.ETHICS_CONSERVATION,
            question = "Klonlama teknolojisinin nesli tükenmekte olan bir türü korumada kullanılabilmesi için aşağıdakilerden hangisi de dikkate alınmalıdır?",
            options = listOf(
                "Yalnızca klon sayısının artırılması" to false,
                "Genetik çeşitlilik, yaşam alanı ve üreme sağlığı" to true,
                "Sadece canlıların dış görünüşü" to false,
                "Yalnızca laboratuvar koşulları" to false
            ),
            correctFeedback = "Doğru! Bir türün doğada kalıcı olarak yaşayabilmesi için genetik çeşitlilik, doğal yaşam alanı ve üreme sağlığı birlikte korunmalıdır.",
            wrongFeedback = "Sadece laboratuvarda sayı artırmak yeterli değildir; türün devamı için genetik çeşitlilik, yaşam alanı ve üreme sağlığı şarttır.",
            remediationTitle = "Klonlama Tek Başına Yeterli Değildir",
            remediationSummary = "Nesli tükenen bir türü korumak sadece kopya üretmekle olmaz; sağlıklı üreme popülasyonu, yeterli genetik çeşitlilik ve güvenli yaşam alanı gerekir.",
            remediationPoints = listOf(
                "Aynı bireyden çoğaltılan canlılar hastalıklara kırılgan kalabilir.",
                "Yaşam alanı korunmadan tür doğada tutunamaz."
            ),
            analogy = "Balıkları korumak için sadece yavru üretmek yetmez, temiz bir deniz ve sağlıklı sürü çeşitliliği de gerekir."
        )
    )

    val trueFalseQuestions: List<BiologyTerm> = listOf(
        TermQuestionBank.buildTfTerm(
            id = "q_tf_01",
            title = "Çekirdek ve Mitokondri DNA'sı",
            subtitle = "Doğru / Yanlış",
            diagramType = VisualDiagramType.MITOCHONDRIAL_DNA,
            statement = "Klonlanan canlının çekirdek DNA'sı büyük ölçüde çekirdek donörüne benzer; mitokondriyal DNA farklı kaynaktan gelebilir.",
            answerIsTrue = true,
            correctFeedback = "Doğru! Çekirdek DNA'sı verici vücut hücresinden, mitokondriyal DNA ise çoğunlukla yumurta hücresinden gelir.",
            wrongFeedback = "Bu ifade doğrudur: Çekirdek DNA'sı donörden gelirken mitokondriler alıcı yumurta sitoplazmasından gelebilir.",
            remediationTitle = "İki Farklı DNA Kaynağı",
            remediationSummary = "Klonlanan canlıda genetik bilginin ana kısmı çekirdek donöründen (B koyunu), enerji santrali mitokondrilerin DNA'sı ise çoğunlukla yumurta hücresinden (A koyunu) gelir.",
            remediationPoints = listOf(
                "Çekirdek DNA'sı → Çekirdek vericisinden.",
                "Mitokondriyal DNA → Yumurta sitoplazmasından."
            ),
            analogy = "Aracın ana şoförü B koyunundan, yedek akü ise A koyununun yumurta hücresinden gelir."
        ),
        TermQuestionBank.buildTfTerm(
            id = "q_tf_02",
            title = "Yumurta Çekirdeğinin Durumu",
            subtitle = "Doğru / Yanlış",
            diagramType = VisualDiagramType.ENUCLEATION,
            statement = "Somatik hücre çekirdeği transferinde yumurta hücresinin kendi çekirdeği korunur ve üzerine başka bir çekirdek eklenir.",
            answerIsTrue = false,
            correctFeedback = "Doğru tespit, ifade YANLIŞTIR! Yumurtanın kendi çekirdeği mutlaka çıkarılır.",
            wrongFeedback = "Bu ifade yanlıştır! Yumurtanın kendi çekirdeği çıkarılmazsa kromozom sayısı fazlalaşır ve embriyo gelişemez.",
            remediationTitle = "Yumurtanın Kendi Çekirdeği Çıkarılır",
            remediationSummary = "Klonlama işleminde alıcı yumurtanın kendi çekirdeği mikropipetle çıkarılır (enükleasyon); üzerine ikinci bir çekirdek eklenmez.",
            remediationPoints = listOf(
                "Kalıntı çekirdek kalırsa fazla kromozom (dengesiz DNA) oluşur.",
                "Önce boşaltılır, sonra somatik çekirdek konur."
            ),
            analogy = "Bir sandalyeye aynı anda iki kişi oturamaz; önce önceki yolcu iner, sonra yenisi oturur."
        ),
        TermQuestionBank.buildTfTerm(
            id = "q_tf_03",
            title = "Çevre ve Fiziksel Özellikler",
            subtitle = "Doğru / Yanlış",
            diagramType = VisualDiagramType.ENVIRONMENT_PHENOTYPE,
            statement = "Genetik olarak benzer canlıların çevresel koşullar nedeniyle farklı özellikler göstermesi mümkündür.",
            answerIsTrue = true,
            correctFeedback = "Doğru! Beslenme, iklim ve gelişim koşulları dış görünüş ve özellikleri etkiler.",
            wrongFeedback = "Bu ifade doğrudur! Genetik benzerlik her özelliğin birebir aynı olacağı anlamına gelmez.",
            remediationTitle = "Çevresel Etkenlerin Rolü",
            remediationSummary = "Aynı DNA'ya sahip canlılar farklı çevrelerde büyüdüğünde boy, kilo, dayanıklılık veya davranış bakımından farklılık gösterebilir.",
            remediationPoints = listOf(
                "Dış özellikler hem genlerin hem çevrenin ortak ürünüdür.",
                "Bu nedenle canlılarda %100 aynı sonuç beklenmez."
            ),
            analogy = "Aynı tohumun güneşli bahçede ve gölge balkonda farklı büyümesi gibidir."
        ),
        TermQuestionBank.buildTfTerm(
            id = "q_tf_04",
            title = "Dolly'nin Hücresi",
            subtitle = "Doğru / Yanlış",
            diagramType = VisualDiagramType.DOLLY_MAMMARY,
            statement = "Dolly'nin klonlanmasında yetişkin bir koyunun meme bezi hücresinden alınan çekirdek kullanılmıştır.",
            answerIsTrue = true,
            correctFeedback = "Doğru! Dolly'nin genetik kaynağı 6 yaşındaki bir koyunun meme bezi vücut hücresiydi.",
            wrongFeedback = "Bu ifade doğrudur! Dolly yetişkin bir koyunun meme bezi hücresinden alınan çekirdekle klonlanmıştır.",
            remediationTitle = "Dolly Deneyinin Çekirdek Vericisi",
            remediationSummary = "Bilim insanları yetişkin bir koyunun meme bezinden aldıkları somatik hücrenin çekirdeğini çekirdeksiz yumurtaya aktararak Dolly'yi elde ettiler.",
            remediationPoints = listOf(
                "Meme bezi hücresi tam (2n) kromozom taşır.",
                "Yetişkin vücut hücresinden klonlanan ilk memelidir."
            ),
            analogy = "Önceden uzmanlaşmış bir işçiye sıfırdan yeni bir görev vermek gibiydi."
        ),
        TermQuestionBank.buildTfTerm(
            id = "q_tf_05",
            title = "Embriyo ve Hücre Bölünmesi",
            subtitle = "Doğru / Yanlış",
            diagramType = VisualDiagramType.EMBRYO_DIVISION,
            statement = "Embriyonun gelişebilmesi için hücre bölünmelerine ihtiyaç yoktur.",
            answerIsTrue = false,
            correctFeedback = "Doğru tespit, ifade YANLIŞTIR! Embriyo mitoz bölünmelerle çoğalarak büyür.",
            wrongFeedback = "Bu ifade yanlıştır! Tek hücreden dokuların ve organların oluşabilmesi için ardışık hücre bölünmeleri zorunludur.",
            remediationTitle = "Bölünme Olmadan Gelişim Olmaz",
            remediationSummary = "Çekirdek transferiyle oluşan tek hücre ancak defalarca bölünerek çok hücreli embriyoya ve canlı bir yavruya dönüşebilir.",
            remediationPoints = listOf(
                "1 hücre → 2 → 4 → 8 hücre şeklinde mitoz bölünmeler sürer.",
                "Bölünme durursa embriyo da durur."
            ),
            analogy = "Tek bir tuğla çoğalmadan duvar örülemez."
        ),
        TermQuestionBank.buildTfTerm(
            id = "q_tf_06",
            title = "Terapötik Klonlamanın Hedefi",
            subtitle = "Doğru / Yanlış",
            diagramType = VisualDiagramType.THERAPEUTIC_VS_REPRODUCTIVE,
            statement = "Terapötik klonlama, yeni bir birey doğurtmaktan çok hücre ve doku elde etmeyi hedefler.",
            answerIsTrue = true,
            correctFeedback = "Doğru! Terapötik (tedavi amaçlı) klonlama yeni birey doğurtmayı değil, hücre ve doku elde etmeyi amaçlar.",
            wrongFeedback = "Bu ifade doğrudur! Yeni bir birey doğurtmayı hedefleyen yöntem üreme amaçlı klonlamadır.",
            remediationTitle = "Terapötik Klonlama",
            remediationSummary = "Terapötik klonlamada elde edilen embriyonik kök hücreler araştırma ve hastalık tedavisi çalışmalarında kullanılmak üzere geliştirilir.",
            remediationPoints = listOf(
                "Taşıyıcı anneye aktarılıp doğum yaptırılmaz.",
                "Hücre ve doku üretimine odaklanır."
            ),
            analogy = "Yeni bir bina yapmak yerine hasarlı bir oda için uyumlu onarım malzemesi üretmek gibidir."
        ),
        TermQuestionBank.buildTfTerm(
            id = "q_tf_07",
            title = "Mayoz ve Genetik Çeşitlilik",
            subtitle = "Doğru / Yanlış",
            diagramType = VisualDiagramType.GENETIC_DIVERSITY_RISK,
            statement = "Klonlama, mayoz bölünmedeki parça değişimi sayesinde genetik çeşitliliği artırır.",
            answerIsTrue = false,
            correctFeedback = "Doğru tespit, ifade YANLIŞTIR! Klonlama mayozla değil vücut hücresiyle yapılır ve çeşitliliği artırmaz.",
            wrongFeedback = "Bu ifade yanlıştır! Mayozdaki parça değişimi eşeyli üreme içindir; klonlama genetik kopya üretir, çeşitliliği artırmaz.",
            remediationTitle = "Klonlamada Mayoz Yoktur",
            remediationSummary = "Klonlamada üreme hücreleri ve döllenme kullanılmaz; vücut hücresinin 2n DNA'sı doğrudan aktarıldığı için mayoz parça değişimi gerçekleşmez.",
            remediationPoints = listOf(
                "Genetik çeşitliliği artıran olay eşeyli üremedir.",
                "Klonlama var olan genetik yapıyı kopyalar."
            ),
            analogy = "Aynı anahtarın kopyasını çıkarmak farklı kilitler üretmez."
        ),
        TermQuestionBank.buildTfTerm(
            id = "q_tf_08",
            title = "Çekirdeksiz Yumurta Yapısı",
            subtitle = "Doğru / Yanlış",
            diagramType = VisualDiagramType.MITOCHONDRIAL_DNA,
            statement = "Çekirdeği çıkarılmış yumurta hücresi, gelişimi destekleyen hücresel yapılardan tamamen yoksundur.",
            answerIsTrue = false,
            correctFeedback = "Doğru tespit, ifade YANLIŞTIR! Çekirdeği çıkarılsa da sitoplazmadaki gelişim faktörleri ve mitokondriler korunur.",
            wrongFeedback = "Bu ifade yanlıştır! Çekirdeği çıkarılan yumurtanın sitoplazmasında gelişimi başlatan proteinler, besinler ve mitokondriler hâlâ vardır.",
            remediationTitle = "Sitoplazma Destek Sağlar",
            remediationSummary = "Yumurta hücresinden sadece kendi çekirdeği alınır; sitoplazmadaki tüm organeller ve moleküler araçlar embriyo gelişimini desteklemek için yerinde bırakılır.",
            remediationPoints = listOf(
                "Mitokondriler enerji üretmeye devam eder.",
                "Yeniden programlama molekülleri sitoplazmada bulunur."
            ),
            analogy = "Piloti uçaktan inmiş olsa da uçağın motoru, yakıtı ve tüm sistemleri çalışır hâldedir."
        ),
        TermQuestionBank.buildTfTerm(
            id = "q_tf_09",
            title = "Taşıyıcı Annenin DNA Rolü",
            subtitle = "Doğru / Yanlış",
            diagramType = VisualDiagramType.SHEEP_C_SURROGATE,
            statement = "Taşıyıcı anne embriyonun gelişmesini sağlar; embriyonun çekirdek DNA'sının temel kaynağı olmak zorunda değildir.",
            answerIsTrue = true,
            correctFeedback = "Doğru! Taşıyıcı anne (C koyunu) sadece rahminde büyütür; çekirdek DNA'sı B koyunundan gelir.",
            wrongFeedback = "Bu ifade doğrudur! Taşıyıcı anne farklı genetik yapıya sahip olabilir ve çekirdek DNA'sını vermek zorunda değildir.",
            remediationTitle = "Taşıyıcı Anne ve Çekirdek DNA'sı",
            remediationSummary = "Taşıyıcı anne yalnızca embriyoyu rahminde taşır ve besler; yavrunun kalıtsal çekirdek bilgisi somatik hücre vericisinden gelir.",
            remediationPoints = listOf(
                "Taşıyıcı anne kendi ırkından farklı bir kuzu doğurabilir.",
                "Gebelik desteği verir, çekirdek DNA'sı aktarmaz."
            ),
            analogy = "Başka bir fırından alınan hamuru kendi fırınında pişirmek gibidir; tarifi belirleyen hamurdur."
        ),
        TermQuestionBank.buildTfTerm(
            id = "q_tf_10",
            title = "Klonlar ve Kalıtsal Hastalıklar",
            subtitle = "Doğru / Yanlış",
            diagramType = VisualDiagramType.DNA_NUCLEUS,
            statement = "Klonlama sonucunda elde edilen canlılar kalıtsal hastalıklara karşı tamamen korunmuş olur.",
            answerIsTrue = false,
            correctFeedback = "Doğru tespit, ifade YANLIŞTIR! Verici DNA'daki kalıtsal riskler klona da geçebilir.",
            wrongFeedback = "Bu ifade yanlıştır! Klonlama mevcut DNA'yı kopyaladığı için donörün kalıtsal hastalık yatkınlıkları klonda da görülebilir.",
            remediationTitle = "Klonlarda Kalıtsal Riskler",
            remediationSummary = "Klonlama DNA'yı temizlemez; çekirdek vericisindeki kalıtsal özellikler ve genetik yatkınlıklar klona da aktarılır. Hiçbir klonlama %100 kusursuz koruma sağlamaz.",
            remediationPoints = listOf(
                "Donörde kalıtsal bir hastalık geni varsa klonda da bulunur.",
                "Ayrıca gelişim hataları da ortaya çıkabilir."
            ),
            analogy = "Çizik bir plağın birebir kopyasını aldığınızda aynı ses bozukluğu kopyada da yer alır."
        )
    )
}
