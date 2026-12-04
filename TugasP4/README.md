# Tugas Praktikum P4 — Profile App

Pengembangan dari My Profile App dengan ViewModel, state hoisting, editor profil, dan pilihan tema gelap. Proyek menggunakan Kotlin dan Compose Multiplatform untuk Android dan Desktop.

## Fitur P4

- `ProfileViewModel` mengelola `ProfileUiState`, termasuk profil, draft edit, visibilitas email, dan preferensi dark mode.
- Form edit profil untuk nama, peran, domisili, email, dan deskripsi. Perubahan draft dapat disimpan atau dibatalkan.
- State hoisting: `ProfileScreen` dan `ProfileEditor` menerima state dan callback, bukan menyimpan state profil lokal.
- Dark mode mengubah palet Material 3; pilihan tema disimpan di ViewModel selama ViewModel tetap hidup.
- Composable reusable dari tugas sebelumnya tetap digunakan.

## Menyesuaikan profil awal

Edit `sampleProfile` di `composeApp/src/commonMain/kotlin/id/itera/myprofile/ProfileData.kt`.

## Menjalankan aplikasi

Persyaratan: JDK 17 atau lebih baru, Gradle 8.14, dan Android SDK API 35 untuk target Android. Jalankan perintah dari direktori `TugasP4`.

```shell
gradle :composeApp:run
```

Perintah tersebut menjalankan versi Desktop. Untuk membangun APK debug Android:

```shell
gradle :composeApp:assembleDebug
```

APK tersedia di `composeApp/build/outputs/apk/debug/`.
