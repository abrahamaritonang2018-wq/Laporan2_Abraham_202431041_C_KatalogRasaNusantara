# Cinta Rasa Nusantara

Aplikasi katalog kuliner khas Indonesia berbasis Android yang dibangun menggunakan Kotlin dan ViewBinding (`com.example.laporan2_abraham_202431041_c`). Aplikasi menampilkan 8 hidangan Nusantara dengan pergantian tampilan *List* dan *Grid*, halaman detail kuliner, serta halaman profil praktikan.

## Fitur Utama
- **Splash Screen**: Menampilkan logo dan nama aplikasi dengan animasi *fade-in* dan *scale* selama 2,5 detik (`SplashActivity`).
- **Katalog Kuliner (List & Grid)**: Menampilkan 8 menu kuliner Nusantara menggunakan `RecyclerView` dan `CardView` dengan tombol pengubah tata letak antara `LinearLayoutManager` (Mode List) dan `GridLayoutManager` 2 kolom (Mode Grid).
- **Detail Kuliner**: Menampilkan gambar, nama hidangan, kategori/asal daerah, estimasi harga, dan deskripsi lengkap di dalam `ScrollView` (`DetailFragment`).
- **Navigasi Bawah & Profil**: Perpindahan antara tab **Katalog** dan **Profil** menggunakan `BottomNavigationView` (`MainActivity` dan `ProfileFragment`).

## Daftar Menu Kuliner
| Hidangan | Kategori / Asal | Estimasi Harga |
| :--- | :--- | :--- |
| Rendang Daging Sapi | Sumatera Barat • Hidangan Utama | Rp35.000 - Rp55.000 |
| Sate Ayam Madura | Jawa Timur • Bakar & Panggang | Rp20.000 - Rp30.000 |
| Gudeg Jogja | DI Yogyakarta • Hidangan Tradisional | Rp22.000 - Rp38.000 |
| Soto Betawi | DKI Jakarta • Berkuah | Rp28.000 - Rp45.000 |
| Pempek Palembang | Sumatera Selatan • Camilan & Utama | Rp18.000 - Rp35.000 |
| Rawon Surabaya | Jawa Timur • Berkuah | Rp27.000 - Rp42.000 |
| Nasi Liwet Solo | Jawa Tengah • Hidangan Nasi | Rp18.000 - Rp30.000 |
| Ayam Betutu | Bali • Hidangan Rempah | Rp30.000 - Rp55.000 |

## Tampilan Aplikasi
| Splash Screen | Katalog (List) | Katalog (Grid) | Detail Kuliner | Profil |
| :---: | :---: | :---: | :---: | :---: |
| ![Splash Screen](Screenshoot/Splash.png) | ![Mode List](Screenshoot/Home_List.png) | ![Mode Grid](Screenshoot/Home_Grid.png) | ![Detail Kuliner](Screenshoot/Detail.png) | ![Profil](Screenshoot/Profile.png) |

## Spesifikasi & Teknologi
- **Bahasa**: Kotlin (JVM target `1.8`)
- **SDK**: `minSdk 30`, `compileSdk 34`, `targetSdk 34`
- **UI & Arsitektur**: XML Layout, ViewBinding, Material Components (`1.9.0`), `ConstraintLayout` (`2.1.4`), `Fragment` (`fragment-ktx:1.3.2`), `RecyclerView` (`1.3.1`), `CardView` (`1.0.0`)

## Struktur Kode Utama
```text
app/src/main/java/com/example/laporan2_abraham_202431041_c/
├── activity/
│   ├── MainActivity.kt
│   └── SplashActivity.kt
├── adapter/
│   └── KulinerAdapter.kt
├── fragment/
│   ├── DetailFragment.kt
│   ├── HomeFragment.kt
│   └── ProfileFragment.kt
└── model/
    └── KulinerItem.kt
