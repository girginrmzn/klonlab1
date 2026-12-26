package com.example.data

import kotlin.random.Random

enum class SheepRoleTarget(
    val badge: String,
    val title: String,
    val shortSubtitle: String,
    val analogyHint: String
) {
    SHEEP_A(
        badge = "A",
        title = "A Koyunu",
        shortSubtitle = "Yumurta Vericisi",
        analogyHint = "Boş mutfak"
    ),
    SHEEP_B(
        badge = "B",
        title = "B Koyunu",
        shortSubtitle = "DNA Vericisi",
        analogyHint = "Tarif kitabı"
    ),
    SHEEP_C(
        badge = "C",
        title = "C Koyunu",
        shortSubtitle = "Taşıyıcı Anne",
        analogyHint = "Sıcak sera"
    )
}

data class SheepMatchItem(
    val id: String,
    val conceptTitle: String,
    val clue: String,
    val target: SheepRoleTarget,
    val explanation: String
)

object SheepMatchingData {
    val allItems: List<SheepMatchItem> = listOf(
        // A Koyunu (Yumurta Vericisi)
        SheepMatchItem(
            id = "m_a_cytoplasm",
            conceptTitle = "Besleyici Sitoplazma",
            clue = "Embriyonun ilk bölünmeleri için gerekli ortamı sağlar.",
            target = SheepRoleTarget.SHEEP_A,
            explanation = "Sitoplazma yumurtadan gelir; yani A koyunundan sağlanır."
        ),
        SheepMatchItem(
            id = "m_a_enucleation",
            conceptTitle = "Çekirdeği Çıkarılan Hücre",
            clue = "Mikropipetle kendi DNA’sı boşaltılan alıcı yumurta.",
            target = SheepRoleTarget.SHEEP_A,
            explanation = "Enükleasyon işlemi A koyunundan alınan yumurta hücresine uygulanır."
        ),
        SheepMatchItem(
            id = "m_a_mtdna",
            conceptTitle = "Mitokondriyal DNA (mtDNA)",
            clue = "Hücrenin enerji pillerinde kalan küçük DNA payı (~%1).",
            target = SheepRoleTarget.SHEEP_A,
            explanation = "Çekirdek çıkarılsa da yumurta içindeki mitokondriler A koyunundan kalır."
        ),
        SheepMatchItem(
            id = "m_a_kitchen",
            conceptTitle = "Donanımlı Boş Mutfak",
            clue = "İçinde eski tarif çıkarılmış, yeni tarifi bekleyen ortam.",
            target = SheepRoleTarget.SHEEP_A,
            explanation = "A koyununun çekirdeksiz yumurtası, embriyoyu başlatan boş mutfak gibidir."
        ),

        // B Koyunu (DNA / Vücut Hücresi Vericisi)
        SheepMatchItem(
            id = "m_b_nuclear_dna",
            conceptTitle = "Çekirdek DNA’sı (~%99)",
            clue = "Doğan kuzunun kime benzeyeceğini belirleyen ana şifre.",
            target = SheepRoleTarget.SHEEP_B,
            explanation = "Klon kuzunun genetik kopyası olduğu canlı, çekirdek DNA’sını veren B koyunudur."
        ),
        SheepMatchItem(
            id = "m_b_mammary",
            conceptTitle = "Meme Bezi Hücresi (2n)",
            clue = "Dolly’de kullanılan yetişkin vücut (somatik) hücresi.",
            target = SheepRoleTarget.SHEEP_B,
            explanation = "Yetişkin beyaz yüzlü B koyunundan alınan 2n vücut hücresi kullanıldı."
        ),
        SheepMatchItem(
            id = "m_b_g0",
            conceptTitle = "G0 Dinlenme Evresi",
            clue = "Besin azaltılarak bölünmesi durdurulan verici hücre.",
            target = SheepRoleTarget.SHEEP_B,
            explanation = "B koyununun vücut hücresi aktarım öncesi G0 evresine alınır."
        ),
        SheepMatchItem(
            id = "m_b_recipe",
            conceptTitle = "Ana Tarif Kitabı",
            clue = "Tüy rengi ve vücut planının yazılı olduğu tam plan.",
            target = SheepRoleTarget.SHEEP_B,
            explanation = "Tam DNA planını (tarif kitabını) B koyununun çekirdeği sağlar."
        ),

        // C Koyunu (Taşıyıcı Anne)
        SheepMatchItem(
            id = "m_c_gestation",
            conceptTitle = "148 Günlük Gebelik",
            clue = "Embriyonun rahimde güvenle büyüyüp doğduğu süreç.",
            target = SheepRoleTarget.SHEEP_C,
            explanation = "Embriyo C koyununun rahmine aktarılır ve yaklaşık 148 gün gelişir."
        ),
        SheepMatchItem(
            id = "m_c_zero_dna",
            conceptTitle = "Sıfır DNA Katkısı",
            clue = "Yavruyu doğurur ama genetik olarak katkısı yoktur.",
            target = SheepRoleTarget.SHEEP_C,
            explanation = "Taşıyıcı anne olan C koyunu kuzuya çekirdek veya mtDNA vermez."
        ),
        SheepMatchItem(
            id = "m_c_uterus",
            conceptTitle = "Rahim & Beslenme Desteği",
            clue = "Embriyonun tutunduğu ve korunduğu güvenli ortam.",
            target = SheepRoleTarget.SHEEP_C,
            explanation = "C koyunu embriyonun tutunup büyümesi için gebelik ortamını sağlar."
        ),
        SheepMatchItem(
            id = "m_c_greenhouse",
            conceptTitle = "Sıcak Sera Benzetmesi",
            clue = "Tohumu büyütür ama tohumun türünü değiştirmez.",
            target = SheepRoleTarget.SHEEP_C,
            explanation = "Taşıyıcı C koyunu tohumun (DNA’nın) genini değiştirmeyen sıcak sera gibidir."
        )
    )

    fun buildShuffledRound(random: Random = Random.Default, size: Int = 8): List<SheepMatchItem> {
        val byRole = SheepRoleTarget.entries.map { role ->
            allItems.filter { it.target == role }.shuffled(random)
        }
        val guaranteed = mutableListOf<SheepMatchItem>()
        // Guarantee at least 2 items per sheep role (6), then fill remaining cleanly
        byRole.forEach { list -> guaranteed += list.take(2) }
        val remainingPool = byRole.flatMap { it.drop(2) }.shuffled(random)
        guaranteed += remainingPool.take((size - guaranteed.size).coerceAtLeast(0))
        return guaranteed.shuffled(random)
    }
}
