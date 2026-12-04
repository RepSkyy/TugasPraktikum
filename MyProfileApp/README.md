# My Profile App

Aplikasi profil diri lintas platform menggunakan Kotlin dan Compose Multiplatform. Antarmuka bersama berjalan di Android dan Desktop.

## Fitur

- Header profil, informasi pendidikan dan domisili, tentang saya, keahlian, dan proyek pilihan.
- Komponen Compose reusable: `ProfileHeader`, `SectionTitle`, `InfoCard`, `SkillChip`, dan `ProjectCard`.
- Tombol **Hubungi Saya** untuk menampilkan atau menyembunyikan email.
- Layout yang dapat digulir dan dibatasi lebarnya agar tetap nyaman di layar kecil maupun besar.

## Menyesuaikan profil

Ubah `sampleProfile` di `composeApp/src/commonMain/kotlin/id/itera/myprofile/ProfileData.kt` untuk mengganti nama, inisial, peran, domisili, email, deskripsi, keahlian, dan daftar proyek.

## Menjalankan aplikasi

Persyaratan: JDK 17 atau lebih baru, Gradle 8.14, dan Android SDK API 35 untuk target Android. Jalankan perintah berikut dari direktori `MyProfileApp`.

```shell
gradle :composeApp:run
```

Perintah di atas menjalankan versi Desktop. Untuk membangun APK debug Android:

```shell
gradle :composeApp:assembleDebug
```

APK akan tersedia di `composeApp/build/outputs/apk/debug/`.
