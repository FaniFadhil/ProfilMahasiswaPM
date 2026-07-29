# Tugas Pemrograman Mobile - Minggu 2

- **Nama:** Risqullah Fani Fadhilrif'at
- **NIM:** 22083000044
- **Kelas:** 6A2
- **Mata Kuliah:** Pemrograman Mobile

---

# Aplikasi Profil Mahasiswa

Aplikasi Android sederhana yang dibangun menggunakan Jetpack Compose untuk menampilkan profil mahasiswa, mengedit informasi kontak, dan melihat transkrip nilai akademik.

## Fitur Utama

- **Profil Mahasiswa**: Menampilkan informasi lengkap mahasiswa termasuk Nama, NIM, Jurusan, Semester, dan Statistik Akademik (IPK & SKS).
- **Edit Profil**: Memungkinkan pengguna untuk memperbarui foto profil dan informasi kontak (Email, Telepon, Alamat).
- **Sinkronisasi Data**: Data utama (Nama, NIM, Semester) bersifat statis dan sinkron di semua halaman aplikasi.
- **Transkrip Nilai**: Menampilkan daftar mata kuliah beserta nilai angka, nilai huruf, dan Indeks Prestasi Semester (IPS).
- **UI Responsif**: Dibangun dengan Material Design 3 untuk tampilan yang modern dan responsif.

## Teknologi yang Digunakan

- **Kotlin**: Bahasa pemrograman utama.
- **Jetpack Compose**: Toolkit modern untuk membangun UI Android secara deklaratif.
- **Material Design 3**: Sistem desain terbaru dari Google untuk komponen UI.
- **Coil**: Library untuk memuat gambar (digunakan untuk foto profil).
- **State Hoisting**: Pola manajemen state untuk sinkronisasi data antar screen di `MainActivity`.

## Screenshot Aplikasi

|           Halaman Profil            |                 Edit Profil                  |                Edit Foto                 |                 Transkrip Nilai                 |
|:-----------------------------------:|:--------------------------------------------:|:----------------------------------------:|:-----------------------------------------------:|
| ![Profil](screenshots/profile.jpeg) | ![Edit Profil](screenshots/editProfile.jpeg) | ![Edit Foto](screenshots/editPhoto.jpeg) | ![Transkrip Nilai](screenshots/lihatNilai.jpeg) |

## Cara Menjalankan

1. Clone repositori ini:
   ```bash
   git clone https://github.com/FaniFadhil/ProfilMahasiswaPM.git
   ```
2. Buka project di Android Studio (Koala atau versi lebih baru).
3. Pastikan SDK Android sudah terinstal.
4. Jalankan aplikasi di Emulator atau Perangkat Android asli.

---
*Dibuat untuk tugas Pemrograman Mobile - Minggu 2*
