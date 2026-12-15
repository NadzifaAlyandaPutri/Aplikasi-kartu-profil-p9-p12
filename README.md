# Kartu Profil

Aplikasi Android untuk mengelola data profil, menyimpan data secara lokal, mengambil daftar pengguna dari REST API, serta mencoba fitur perangkat.

## Fitur
- Form profil dengan validasi nama, email, dan tahun lahir.
- Penyimpanan data profil menggunakan SharedPreferences.
- Halaman informasi profil.
- Daftar pengguna dari JSONPlaceholder menggunakan Retrofit dan RecyclerView.
- Pemanggilan API menggunakan Kotlin Coroutines.
- Notifikasi lokal, pengambilan foto melalui aplikasi kamera, dan pembacaan lokasi terakhir perangkat.

## Teknologi
Kotlin, Android Studio, XML Layout, Retrofit, Gson, RecyclerView, Kotlin Coroutines, SharedPreferences, Android Notification, Camera Activity Result, dan LocationManager.

## API
Daftar pengguna: `https://jsonplaceholder.typicode.com/users`

## Menjalankan project
1. Buka folder project melalui Android Studio.
2. Tunggu Gradle Sync selesai.
3. Hubungkan perangkat Android dengan USB debugging aktif atau gunakan emulator.
4. Jalankan aplikasi melalui tombol Run.
5. Pastikan perangkat terhubung ke internet untuk menguji daftar pengguna.

## Pengujian
1. Simpan profil dengan data valid, tutup aplikasi, lalu buka kembali untuk memeriksa data tersimpan.
2. Uji validasi dengan data kosong atau format yang tidak valid.
3. Buka daftar pengguna saat internet aktif dan nonaktif.
4. Uji notifikasi, kamera, dan lokasi dengan memberikan izin yang diminta.

## Catatan
Project ini disesuaikan dari project dasar yang digunakan sebagai referensi. Pastikan memahami kode, meminta izin penggunaan kode sumber, dan menguji seluruh fitur sebelum mengumpulkan project.
