package com.example.data

import com.example.R
import com.example.types.BiologyTerm
import com.example.types.CloningStage
import com.example.types.QuestionDifficulty
import com.example.types.RiskLevel
import com.example.types.StageChoiceOption
import com.example.types.StageDecisionStep
import com.example.types.TermOption
import com.example.types.VisualDiagramType
import kotlin.random.Random

object CloningCurriculum {

    val criticalTerms: List<BiologyTerm> = buildRandomizedGateTerms(Random(101))

    internal fun placeCorrectOptionAt(
        options: List<TermOption>,
        targetIndex: Int,
        random: Random = Random.Default
    ): List<TermOption> {
        val correct = options.firstOrNull { it.isCorrect } ?: return options.shuffled(random)
        val distractors = options.filterNot { it.isCorrect }.shuffled(random)
        val clampedIndex = targetIndex.coerceIn(0, options.lastIndex)
        val result = ArrayList<TermOption>(options.size)
        var distractorCursor = 0
        for (i in options.indices) {
            if (i == clampedIndex) {
                result.add(correct)
            } else {
                result.add(distractors[distractorCursor++])
            }
        }
        return result
    }

    /**
     * Builds a 5-question Stage-1 knowledge gate:
     * - Question 1 (index 0) is ALWAYS Kolay (EASY)
     * - Questions 2..5 (indices 1..4) are 1 Kolay + 1 Orta + 1 Zor + 1 Doğru/Yanlış in shuffled order
     * - Prioritizes questions not yet seen today and never repeats questions from the previous run when alternatives exist
     * - Prefers distinct diagrams within the 5-question round so each screen has a fresh visual
     * - Correct answers are distributed across options so A is never overused or repeated consecutively.
     */
    fun buildRandomizedGateTerms(
        random: Random = Random.Default,
        avoidTermIds: Set<String> = emptySet(),
        seenTodayIds: Set<String> = emptySet()
    ): List<BiologyTerm> {
        val usedDiagrams = mutableSetOf<VisualDiagramType>()
        val pickedIds = mutableSetOf<String>()

        fun pickFromPool(pool: List<BiologyTerm>): BiologyTerm {
            val tier1UnseenTodayAndConsecutive = pool.filter {
                it.id !in pickedIds && it.id !in seenTodayIds && it.id !in avoidTermIds
            }
            val tier2NotConsecutive = pool.filter {
                it.id !in pickedIds && it.id !in avoidTermIds
            }
            val tier3Remaining = pool.filter { it.id !in pickedIds }
                .ifEmpty { pool }

            val candidatePool = when {
                tier1UnseenTodayAndConsecutive.isNotEmpty() -> tier1UnseenTodayAndConsecutive
                tier2NotConsecutive.isNotEmpty() -> tier2NotConsecutive
                else -> tier3Remaining
            }

            val visuallyFresh = candidatePool.filter { it.remediation.diagramType !in usedDiagrams }
            val chosen = (if (visuallyFresh.isNotEmpty()) visuallyFresh else candidatePool).random(random)
            pickedIds += chosen.id
            usedDiagrams += chosen.remediation.diagramType
            return chosen
        }

        val easy1 = pickFromPool(TermQuestionBank.easyQuestions)
        val easy2 = pickFromPool(TermQuestionBank.easyQuestions)
        val medium1 = pickFromPool(TermQuestionBank.mediumQuestions)
        val hard1 = pickFromPool(TermQuestionBankAdvanced.hardQuestions)
        val tf1 = pickFromPool(TermQuestionBankAdvanced.trueFalseQuestions)

        val remainingShuffled = listOf(easy2, medium1, hard1, tf1).shuffled(random)
        val pickedTerms = listOf(easy1) + remainingShuffled
        val targetIndices = chooseVariedCorrectIndices(pickedTerms.map { it.options.size }, random)

        return pickedTerms.mapIndexed { index, term ->
            val localizedDifficulty = when (term.difficulty) {
                QuestionDifficulty.EASY -> "Kolay"
                QuestionDifficulty.MEDIUM -> "Orta"
                QuestionDifficulty.HARD -> "Zor"
                QuestionDifficulty.TRUE_FALSE -> "Doğru / Yanlış"
            }
            term.copy(
                subtitle = "Soru ${index + 1} / 5 • $localizedDifficulty • ${term.subtitle}",
                options = placeCorrectOptionAt(term.options, targetIndices[index], random)
            )
        }
    }

    private fun chooseVariedCorrectIndices(optionCounts: List<Int>, random: Random): List<Int> {
        if (optionCounts.isEmpty()) return emptyList()
        val multiChoiceCount = optionCounts.count { it >= 3 }

        repeat(60) {
            val candidate = optionCounts.map { count -> random.nextInt(count.coerceAtLeast(1)) }
            val zeroCount = candidate.count { it == 0 }
            val noConsecutiveRepeat = candidate.zipWithNext().all { (a, b) -> a != b }
            val distinctEnough = multiChoiceCount < 2 || candidate.toSet().size >= 3
            if (zeroCount <= 1 && noConsecutiveRepeat && distinctEnough) {
                return candidate
            }
        }

        val fallback = MutableList(optionCounts.size) { 0 }
        var usedZero = false
        for (i in optionCounts.indices) {
            val count = optionCounts[i].coerceAtLeast(1)
            val prev = if (i > 0) fallback[i - 1] else -1
            val choices = (0 until count).filter { idx ->
                idx != prev && (idx != 0 || !usedZero)
            }.ifEmpty {
                (0 until count).filter { it != prev }.ifEmpty { listOf(0) }
            }
            val chosen = choices.random(random)
            fallback[i] = chosen
            if (chosen == 0) usedZero = true
        }
        return fallback
    }

    val stages: List<CloningStage> = listOf(
        CloningStage(
            id = "stage_sheep_a",
            stageNumber = 1,
            title = "Aşama 1: A Koyunu (Yumurta Vericisi)",
            roleTag = "ALICI YUMURTA HÜCRESİ",
            objective = "Çekirdeği çıkarılacak sağlıklı, gelişimini tamamlamış ve enerji bakımından zengin bir yumurta hücresi hazırlayın.",
            chanceFactorExplanation = "İşlem sırasında hücre zarının korunması ve yumurta sitoplazmasındaki enerji düzeyi başarı oranını etkiler.",
            diagramType = VisualDiagramType.SHEEP_A_OOCYTE,
            illustrationRes = R.drawable.img_sheep_a_oocyte_1797085291545,
            steps = listOf(
                StageDecisionStep(
                    id = "step_a_maturity",
                    title = "Yumurta Hücresi Olgunluk Seçimi",
                    prompt = "Alıcı olarak kullanmak üzere hangi evredeki yumurta hücresini seçeceksiniz?",
                    isCriticalBottleneck = true,
                    bottleneckLabel = "Kritik Adım: Yumurta Hücresinin Olgunluğu",
                    options = listOf(
                        StageChoiceOption(
                            id = "a_mat_immature",
                            title = "Hızlı Toplanan Genç Oosit Evresi (Profaz I)",
                            scientificSummary = "İşlem süresini kısaltmak için erken dönemde alınan, dış zarı esnek ancak çekirdek sıfırlama maddeleri henüz tam birikmemiş yumurta.",
                            riskRewardHint = "Hızlı toplanır ama gelişim durma ihtimali yüksektir",
                            riskLevel = RiskLevel.HIGH,
                            choicePoints = 32,
                            viabilityDelta = -0.26f,
                            luckVarianceMin = 0.72f,
                            luckVarianceMax = 0.98f,
                            isBottleneckError = true,
                            consequenceNote = "Erken dönem yumurta hücresi aktarılan DNA'yı yeniden başlatacak maddelerden yoksun kaldı."
                        ),
                        StageChoiceOption(
                            id = "a_mat_in_vitro",
                            title = "Kültürde Ek Süreyle Olgunlaştırılmış Yumurta",
                            scientificSummary = "Laboratuvarda yapay ortamda olgunlaştırıldığı için temel proteinleri içerir ancak enerji rezervi doğal olgunlaşmaya göre dalgalı olabilir.",
                            riskRewardHint = "Orta düzeyde bölünme ve canlılık desteği",
                            riskLevel = RiskLevel.MODERATE,
                            choicePoints = 72,
                            viabilityDelta = 0.01f,
                            luckVarianceMin = 0.85f,
                            luckVarianceMax = 1.08f,
                            isBottleneckError = false,
                            consequenceNote = "Yapay olgunlaştırma temel bölünmeyi başlattı ancak enerji dengesi sınırlı kaldı."
                        ),
                        StageChoiceOption(
                            id = "a_mat_mii",
                            title = "Bölünmeye Hazır Olgun Yumurta (Metafaz II)",
                            scientificSummary = "Gelişimini tamamlamış, yeni aktarılacak çekirdeği embriyo başlangıcına hazırlayan proteinleri yeterli düzeyde bulunduran yumurta.",
                            riskRewardHint = "Yüksek bölünme ve canlılık desteği",
                            riskLevel = RiskLevel.LOW,
                            choicePoints = 99,
                            viabilityDelta = 0.14f,
                            luckVarianceMin = 0.94f,
                            luckVarianceMax = 1.14f,
                            isBottleneckError = false,
                            consequenceNote = "Olgun yumurta sitoplazması yeni çekirdeği yeniden programlamak için uygun ortamı sundu."
                        ),
                        StageChoiceOption(
                            id = "a_mat_aged",
                            title = "Uzun Süre Bekletilmiş Geç Dönem Yumurta",
                            scientificSummary = "Zarı yumuşadığı için mikroskop altında işlemesi kolay görünse de bekleme uzadıkça sitoplazmadaki enerji üretimi zayıflamaya başlar.",
                            riskRewardHint = "Kolay işlenir ama enerji düzeyi düşebilir",
                            riskLevel = RiskLevel.HIGH,
                            choicePoints = 44,
                            viabilityDelta = -0.22f,
                            luckVarianceMin = 0.74f,
                            luckVarianceMax = 1.00f,
                            isBottleneckError = true,
                            consequenceNote = "Geç dönem yumurta hücresinde azalan enerji ve protein dengesi ilk bölünmeyi olumsuz etkiledi."
                        )
                    )
                ),
                StageDecisionStep(
                    id = "step_a_enucleation",
                    title = "Çekirdek Çıkarma (Enükleasyon) Yöntemi",
                    prompt = "A koyununun kendi çekirdeğini sitoplazmaya en az zarar vererek nasıl çıkaracaksınız?",
                    isCriticalBottleneck = false,
                    bottleneckLabel = null,
                    options = listOf(
                        StageChoiceOption(
                            id = "a_enuc_micropipette",
                            title = "İnce Mikropipet ile Hedefli Çekirdek Çıkarma",
                            scientificSummary = "Mikroskop altında ince cam uçla yalnızca yumurtanın kendi çekirdeğini alıp besleyici sitoplazmayı yüksek oranda koruma.",
                            riskRewardHint = "Sitoplazma ve organel kaybı çok azdır",
                            riskLevel = RiskLevel.LOW,
                            choicePoints = 99,
                            viabilityDelta = 0.12f,
                            luckVarianceMin = 0.92f,
                            luckVarianceMax = 1.13f,
                            consequenceNote = "Yumurta sitoplazması ve enerji üreten mitokondriler büyük ölçüde korundu."
                        ),
                        StageChoiceOption(
                            id = "a_enuc_wide_suction",
                            title = "Geniş Uçlu Pipet ile Tek Hamlede Vakumlama",
                            scientificSummary = "Hücreyi uzun süre dışarıda tutmamak için daha geniş bir pipetle çekirdeği tek seferde çekme; yanında az miktarda sitoplazma da alınabilir.",
                            riskRewardHint = "İşlemi hızlandırır, hafif sitoplazma kaybı olabilir",
                            riskLevel = RiskLevel.MODERATE,
                            choicePoints = 74,
                            viabilityDelta = 0.02f,
                            luckVarianceMin = 0.86f,
                            luckVarianceMax = 1.08f,
                            consequenceNote = "Çekirdek hızlı alındı ancak çevresinden bir miktar sitoplazma kaybı gözlendi."
                        ),
                        StageChoiceOption(
                            id = "a_enuc_mechanical",
                            title = "Dış Zar Baskısı ile Çekirdeği Uzaklaştırma",
                            scientificSummary = "Hücre zarına ekstra pipet girişi açmamak için kontrollü basınç uygulayarak çekirdek bölgesini dışarı yönlendirme.",
                            riskRewardHint = "Zaman kazandırır ama zar gerilebilir",
                            riskLevel = RiskLevel.HIGH,
                            choicePoints = 48,
                            viabilityDelta = -0.16f,
                            luckVarianceMin = 0.75f,
                            luckVarianceMax = 1.04f,
                            consequenceNote = "Uygulanan dış basınç hücre zarını zorladı ve sitoplazma hacminde düşüşe yol açtı."
                        )
                    )
                ),
                StageDecisionStep(
                    id = "step_a_dna_check",
                    title = "Kalıntı DNA Kontrolü",
                    prompt = "Çekirdek çıkarıldıktan sonra yumurtada A koyununa ait kromozom kalmadığından nasıl emin olacaksınız?",
                    isCriticalBottleneck = false,
                    bottleneckLabel = null,
                    options = listOf(
                        StageChoiceOption(
                            id = "a_dna_skip",
                            title = "Işık Stresini Önlemek İçin Doğrudan Aktarıma Geçme",
                            scientificSummary = "Hücreyi ek ışık ve boya temasından korumak amacıyla doğrulama aşamasını atlayıp hemen çekirdek transferine ilerleme.",
                            riskRewardHint = "Fazla kromozom birikme ihtimali oluşur",
                            riskLevel = RiskLevel.MODERATE,
                            choicePoints = 55,
                            viabilityDelta = -0.14f,
                            luckVarianceMin = 0.78f,
                            luckVarianceMax = 1.05f,
                            consequenceNote = "Kalıntı DNA kontrolü yapılmadığı için kromozom sayısı dengesizliği riski oluştu."
                        ),
                        StageChoiceOption(
                            id = "a_dna_pipette_inspect",
                            title = "Çıkarılan Parçayı Dışarıda Mikroskopla İnceleme",
                            scientificSummary = "Yumurta hücresini yormamak adına sadece dışarı çekilen çekirdek parçasının bütünlüğünü kontrol ederek karar verme.",
                            riskRewardHint = "Yumurtayı korur ama kalıntı riski sürebilir",
                            riskLevel = RiskLevel.MODERATE,
                            choicePoints = 75,
                            viabilityDelta = 0.02f,
                            luckVarianceMin = 0.87f,
                            luckVarianceMax = 1.09f,
                            consequenceNote = "Çıkarılan çekirdek doğrulandı ancak hücre içi küçük kalıntı olasılığı tamamen elenemedi."
                        ),
                        StageChoiceOption(
                            id = "a_dna_verify",
                            title = "Kısa Süreli Optik Kontrol ile Boşluğu Doğrulama",
                            scientificSummary = "Düşük yoğunluklu optik incelemeyle yumurta içinde kalıntı kromozom kalmadığını doğrulayarak fazla kromozom seti riskini önleme.",
                            riskRewardHint = "Sağlıklı 2n kromozom düzenini korur",
                            riskLevel = RiskLevel.LOW,
                            choicePoints = 99,
                            viabilityDelta = 0.10f,
                            luckVarianceMin = 0.95f,
                            luckVarianceMax = 1.12f,
                            consequenceNote = "Yumurtanın kendi çekirdek DNA'sından tamamen arındırıldığı doğrulandı."
                        )
                    )
                )
            )
        ),
        CloningStage(
            id = "stage_sheep_b",
            stageNumber = 2,
            title = "Aşama 2: B Koyunu (Vücut Hücresi Vericisi)",
            roleTag = "KLONLANACAK GENETİK KAYNAK",
            objective = "Kopyalanacak B koyununun tam (2n) DNA'sını taşıyan uygun bir vücut hücresi seçin ve dinlenme evresine hazırlayın.",
            chanceFactorExplanation = "Aktarılan vücut hücresi çekirdeğinin embriyonik duruma yeniden uyum sağlama hızı sonucu etkiler.",
            diagramType = VisualDiagramType.SHEEP_B_SOMATIC,
            illustrationRes = R.drawable.img_sheep_b_somatic_1797085292161,
            steps = listOf(
                StageDecisionStep(
                    id = "step_b_cell_type",
                    title = "Vücut Hücresi Seçimi",
                    prompt = "B koyunundan alınan hangi vücut hücresi yeniden programlanmaya daha elverişlidir?",
                    isCriticalBottleneck = false,
                    bottleneckLabel = null,
                    options = listOf(
                        StageChoiceOption(
                            id = "b_cell_fibroblast",
                            title = "Kulak Derisi Bağ Doku Hücresi (Fibroblast)",
                            scientificSummary = "Örneklemesi kolay ve kültürde direnci yüksek vücut hücresi; çekirdeğinin sıfırlanması biraz daha zaman gerektirir.",
                            riskRewardHint = "Dayanıklıdır, orta düzeyde uyum sağlar",
                            riskLevel = RiskLevel.MODERATE,
                            choicePoints = 78,
                            viabilityDelta = 0.04f,
                            luckVarianceMin = 0.86f,
                            luckVarianceMax = 1.09f,
                            consequenceNote = "Deri hücresi dengeli ama çekirdeğin sıfırlanması biraz daha çaba gerektiriyor."
                        ),
                        StageChoiceOption(
                            id = "b_cell_mammary",
                            title = "Genç Yetişkin Meme Bezi Epitel Hücresi",
                            scientificSummary = "Dolly deneyinde de tercih edilen, çekirdeği embriyonik gelişim genlerini açmaya daha kolay uyum sağlayabilen vücut hücresi.",
                            riskRewardHint = "Yeniden programlamaya en uygun hücre hattı",
                            riskLevel = RiskLevel.LOW,
                            choicePoints = 99,
                            viabilityDelta = 0.14f,
                            luckVarianceMin = 0.93f,
                            luckVarianceMax = 1.15f,
                            consequenceNote = "Seçilen meme bezi hücresi embriyonik gelişim genlerini açmaya yüksek uyum gösterdi."
                        ),
                        StageChoiceOption(
                            id = "b_cell_muscle",
                            title = "Erken Kültür Pasajından Kas Öncü Hücresi",
                            scientificSummary = "Enerji üretimi ve metabolizması güçlüdür ancak doku görevine bağlı gen baskılaması çekirdeği sıfırlamayı yavaşlatabilir.",
                            riskRewardHint = "Canlılığı iyidir ama genetik sıfırlama zorlaşabilir",
                            riskLevel = RiskLevel.MODERATE,
                            choicePoints = 64,
                            viabilityDelta = -0.04f,
                            luckVarianceMin = 0.82f,
                            luckVarianceMax = 1.06f,
                            consequenceNote = "Kas öncü hücresinin doku özelleşmesi nedeniyle embriyonik genlerin açılması yavaş ilerledi."
                        ),
                        StageChoiceOption(
                            id = "b_cell_senescent",
                            title = "Çok Sayıda Çoğaltılmış Uzun Pasajlı Hücre Hattı",
                            scientificSummary = "Laboratuvarda bol stok oluşturmak için defalarca bölündürülmüş hücre; sayısı fazladır ancak kromozom uçları yıpranmaya başlamıştır.",
                            riskRewardHint = "Bol hücre bulunur ama DNA yıpranması risklidir",
                            riskLevel = RiskLevel.HIGH,
                            choicePoints = 35,
                            viabilityDelta = -0.20f,
                            luckVarianceMin = 0.72f,
                            luckVarianceMax = 0.98f,
                            consequenceNote = "Uzun pasajlı hücre çekirdeği embriyonik programa geri dönmekte ciddi zorluk yaşadı."
                        )
                    )
                ),
                StageDecisionStep(
                    id = "step_b_g0_sync",
                    title = "Hücre Döngüsünü Dinlenme Evresine Alma",
                    prompt = "Vücut hücresini çekirdeksiz yumurtayla birleştirmeden önce hücre bölünme döngüsünü nasıl hazırlarsınız?",
                    isCriticalBottleneck = true,
                    bottleneckLabel = "Kritik Adım: Hücre Döngüsü Uyumu (G0 Evresi)",
                    options = listOf(
                        StageChoiceOption(
                            id = "b_sync_none",
                            title = "Yüksek Canlılıklı Aktif Bölünme Evresi (S/G2)",
                            scientificSummary = "Enerjisi ve metabolik hızı en yüksek hücreyi kullanmak amacıyla DNA eşlemesi aktifken doğrudan yumurtaya aktarım yapma.",
                            riskRewardHint = "Hücre canlı görünür ama DNA kırılmalarına yol açabilir",
                            riskLevel = RiskLevel.HIGH,
                            choicePoints = 25,
                            viabilityDelta = -0.28f,
                            luckVarianceMin = 0.70f,
                            luckVarianceMax = 0.95f,
                            isBottleneckError = true,
                            consequenceNote = "Aktif bölünen hücrenin döngüsü yumurta ile uyuşmadığı için DNA'da kırılmalar ve kromozom bozuklukları oluştu."
                        ),
                        StageChoiceOption(
                            id = "b_sync_confluent",
                            title = "Yoğun Kültürde Temas ile Doğal Yavaşlatma (G0/G1)",
                            scientificSummary = "Besini kesmeden hücrelerin kapta birbirine değerek bölünmeyi kendiliğinden yavaşlatmasını bekleme.",
                            riskRewardHint = "Yumuşak geçiş sağlar ama tüm hücreler eşzamanlı olmaz",
                            riskLevel = RiskLevel.MODERATE,
                            choicePoints = 70,
                            viabilityDelta = 0.01f,
                            luckVarianceMin = 0.85f,
                            luckVarianceMax = 1.07f,
                            isBottleneckError = false,
                            consequenceNote = "Hücrelerin büyük kısmı sakinleşti ancak tam G0 eşzamanlılığı kısmen sağlandı."
                        ),
                        StageChoiceOption(
                            id = "b_sync_g0",
                            title = "Düşük Serum Besini ile Dinlenme Evresine (G0) Alma",
                            scientificSummary = "Kültür ortamındaki büyüme besinini geçici olarak azaltıp hücreyi DNA eşlemesi durmuş sakin dinlenme evresine geçirme.",
                            riskRewardHint = "Yumurta ile tam hücre uyumu sağlar",
                            riskLevel = RiskLevel.LOW,
                            choicePoints = 99,
                            viabilityDelta = 0.16f,
                            luckVarianceMin = 0.95f,
                            luckVarianceMax = 1.15f,
                            isBottleneckError = false,
                            consequenceNote = "Dinlenme evresi sayesinde donör çekirdek ile yumurta hücresi uyum içinde birleşti."
                        )
                    )
                )
            )
        ),
        CloningStage(
            id = "stage_lab",
            stageNumber = 3,
            title = "Aşama 3: Laboratuvar Ortamı",
            roleTag = "BİRLEŞTİRME • UYARI • EMBRİYO KÜLTÜRÜ",
            objective = "A yumurtası ile B vücut hücresini birleştirin, bölünmeyi başlatın ve embriyoyu laboratuvar ortamında büyütün.",
            chanceFactorExplanation = "Hücre kaynaşma verimi ve erken embriyonik mitoz bölünmelerdeki doğal dalgalanmalar şansı belirler.",
            diagramType = VisualDiagramType.LAB_CULTURE,
            illustrationRes = R.drawable.img_lab_hero_1797085290481,
            steps = listOf(
                StageDecisionStep(
                    id = "step_lab_fusion",
                    title = "Birleştirme ve Bölünmeyi Başlatma",
                    prompt = "Çekirdeksiz yumurta ile vücut hücresini kaynaştırıp ilk mitoz bölünmeyi nasıl başlatacaksınız?",
                    isCriticalBottleneck = false,
                    bottleneckLabel = null,
                    options = listOf(
                        StageChoiceOption(
                            id = "lab_fus_high_volt",
                            title = "Tek Seferde Güçlü Akımla Hızlı Kaynaştırma",
                            scientificSummary = "Zarların aynı anda kesin biçimde birleşmesini garantilemek için kısa ama yoğun voltajlı elektrik darbesi uygulama.",
                            riskRewardHint = "Kaynaşma hızlıdır ama zar geçirgenliği zorlanabilir",
                            riskLevel = RiskLevel.HIGH,
                            choicePoints = 42,
                            viabilityDelta = -0.18f,
                            luckVarianceMin = 0.74f,
                            luckVarianceMax = 1.03f,
                            consequenceNote = "Yoğun voltaj hücre zarına zarar vererek embriyonun canlılığını düşürdü."
                        ),
                        StageChoiceOption(
                            id = "lab_fus_chem_only",
                            title = "Yalnızca Kimyasal Zar Kaynaştırıcı Kullanımı",
                            scientificSummary = "Elektrik darbesinden kaynaklanabilecek zar stresini önlemek için yalnızca kimyasal birleştirici çözelti ile kaynaştırma.",
                            riskRewardHint = "Zarı korur ama çekirdek uyarımı gecikebilir",
                            riskLevel = RiskLevel.MODERATE,
                            choicePoints = 60,
                            viabilityDelta = -0.05f,
                            luckVarianceMin = 0.80f,
                            luckVarianceMax = 1.06f,
                            consequenceNote = "Kimyasal birleştirme zarı korudu ancak bölünme sinyali zayıf kaldığı için başlangıç gecikti."
                        ),
                        StageChoiceOption(
                            id = "lab_fus_delayed",
                            title = "Orta Voltajlı Elektrik ve Doğal Bekleme",
                            scientificSummary = "Ek kimyasal ajan eklemeden ölçülü tek elektrik uyarısıyla kaynaştırma yapıp hücrenin kendiliğinden bölünmeye girmesini bekleme.",
                            riskRewardHint = "Orta düzeyde bölünme başlangıcı",
                            riskLevel = RiskLevel.MODERATE,
                            choicePoints = 74,
                            viabilityDelta = 0.02f,
                            luckVarianceMin = 0.84f,
                            luckVarianceMax = 1.09f,
                            consequenceNote = "Embriyo ilk bölünmeye yavaş girdi ancak gelişim şansını korudu."
                        ),
                        StageChoiceOption(
                            id = "lab_fus_balanced",
                            title = "Ölçülü Çift Elektrik Uyarısı + Kalsiyum Aktivasyonu",
                            scientificSummary = "Zarlara zarar vermeyen dengeli elektrik darbesiyle kaynaştırma ve kalsiyum sinyaliyle bölünmeyi düzenli başlatma.",
                            riskRewardHint = "Sperm olmadan ilk mitoz bölünmeyi başlatır",
                            riskLevel = RiskLevel.LOW,
                            choicePoints = 99,
                            viabilityDelta = 0.14f,
                            luckVarianceMin = 0.93f,
                            luckVarianceMax = 1.14f,
                            consequenceNote = "Hücre zarları güvenle kaynaştı ve embriyonun ilk mitoz bölünmesi düzenli başladı."
                        )
                    )
                ),
                StageDecisionStep(
                    id = "step_lab_incubator",
                    title = "Embriyo Büyütme (İnkübatör) Koşulları",
                    prompt = "Embriyonun birkaç gün boyunca bölünüp gelişeceği laboratuvar kabini koşullarını seçin.",
                    isCriticalBottleneck = false,
                    bottleneckLabel = null,
                    options = listOf(
                        StageChoiceOption(
                            id = "lab_inc_optimal",
                            title = "38.5°C Düşük Oksijen (%5) ve Özel Embriyo Sıvısı",
                            scientificSummary = "Anne rahmindeki doğal gaz oranını ve aminoasit dengesini taklit ederek hücre stresini azaltan embriyo kültür ortamı.",
                            riskRewardHint = "Embriyonun sağlıklı bölünmesini destekler",
                            riskLevel = RiskLevel.LOW,
                            choicePoints = 99,
                            viabilityDelta = 0.14f,
                            luckVarianceMin = 0.94f,
                            luckVarianceMax = 1.15f,
                            consequenceNote = "Uygun sıcaklık ve besin ortamı sayesinde embriyo çok hücreli aşamaya güçlü ilerledi."
                        ),
                        StageChoiceOption(
                            id = "lab_inc_general",
                            title = "38.5°C Standart İnkübatör ve Genel Kültür Sıvısı",
                            scientificSummary = "Vücut sıcaklığı korunur ancak rutin laboratuvar gaz oranı ve genel besin sıvısı ileri embriyo bölünmelerinde verimi sınırlayabilir.",
                            riskRewardHint = "Dengeli ama orta düzey büyüme sağlar",
                            riskLevel = RiskLevel.MODERATE,
                            choicePoints = 74,
                            viabilityDelta = 0.02f,
                            luckVarianceMin = 0.86f,
                            luckVarianceMax = 1.08f,
                            consequenceNote = "Embriyo bölünmeye devam etti ancak büyüme hızı orta düzeyde seyretti."
                        ),
                        StageChoiceOption(
                            id = "lab_inc_standard",
                            title = "Yüksek Oksijenli (%20) ve Yoğun Glikozlu Ortam",
                            scientificSummary = "Hücrelerin enerji üretimini artırmak için daha fazla oksijen ve yoğun şeker içeren hızlı büyüme çözeltisi kullanma.",
                            riskRewardHint = "Enerji sağlar ama oksidatif stres oluşturabilir",
                            riskLevel = RiskLevel.HIGH,
                            choicePoints = 45,
                            viabilityDelta = -0.17f,
                            luckVarianceMin = 0.76f,
                            luckVarianceMax = 1.02f,
                            consequenceNote = "Yüksek oksijen ve yoğun şeker erken embriyoda metabolik stres yaratarak bölünmeyi yavaşlattı."
                        )
                    )
                )
            )
        ),
        CloningStage(
            id = "stage_sheep_c",
            stageNumber = 4,
            title = "Aşama 4: C Koyunu (Taşıyıcı Anne)",
            roleTag = "RAHME YERLEŞME • GEBELİK • DOĞUM",
            objective = "Gelişen embriyoyu döngüsü uyumlu taşıyıcı anneye aktarın ve gebeliği takip edin.",
            chanceFactorExplanation = "Embriyonun rahme tutunması, plasenta gelişimi ve doğum sürecindeki biyolojik şans sonucu belirler.",
            diagramType = VisualDiagramType.SHEEP_C_SURROGATE,
            illustrationRes = null,
            steps = listOf(
                StageDecisionStep(
                    id = "step_c_estrus",
                    title = "Taşıyıcı Koyunun Üreme Döngüsü Uyumu",
                    prompt = "Embriyonun rahme tutunabilmesi için hangi taşıyıcı koyunu seçeceksiniz?",
                    isCriticalBottleneck = true,
                    bottleneckLabel = "Kritik Adım: Taşıyıcı Anne Rahim Uyumu",
                    options = listOf(
                        StageChoiceOption(
                            id = "c_estrus_synced",
                            title = "Embriyo Günüyle Eşzamanlı Genç-Sağlıklı Taşıyıcı",
                            scientificSummary = "Üreme döngüsü ve hormon seviyesi embriyonun gelişim günüyle birebir eşleştirilmiş sağlıklı taşıyıcı koyun.",
                            riskRewardHint = "Rahme tutunma ihtimalini artırır",
                            riskLevel = RiskLevel.LOW,
                            choicePoints = 99,
                            viabilityDelta = 0.16f,
                            luckVarianceMin = 0.94f,
                            luckVarianceMax = 1.16f,
                            isBottleneckError = false,
                            consequenceNote = "Taşıyıcı annenin rahmi embriyonun tutunmasına uygun hormon dengesine sahipti."
                        ),
                        StageChoiceOption(
                            id = "c_estrus_offset",
                            title = "1 Gün Farklı Üreme Döngüsüne Sahip Taşıyıcı",
                            scientificSummary = "Genel sağlık durumu iyi olan ancak hormon takvimi embriyonun gelişim günüyle yaklaşık 24 saat fark gösteren taşıyıcı.",
                            riskRewardHint = "Kısmi tutunma şansı sunar",
                            riskLevel = RiskLevel.MODERATE,
                            choicePoints = 72,
                            viabilityDelta = 0.02f,
                            luckVarianceMin = 0.85f,
                            luckVarianceMax = 1.07f,
                            isBottleneckError = false,
                            consequenceNote = "Küçük hormon zamanlama farkı nedeniyle embriyonun rahme yerleşmesi ek süre aldı."
                        ),
                        StageChoiceOption(
                            id = "c_estrus_mismatch",
                            title = "Fiziksel Dayanıklılığı Yüksek Yetişkin Taşıyıcı",
                            scientificSummary = "Doğal direnci yüksek ve iri yapılı olduğu için tercih edilen ancak üreme döngüsü embriyo evresine göre ayarlanmamış taşıyıcı koyun.",
                            riskRewardHint = "Güçlü yapılıdır ama rahim uyumu düşük olabilir",
                            riskLevel = RiskLevel.HIGH,
                            choicePoints = 22,
                            viabilityDelta = -0.32f,
                            luckVarianceMin = 0.68f,
                            luckVarianceMax = 0.95f,
                            isBottleneckError = true,
                            consequenceNote = "Üreme döngüsü embriyo evresiyle uyuşmadığı için rahim duvarı embriyoyu kabul edemedi."
                        )
                    )
                ),
                StageDecisionStep(
                    id = "step_c_transfer",
                    title = "Embriyo Aktarım Planı",
                    prompt = "Taşıyıcı C koyununun rahmine embriyoyu hangi yöntemle aktaracaksınız?",
                    isCriticalBottleneck = false,
                    bottleneckLabel = null,
                    options = listOf(
                        StageChoiceOption(
                            id = "c_trans_excessive",
                            title = "Sayısal Şansı Artırmak İçin 5+ Embriyo Aktarımı",
                            scientificSummary = "En az birinin tutunma olasılığını artırmak amacıyla aynı anda beş veya daha fazla embriyoyu rahme yerleştirme.",
                            riskRewardHint = "Tutunma sayısını zorlar ama besin rekabeti doğurur",
                            riskLevel = RiskLevel.HIGH,
                            choicePoints = 40,
                            viabilityDelta = -0.18f,
                            luckVarianceMin = 0.74f,
                            luckVarianceMax = 1.01f,
                            consequenceNote = "Çok sayıda embriyo rahimde besin ve alan rekabeti oluşturarak gebeliği zorlaştırdı."
                        ),
                        StageChoiceOption(
                            id = "c_trans_three",
                            title = "Orta Düzeyde 3 Embriyo ile Denge Transferi",
                            scientificSummary = "Tek embriyoda yaşanabilecek kayıp riskini azaltmak için seçilmiş üç embriyoyu birlikte aktarma.",
                            riskRewardHint = "Dengeli ama plasenta alanı paylaşımı gerektirir",
                            riskLevel = RiskLevel.MODERATE,
                            choicePoints = 74,
                            viabilityDelta = 0.02f,
                            luckVarianceMin = 0.86f,
                            luckVarianceMax = 1.08f,
                            consequenceNote = "Üçlü aktarım tutunmayı destekledi ancak rahim içi besin paylaşımını artırdı."
                        ),
                        StageChoiceOption(
                            id = "c_trans_optimal",
                            title = "Seçilmiş 1–2 Sağlıklı Embriyonun Hassas Transferi",
                            scientificSummary = "Bölünme kalitesi gözlenmiş 1–2 sağlıklı embriyonun rahimde yeterli besin ve alan kalacak biçimde yerleştirilmesi.",
                            riskRewardHint = "Sağlıklı gebelik gelişimini destekler",
                            riskLevel = RiskLevel.LOW,
                            choicePoints = 99,
                            viabilityDelta = 0.12f,
                            luckVarianceMin = 0.93f,
                            luckVarianceMax = 1.14f,
                            consequenceNote = "Rahimde dengeli gelişim için yeterli besin ve plasenta alanı sağlandı."
                        )
                    )
                )
            )
        )
    )

    fun buildRandomizedStages(random: Random = Random.Default): List<CloningStage> {
        val mixedStages = stages.map { stage ->
            val shuffledSteps = stage.steps.map { step ->
                step.copy(options = step.options.shuffled(random))
            }.toMutableList()

            // Within every stage, ensure optimal choices are NOT all at top (0) and NOT all at bottom (lastIndex)
            if (shuffledSteps.size >= 2) {
                val bestPositions = shuffledSteps.map { step ->
                    val maxPts = step.options.maxOf { it.choicePoints }
                    step.options.indexOfFirst { it.choicePoints == maxPts }
                }
                val worstPositions = shuffledSteps.map { step ->
                    val minPts = step.options.minOf { it.choicePoints }
                    step.options.indexOfFirst { it.choicePoints == minPts }
                }

                val allBestAtTop = bestPositions.all { it == 0 }
                val allBestAtBottom = bestPositions.withIndex().all { (idx, pos) ->
                    pos == shuffledSteps[idx].options.lastIndex
                }
                val allWorstAtBottom = worstPositions.withIndex().all { (idx, pos) ->
                    pos == shuffledSteps[idx].options.lastIndex
                }

                if (allBestAtTop || allWorstAtBottom) {
                    val stepIdxToAdjust = random.nextInt(shuffledSteps.size)
                    val targetStep = shuffledSteps[stepIdxToAdjust]
                    if (targetStep.options.size > 1) {
                        val bestOpt = targetStep.options.maxBy { it.choicePoints }
                        val others = targetStep.options.filter { it.id != bestOpt.id }.shuffled(random)
                        val newSlot = (1 until targetStep.options.size).random(random)
                        shuffledSteps[stepIdxToAdjust] = targetStep.copy(
                            options = placeStageOptionAt(bestOpt, others, newSlot)
                        )
                    }
                } else if (allBestAtBottom) {
                    val stepIdxToAdjust = random.nextInt(shuffledSteps.size)
                    val targetStep = shuffledSteps[stepIdxToAdjust]
                    if (targetStep.options.size > 1) {
                        val bestOpt = targetStep.options.maxBy { it.choicePoints }
                        val others = targetStep.options.filter { it.id != bestOpt.id }.shuffled(random)
                        val newSlot = (0 until targetStep.options.lastIndex).random(random)
                        shuffledSteps[stepIdxToAdjust] = targetStep.copy(
                            options = placeStageOptionAt(bestOpt, others, newSlot)
                        )
                    }
                }
            }

            stage.copy(steps = shuffledSteps)
        }

        // Across all 4 stages combined, guarantee a healthy mix of top and non-top optimal positions
        val allSteps = mixedStages.flatMap { it.steps }
        val topBestCount = allSteps.count { step ->
            val maxPts = step.options.maxOf { it.choicePoints }
            step.options.indexOfFirst { it.choicePoints == maxPts } == 0
        }
        val bottomWorstCount = allSteps.count { step ->
            val minPts = step.options.minOf { it.choicePoints }
            step.options.indexOfFirst { it.choicePoints == minPts } == step.options.lastIndex
        }

        if (topBestCount == allSteps.size || bottomWorstCount == allSteps.size) {
            return mixedStages.mapIndexed { sIdx, stage ->
                if (sIdx % 2 == 1) {
                    stage.copy(steps = stage.steps.map { it.copy(options = it.options.reversed()) })
                } else stage
            }
        }

        return mixedStages
    }

    private fun placeStageOptionAt(
        bestOption: StageChoiceOption,
        others: List<StageChoiceOption>,
        targetIndex: Int
    ): List<StageChoiceOption> {
        val total = others.size + 1
        val clamped = targetIndex.coerceIn(0, total - 1)
        val result = ArrayList<StageChoiceOption>(total)
        var cursor = 0
        for (i in 0 until total) {
            if (i == clamped) {
                result.add(bestOption)
            } else {
                result.add(others[cursor++])
            }
        }
        return result
    }
}
