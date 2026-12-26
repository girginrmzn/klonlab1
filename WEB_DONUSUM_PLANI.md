# Klonlama Laboratuvarı Web Uygulaması — Eksiksiz Dönüşüm ve Veri Aktarım Planı

Bu dosya, mevcut **Android (Kotlin / Jetpack Compose)** projesindeki tüm ekranları, oyun motorlarını, veri setlerini, ses/görsel dosyalarını ve temaları **yeni bir Web Uygulaması (React + TypeScript + Vite + Tailwind CSS)** projesine kayıpsız taşımak için hazırlanmıştır.

- **Toplam ses dosyası:** 15 MP3 (`app/src/main/res/raw/` → `public/audio/`, ~4,7 MB)
- **Toplam görsel:** 6 JPG (`app/src/main/res/drawable/` → `public/images/`)
- **Toplam font:** 3 TTF (`app/src/main/res/font/` → `public/fonts/`)
- **Soru bankası:** 60 soru (20 Kolay + 20 Orta + 10 Zor + 10 Doğru/Yanlış)
- **Simülasyon:** 4 aşama, 9 karar adımı
- **Video ders & Reels:** 14 sesli ders, 50 sahne, 50 Cep Bilgi Reels kartı
- **Klon Atölyesi:** 8 tür, 32 sitoplazma, 29 verici hücre, 5 hata nedeni
- **Eşleştirme oyunu:** 12 kavram (tur başına 8)
- **Oyunlaştırma:** 5 rütbe, 12 rozet, günlük seri, `localStorage` (`klonlab_gamification_v1`)
- **Temalar:** 7 tema paleti (4 açık, 3 koyu)

## Hızlı Dosya Eşleme

1. `app/src/main/res/raw/*.mp3` → `public/audio/*.mp3`
   - `audio_01_dolly.mp3` (144528 ms)
   - `audio_02_sheep_a.mp3` (50064 ms)
   - `audio_03_sheep_b.mp3` (47448 ms)
   - `audio_04_lab.mp3` (41784 ms)
   - `audio_05_sheep_c.mp3` (30048 ms)
   - `audio_06_cloning.mp3` (29808 ms)
   - `audio_07_dna.mp3` (28368 ms)
   - `audio_08_enucleation.mp3` (28368 ms)
   - `audio_09_g0.mp3` (28968 ms)
   - `audio_10_mtdna.mp3` (31320 ms)
   - `audio_11_twins.mp3` (25488 ms)
   - `audio_12_therapeutic.mp3` (25680 ms)
   - `audio_13_engineering.mp3` (26472 ms)
   - `audio_14_environment.mp3` (28200 ms)
   - `audio_intro_walkthrough.mp3` (~44.5 sn)
2. `app/src/main/res/drawable/` → `public/images/`
   - `img_lab_hero_1797085290481.jpg`
   - `img_sheep_a_oocyte_1797085291545.jpg`
   - `img_sheep_b_somatic_1797085292161.jpg`
   - `img_clone_lamb_victory_1797085290841.jpg`
   - `img_klonlab_play_logo.jpg`
   - `clone_app_icon_1797085289186.jpg`
3. `app/src/main/res/font/` → `public/fonts/`
   - `space_grotesk.ttf`
   - `plus_jakarta_sans.ttf`
   - `jetbrains_mono.ttf`
4. `app/src/main/java/com/example/data/*.kt` → `src/data/*.ts`
5. `app/src/main/java/com/example/engine/*.kt` → `src/engine/*.ts`
6. `app/src/main/java/com/example/ui/theme/Color.kt` → `src/theme/themes.ts`

## Önemli Dönüşüm Notları

- **Android Widget (`KlonLabWidgetProvider`):** Web'de PWA (`manifest.json`) + ana sayfa canlı istatistik kartına dönüştürün.
- **Sürükle-Bırak (Klon Atölyesi):** Pointer Events API ile hem fare hem dokunmatik uyumlu yapın.
- **Otomatik ses oynatma:** Tarayıcı kuralları gereği ilk açılış tanıtım videosunda sesli başlatma butonu sunun.
- **Canvas sahneleri:** 26 `VisualDiagramType` ve 25 `VideoVisualSceneType` çizimini HTML5 `<canvas>` veya SVG bileşenlerine taşıyın.
- **Biyolojik gerçeklik kuralı:** Simülasyon bileşik skoru ve aşama hayatta kalma ihtimali maksimum **%99** ile sınırlıdır.
- **Test eşliği:** `app/src/test/java/com/example/CloningEngineTest.kt` dosyasındaki senaryoları Vitest ile doğrulayın.
