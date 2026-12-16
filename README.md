# Project Kartu Profil Pertemuan 9–12

Aplikasi Android berbasis Kotlin yang dibuat untuk memenuhi tugas praktikum Pemrograman Mobile pertemuan 9–12. Aplikasi ini digunakan untuk mengelola data profil, mengambil data dari API, serta memanfaatkan beberapa fitur perangkat Android.

## Fitur Aplikasi

1. **Form Profil** – Mengisi dan memvalidasi data nama, email, dan tahun lahir.
2. **SharedPreferences** – Menyimpan data profil secara lokal agar tetap tersedia saat aplikasi dibuka kembali.
3. **Informasi Profil** – Menampilkan data profil yang telah disimpan.
4. **REST API** – Mengambil dan menampilkan daftar pengguna dari JSONPlaceholder menggunakan Retrofit dan RecyclerView.
5. **Kotlin Coroutines** – Menjalankan proses pengambilan data secara asynchronous.
6. **Notifikasi Lokal** – Menampilkan notifikasi melalui perangkat Android.
7. **Kamera** – Mengambil foto menggunakan aplikasi kamera perangkat.
8. **Lokasi** – Membaca informasi lokasi perangkat menggunakan LocationManager.

## Teknologi yang Digunakan

- Kotlin
- Android Studio
- XML Layout
- SharedPreferences
- Retrofit
- Gson
- RecyclerView
- Kotlin Coroutines
- Android Notification
- Camera Activity Result
- LocationManager

## API

Aplikasi menggunakan JSONPlaceholder sebagai sumber data daftar pengguna.

https://jsonplaceholder.typicode.com/users

## Dokumentasi Screenshot

Berikut dokumentasi tampilan dan pengujian aplikasi dari P9 sampai P12.

| P9 – Form Profil | P9 – Hasil Profil |
|:---:|:---:|
| <img src="form_profil.jpeg" width="180"> | <img src="hasil_menu.jpeg" width="180"> |

| P10 – Daftar Pengguna API | P11 – Fitur Aplikasi |
|:---:|:---:|
| <img src="daftar_pengguna.jpeg" width="180"> | <img src="fitur.jpeg" width="180"> |

| P12 – Notifikasii | P12 – Kamera dan Lokasi | Pengujian Koneksi |
|:---:|:---:|:---:|
| <img src="notifikasii.jpeg" width="150"> | <img src="kamera_lokasi.jpeg" width="150"> | <img src="pengujian_koneksi.jpeg" width="150"> |
## Cara Menjalankan Project

1. Buka project melalui Android Studio.
2. Tunggu proses Gradle Sync selesai.
3. Hubungkan perangkat Android atau gunakan emulator.
4. Jalankan aplikasi dengan tombol Run.
5. Berikan izin perangkat jika diminta.

## Pengujian Aplikasi

- Mengisi dan menyimpan data profil.
- Memeriksa validasi input.
- Menguji penyimpanan SharedPreferences.
- Mengambil dan menampilkan data dari REST API.
- Menguji proses asynchronous menggunakan Coroutine.
- Menguji notifikasi, kamera, dan lokasi.

---

**Mata Kuliah:** Pemrograman Mobile  
**Pertemuan:** 9–12  
