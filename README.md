# Kartu Profil

Aplikasi Android untuk mengelola data profil, menyimpan data secara lokal, mengambil daftar pengguna dari REST API, serta mencoba beberapa fitur perangkat.

## Fitur Aplikasi

1. Form profil dengan validasi nama, email, dan tahun lahir.
2. Penyimpanan data profil menggunakan SharedPreferences.
3. Halaman informasi profil.
4. Daftar pengguna dari JSONPlaceholder menggunakan Retrofit dan RecyclerView.
5. Pemanggilan API menggunakan Kotlin Coroutines.
6. Notifikasi lokal.
7. Pengambilan foto melalui aplikasi kamera.
8. Pembacaan lokasi terakhir perangkat.

## Teknologi yang Digunakan

- Kotlin
- Android Studio
- XML Layout
- Retrofit
- Gson
- RecyclerView
- Kotlin Coroutines
- SharedPreferences
- Android Notification
- Camera Activity Result
- LocationManager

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
| <img src="notifikasi.jpeg" width="150"> | <img src="kamera_lokasi.jpeg" width="150"> | <img src="koneksi_tanpa_internet.jpeg" width="150"> |

## API

Daftar pengguna diperoleh dari JSONPlaceholder:

https://jsonplaceholder.typicode.com/users

## Menjalankan Project

1. Buka folder project melalui Android Studio.
2. Tunggu proses Gradle Sync selesai.
3. Hubungkan perangkat Android atau gunakan emulator.
4. Jalankan aplikasi melalui tombol Run.
5. Pastikan perangkat terhubung ke internet untuk menguji fitur daftar pengguna dari API.

## Pengujian

1. Simpan profil dengan data yang valid, lalu buka kembali untuk memeriksa data tersimpan.
2. Uji validasi dengan data kosong atau format yang tidak valid.
3. Buka daftar pengguna untuk menguji koneksi API.
4. Uji notifikasi, kamera, dan lokasi dengan memberikan izin yang diminta.
