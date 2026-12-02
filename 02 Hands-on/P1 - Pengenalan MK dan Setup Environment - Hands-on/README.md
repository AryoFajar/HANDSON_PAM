# Hands-on Pertemuan 1 — Pengenalan Kotlin Multiplatform & Setup Environment

Proyek Kotlin Multiplatform (KMP) + Compose Multiplatform untuk 3 latihan praktikum Pertemuan 1 (IF25-22017 — Pengembangan Aplikasi Mobile, ITERA).

Berbeda dari `Kotlin Dasar/`, folder ini adalah proyek KMP **sungguhan**: satu modul `composeApp` dengan source set `commonMain` (kode bersama), `androidMain`, `iosMain`, dan `desktopMain` — persis seperti struktur yang dijelaskan di slide `P1 - Pengenalan MK dan Setup Environment.pdf` (hal. 18).

## Capaian Pembelajaran

- Memahami konsep dan arsitektur Kotlin Multiplatform (commonMain/androidMain/iosMain/desktopMain)
- Berhasil setup development environment (Android Studio + KMP Plugin + JDK 17)
- Menerapkan pola `expect`/`actual` untuk kode yang berbeda per platform
- Menggunakan `remember`/`mutableStateOf` untuk state management dasar di Compose
- Menyusun UI dasar dengan `Column`, `Row`, `Card`, dan `Modifier`

## Cara Menjalankan

1. Pastikan Android Studio + **Kotlin Multiplatform plugin** sudah terinstall (lihat slide P1 hal. 20-21 jika belum).
2. Proyek ini menggunakan **Gradle Wrapper 8.9**, **JDK 17**, Kotlin 2.1.0, dan Android Gradle Plugin 8.7.3. Di Android Studio, buka `File > Settings > Build, Execution, Deployment > Build Tools > Gradle`: pilih distribusi **Wrapper** dan **Gradle JDK 17**. `JAVA_HOME` terminal juga harus menunjuk ke JDK 17.
3. Buka folder **"P1 - Pengenalan MK dan Setup Environment - Hands-on"** ini di Android Studio (`File > Open`) sebagai proyek terpisah, lalu tunggu Gradle sync selesai (unduhan pertama kali bisa memakan waktu, perlu koneksi internet stabil).
4. Pilih salah satu run configuration:
   - **Android** — pilih configuration `composeApp`, pilih emulator/device, klik ▶️ (atau `./gradlew :composeApp:installDebug`).
   - **Desktop** — jalankan `./gradlew :composeApp:run` dari terminal (paling cepat untuk coba-coba tanpa emulator).
   - **iOS** *(khusus Mac + Xcode)* — proyek ini **tidak menyertakan** folder `iosApp/` (proyek Xcode) karena keterbatasan lingkungan pembuatan. Untuk mencoba di iOS: buat proyek baru lewat [kmp.jetbrains.com](https://kmp.jetbrains.com) (Metode 1 di slide hal. 22), lalu salin isi `composeApp/src/` dari folder ini ke proyek barumu.
5. Di `App.kt`, kamu akan melihat menu untuk berpindah antara Latihan 1-3 (menu ini pakai state sederhana, bukan Navigation Component — itu materi Pertemuan 5).
6. Buka file di `composeApp/src/commonMain/kotlin/.../latihan/`, lengkapi bagian `TODO`, lalu jalankan ulang untuk melihat hasilnya.

## Daftar Latihan

### 1. `Handson1PlatformInfo.kt` — Expect/Actual
Lengkapi `getGreetingMessage()` agar menampilkan pesan sapaan yang menyebutkan nama platform (`getPlatformName()`), yang nilainya berbeda tergantung platform (Android/iOS/Desktop) berkat pola `expect`/`actual`.

- **Konsep:** `expect fun` (commonMain), `actual fun` (androidMain/iosMain/desktopMain).

### 2. `Handson2Counter.kt` — State & Recomposition
Implementasikan counter sederhana dengan tombol `+`/`-` menggunakan `remember { mutableStateOf(0) }`.

- **Konsep:** `remember`, `mutableStateOf`, recomposition, property delegate `by`.

### 3. `Handson3ProfileCard.kt` — Layout Dasar
Susun kartu profil (nama, NIM, platform) menggunakan `Card`, `Column`, `Row`, dan `Modifier`.

- **Catatan:** fungsi ini sengaja belum menampilkan apa-apa selain placeholder sebelum semua TODO dilengkapi.
- **Konsep:** `Card`, layout composable (`Column`/`Row`), `Modifier` yang chainable.

## Troubleshooting

Diambil dari slide P1 hal. 28, plus tambahan untuk hands-on ini:

### Build Windows: Unable to delete directory

Jika Gradle berulang kali gagal menghapus folder seperti `dexBuilderDebug/out` atau `packageDebug/tmp`, output build dapat dialihkan ke folder lokal di luar OneDrive. Ini menghindari pemakaian folder output yang sama dengan folder sinkronisasi; proses pengunci file tetap perlu diperiksa jika error berlanjut.

Proyek mendukung properti opsional berikut di `local.properties` (gunakan path absolut sesuai komputer):

```properties
build.outputRoot=C:/Users/<user>/AppData/Local/GradleBuilds/handson-p1
```

Output modul Android, termasuk APK, kemudian berada di `<build.outputRoot>/composeApp/`; APK debug berada di `outputs/apk/debug/`. Kode sumber tetap berada di folder proyek. `local.properties` tidak di-commit, sehingga pengaturan ini hanya berlaku pada komputer lokal. Tanpa properti ini, Gradle memakai lokasi `build/` bawaan.

Setelah mengubah lokasi output, hentikan build yang berjalan dan pilih **File > Sync Project with Gradle Files** agar Android Studio membaca lokasi APK yang baru. Untuk memeriksa pembersihan dan build:

```powershell
.\gradlew.bat --stop
.\gradlew.bat clean :composeApp:assembleDebug
```

Lokasi output diatur menggunakan `layout.buildDirectory` ([dokumentasi Gradle](https://docs.gradle.org/current/userguide/working_with_files.html)).

### Gradle sync: dependency cache may be corrupt

Pesan ini adalah saran umum Android Studio. Periksa baris error di atasnya sebelum menghapus cache.

Jika error utamanya `Unable to load class 'org.gradle.api.internal.plugins.DefaultArtifactPublicationSet'`, periksa versi Gradle: Kotlin 2.1.0/Compose 1.7.3 pada proyek ini gagal saat dijalankan dengan Gradle 9.x. Gunakan wrapper **8.9** yang disertakan, serta **JDK 17**. AGP 8.7.x menggunakan Gradle 8.9 dan JDK 17 sebagai versi default ([dokumentasi Android](https://developer.android.com/build/releases/agp-8-7-0-release-notes)); Kotlin 2.1.0 mendukung Gradle hingga 8.10 ([dokumentasi Kotlin](https://kotlinlang.org/docs/whatsnew21.html#gradle)).

Di terminal **PowerShell** pada folder proyek:

```powershell
.\gradlew.bat --version
.\gradlew.bat --stop
.\gradlew.bat :composeApp:assembleDebug --stacktrace
```

Pastikan keluaran `--version` menunjukkan Gradle 8.9 dan JVM 17. Setelah mengubah Gradle JDK di Settings, pilih **File > Sync Project with Gradle Files**. Jika IDE masih memakai konfigurasi lama, buka ulang proyek lalu sync kembali.

Bila error utamanya unduhan dependency gagal/timeout, pastikan internet aktif dan Gradle Offline Mode dimatikan, lalu coba:

```powershell
.\gradlew.bat :composeApp:assembleDebug --refresh-dependencies --stacktrace
```

Opsi `--refresh-dependencies` memeriksa ulang dependency dan mengunduh ulang yang diperlukan ([dokumentasi Gradle](https://docs.gradle.org/current/userguide/dependency_caching.html#sec:refreshing-dependencies)). Menghentikan semua proses Java atau menghapus seluruh cache tidak diperlukan untuk error ketidakcocokan versi ini.


| Error | Penyebab | Solusi |
|---|---|---|
| `Gradle sync failed` | SDK atau JDK tidak ditemukan | Pastikan `JAVA_HOME` dan `ANDROID_HOME` sudah di-set |
| `SDK location not found` | `local.properties` tidak ada | Buat file `local.properties` berisi `sdk.dir=path/to/sdk` (Android Studio biasanya membuatnya otomatis saat sync pertama) |
| `Kotlin version mismatch` | Versi Kotlin tidak kompatibel dengan Compose Multiplatform | Update plugin Kotlin & Compose Multiplatform di `gradle/libs.versions.toml` ke pasangan versi yang kompatibel |
| `iOS build failed` | Xcode tidak terinstall/outdated, atau `iosApp/` belum dibuat | Install Xcode terbaru dari App Store (Mac), lalu buat proyek Xcode via kmp.jetbrains.com seperti dijelaskan di atas |

## Catatan: Tugas Praktikum Minggu 1 (terpisah dari hands-on ini)

Ada **Tugas Praktikum Minggu 1** (bobot 4%, deadline sebelum Pertemuan 2) yang meminta memodifikasi Hello World bawaan proyek KMP (bukan proyek hands-on ini): ubah teks menjadi "Halo, [Nama Anda]!", tambahkan NIM, tampilkan nama platform, jalankan di minimal 1 platform, lalu upload ke GitHub repository pribadi. Lihat slide `P1 - Pengenalan MK dan Setup Environment.pdf` halaman 30 untuk detail dan format pengumpulan lengkap.

## Sumber Pustaka

- [Kotlin Multiplatform Documentation](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)
- [Compose Multiplatform Documentation](https://www.jetbrains.com/help/kotlin-multiplatform-dev/compose-multiplatform.html)
- [Kotlin Multiplatform Wizard](https://kmp.jetbrains.com)
