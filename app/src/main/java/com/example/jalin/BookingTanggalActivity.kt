package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CalendarView
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class BookingTanggalActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore

    private lateinit var calendarView: CalendarView
    private lateinit var tvTanggalDipilih: TextView
    private lateinit var imgVendor: ImageView

    private var tanggalDipilih = ""

    private val tanggalTerbooking =
        mutableListOf<String>()

    private var namaVendor = ""
    private var namaPaket = ""
    private var gambarVendor = ""
    private var hargaPaket = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_booking_tanggal
        )

        db = FirebaseFirestore.getInstance()

        calendarView =
            findViewById(R.id.calendarView)

        tvTanggalDipilih =
            findViewById(R.id.tvTanggalDipilih)

        imgVendor =
            findViewById(R.id.imgVendor)

        namaVendor =
            intent.getStringExtra(
                "NAMA_VENDOR"
            ) ?: ""

        namaPaket =
            intent.getStringExtra(
                "NAMA_PAKET"
            ) ?: ""

        gambarVendor =
            intent.getStringExtra(
                "GAMBAR_VENDOR"
            ) ?: ""

        hargaPaket =
            intent.getStringExtra(
                "HARGA"
            ) ?: "0"

        // Menampilkan gambar vendor
        if (gambarVendor.isNotEmpty()) {

            val imageRes =
                resources.getIdentifier(
                    gambarVendor,
                    "drawable",
                    packageName
                )

            if (imageRes != 0) {

                imgVendor.setImageResource(
                    imageRes
                )
            }

        } else {

            when {

                namaVendor.contains(
                    "AZANA",
                    true
                ) -> {
                    imgVendor.setImageResource(
                        R.drawable.bg_azana
                    )
                }

                namaVendor.contains(
                    "AMARANTA",
                    true
                ) -> {
                    imgVendor.setImageResource(
                        R.drawable.ic_amaranta
                    )
                }

                namaVendor.contains(
                    "ANAKINDO",
                    true
                ) -> {
                    imgVendor.setImageResource(
                        R.drawable.ic_anakindo
                    )
                }

                namaVendor.contains(
                    "GLAMOR",
                    true
                ) -> {
                    imgVendor.setImageResource(
                        R.drawable.ic_glamor
                    )
                }

                namaVendor.contains(
                    "NIKAHMU",
                    true
                ) -> {
                    imgVendor.setImageResource(
                        R.drawable.ic_nikahmu
                    )
                }

                namaVendor.contains(
                    "SAND",
                    true
                ) -> {
                    imgVendor.setImageResource(
                        R.drawable.ic_sand
                    )
                }
            }
        }

        findViewById<ImageView>(
            R.id.btnBack
        ).setOnClickListener {
            finish()
        }

        loadTanggalBooking()

        calendarView.setOnDateChangeListener {
                _,
                year,
                month,
                dayOfMonth ->

            val tanggal =
                "$dayOfMonth/${month + 1}/$year"

            if (
                tanggalTerbooking.contains(
                    tanggal
                )
            ) {

                Toast.makeText(
                    this,
                    "Tanggal sudah dibooking untuk vendor ini",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnDateChangeListener
            }

            tanggalDipilih =
                tanggal

            tvTanggalDipilih.text =
                "Tanggal Dipilih : $tanggal"
        }

        findViewById<Button>(
            R.id.btnBookingSekarang
        ).setOnClickListener {

            if (
                tanggalDipilih.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Pilih tanggal terlebih dahulu",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            simpanBooking()
        }
    }

    private fun loadTanggalBooking() {

        db.collection("booking")
            .whereEqualTo(
                "vendor",
                namaVendor
            )
            .get()
            .addOnSuccessListener { result ->

                tanggalTerbooking.clear()

                for (doc in result) {

                    val tanggal =
                        doc.getString(
                            "tanggal"
                        ) ?: ""

                    tanggalTerbooking.add(
                        tanggal
                    )
                }
            }
    }

    private fun simpanBooking() {

        db.collection("booking")
            .whereEqualTo(
                "vendor",
                namaVendor
            )
            .whereEqualTo(
                "tanggal",
                tanggalDipilih
            )
            .get()
            .addOnSuccessListener { result ->

                if (!result.isEmpty) {

                    Toast.makeText(
                        this,
                        "Tanggal sudah dibooking",
                        Toast.LENGTH_SHORT
                    ).show()

                    return@addOnSuccessListener
                }

                val data =
                    hashMapOf(

                        "vendor" to namaVendor,
                        "paket" to namaPaket,
                        "tanggal" to tanggalDipilih,
                        "gambarVendor" to gambarVendor,
                        "harga" to hargaPaket
                    )

                db.collection("booking")
                    .add(data)
                    .addOnSuccessListener {

                        Toast.makeText(
                            this,
                            "Booking berhasil",
                            Toast.LENGTH_SHORT
                        ).show()

                        val intent =
                            Intent(
                                this,
                                BookingBerhasilActivity::class.java
                            )

                        intent.putExtra(
                            "NAMA_VENDOR",
                            namaVendor
                        )

                        intent.putExtra(
                            "PAKET",
                            namaPaket
                        )

                        intent.putExtra(
                            "TANGGAL",
                            tanggalDipilih
                        )

                        intent.putExtra(
                            "GAMBAR_VENDOR",
                            gambarVendor
                        )

                        intent.putExtra(
                            "HARGA",
                            hargaPaket
                        )

                        startActivity(
                            intent
                        )

                        finish()
                    }
                    .addOnFailureListener {

                        Toast.makeText(
                            this,
                            "Booking gagal",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
            }
    }

}
