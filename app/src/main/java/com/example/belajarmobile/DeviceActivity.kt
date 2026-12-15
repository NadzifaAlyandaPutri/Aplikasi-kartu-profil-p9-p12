package com.example.belajarmobile

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Color
import android.location.Location
import android.location.LocationManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.os.BundleCompat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Pertemuan 12 — Eksplorasi Fitur Perangkat (Latihan 2–5):
// 1. Notifikasi lokal dengan NotificationChannel & izin POST_NOTIFICATIONS (Android 13+)
// 2. Kamera lewat aplikasi kamera bawaan (TakePicturePreview, tanpa izin CAMERA)
// 3. Lokasi terakhir perangkat dengan LocationManager (GPS lalu jaringan)
class DeviceActivity : AppCompatActivity() {

    companion object {
        private const val STATE_STATUS = "state_status_perangkat"
        private const val STATE_FOTO = "state_foto_kamera"
    }

    private lateinit var ivFotoKamera: ImageView
    private lateinit var tvStatusPerangkat: TextView

    private var fotoTerakhir: Bitmap? = null

    private val mintaIzinNotifikasi = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { diizinkan ->
        if (diizinkan) {
            kirimNotifikasiLatihan()
        } else {
            tvStatusPerangkat.text = getString(R.string.notifikasi_belum_izin)
        }
    }

    private val mintaIzinLokasi = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { izin ->
        val fine = izin[Manifest.permission.ACCESS_FINE_LOCATION] == true
        val coarse = izin[Manifest.permission.ACCESS_COARSE_LOCATION] == true

        if (fine || coarse) {
            tampilkanLokasiTerakhir()
        } else {
            tvStatusPerangkat.text = getString(R.string.lokasi_belum_izin)
        }
    }

    private val ambilFoto = registerForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            fotoTerakhir = bitmap
            ivFotoKamera.setImageBitmap(bitmap)
            ivFotoKamera.setBackgroundColor(Color.TRANSPARENT)
            tvStatusPerangkat.text = getString(R.string.foto_berhasil)
        } else {
            tvStatusPerangkat.text = getString(R.string.foto_dibatalkan)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_device)

        ivFotoKamera = findViewById(R.id.ivFotoKamera)
        tvStatusPerangkat = findViewById(R.id.tvStatusPerangkat)

        val btnNotifikasi = findViewById<Button>(R.id.btnNotifikasi)
        val btnKamera = findViewById<Button>(R.id.btnKamera)
        val btnLokasi = findViewById<Button>(R.id.btnLokasi)
        val btnKembali = findViewById<Button>(R.id.btnKembali)

        if (savedInstanceState != null) {
            tvStatusPerangkat.text = savedInstanceState.getString(STATE_STATUS)
                ?: getString(R.string.status_awal_perangkat)

            val fotoTersimpan = BundleCompat.getParcelable(
                savedInstanceState,
                STATE_FOTO,
                Bitmap::class.java
            )
            if (fotoTersimpan != null) {
                fotoTerakhir = fotoTersimpan
                ivFotoKamera.setImageBitmap(fotoTersimpan)
                ivFotoKamera.setBackgroundColor(Color.TRANSPARENT)
            }
        } else {
            tvStatusPerangkat.text = getString(R.string.status_awal_perangkat)
        }

        // Latihan 3: wajib buat channel dulu sebelum notifikasi pertama di Android 8+.
        NotificationHelper.buatChannel(this)

        btnNotifikasi.setOnClickListener {
            jalankanDenganIzinNotifikasi {
                kirimNotifikasiLatihan()
            }
        }

        // Latihan 4: kamera aplikasi bawaan (tanpa izin CAMERA di manifest).
        btnKamera.setOnClickListener {
            try {
                ambilFoto.launch(null)
            } catch (e: Exception) {
                tvStatusPerangkat.text = getString(R.string.kamera_tidak_tersedia)
            }
        }

        // Latihan 5: lokasi terakhir perangkat (minta FINE + COARSE sekaligus).
        btnLokasi.setOnClickListener {
            if (hasLocationPermission()) {
                tampilkanLokasiTerakhir()
            } else {
                mintaIzinLokasi.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            }
        }


        btnKembali.setOnClickListener {
            finish()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(STATE_STATUS, tvStatusPerangkat.text?.toString())
        fotoTerakhir?.let { outState.putParcelable(STATE_FOTO, it) }
    }

    private fun jalankanDenganIzinNotifikasi(bilaDiizinkan: () -> Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            !NotificationHelper.punyaIzinNotifikasi(this)
        ) {
            mintaIzinNotifikasi.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            bilaDiizinkan()
        }
    }

    private fun kirimNotifikasiLatihan() {
        val terkirim = NotificationHelper.tampilkanNotifikasiLatihan(this)
        tvStatusPerangkat.text = getString(
            if (terkirim) R.string.notifikasi_terkirim else R.string.notifikasi_belum_izin
        )
    }


    private fun hasLocationPermission(): Boolean {
        val fine = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        val coarse = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        return fine || coarse
    }

    private fun tampilkanLokasiTerakhir() {
        try {
            val manager = getSystemService(LOCATION_SERVICE) as LocationManager
            val providers = manager.allProviders
            val gpsAktif = providers.contains(LocationManager.GPS_PROVIDER) &&
                manager.isProviderEnabled(LocationManager.GPS_PROVIDER)
            val jaringanAktif = providers.contains(LocationManager.NETWORK_PROVIDER) &&
                manager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)

            if (!gpsAktif && !jaringanAktif) {
                tvStatusPerangkat.text = getString(R.string.gps_mati)
                return
            }

            val lokasiGps = if (providers.contains(LocationManager.GPS_PROVIDER)) {
                manager.getLastKnownLocation(LocationManager.GPS_PROVIDER)
            } else null
            val lokasiJaringan = if (providers.contains(LocationManager.NETWORK_PROVIDER)) {
                manager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER)
            } else null

            val lokasi: Location? = lokasiGps ?: lokasiJaringan

            if (lokasi == null) {
                tvStatusPerangkat.text = getString(R.string.lokasi_belum_tersedia)
            } else {
                val waktu = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                    .format(Date(lokasi.time))

                tvStatusPerangkat.text = getString(
                    R.string.lokasi_terakhir,
                    lokasi.latitude,
                    lokasi.longitude,
                    lokasi.accuracy,
                    waktu
                )
            }
        } catch (e: SecurityException) {
            tvStatusPerangkat.text = getString(R.string.lokasi_belum_izin)
        }
    }
}
