package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class BookingBerhasilActivity : AppCompatActivity() {

    private lateinit var imgVendor: ImageView

    private lateinit var tvPaket: TextView
    private lateinit var tvTanggal: TextView

    private lateinit var btnChat: Button
    private lateinit var btnKeranjang: Button

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_booking_berhasil)

        imgVendor = findViewById(R.id.imgVendor)

        tvPaket = findViewById(R.id.tvPaket)
        tvTanggal = findViewById(R.id.tvTanggal)

        btnChat = findViewById(R.id.btnChat)
        btnKeranjang = findViewById(R.id.btnKeranjang)

        // Ambil data dari halaman sebelumnya
        val namaVendor =
            intent.getStringExtra("NAMA_VENDOR")
                ?: "-"

        android.util.Log.d(
            "BOOKING_BERHASIL",
            "Vendor diterima = $namaVendor"
        )

        val paket =
            intent.getStringExtra("PAKET")
                ?: "-"

        val tanggal =
            intent.getStringExtra("TANGGAL")
                ?: "-"

        val gambarVendor =
            intent.getStringExtra("GAMBAR_VENDOR")
                ?: ""

        val hargaPaket =
            intent.getStringExtra("HARGA")
                ?: "Rp0"

        // Tampilkan data booking
        tvPaket.text = "Paket : $paket"

        tvTanggal.text = "Tanggal : $tanggal"

        // Tampilkan gambar vendor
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
        }

        // Tombol Chat
        btnChat.setOnClickListener {

            val intent =
                Intent(
                    this,
                    ChatVendorActivity::class.java
                )

            intent.putExtra(
                "NAMA_VENDOR",
                namaVendor
            )

            startActivity(intent)
        }

        // Tombol Keranjang
        btnKeranjang.setOnClickListener {

            val data = hashMapOf(

                "nama" to namaVendor,
                "paket" to paket,
                "harga" to hargaPaket,
                "gambar" to gambarVendor,
                "dipilih" to false
            )

            db.collection("keranjang")
                .add(data)
                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Berhasil masuk keranjang",
                        Toast.LENGTH_SHORT
                    ).show()

                    val intent =
                        Intent(
                            this,
                            KeranjangActivity::class.java
                        )

                    startActivity(intent)

                    finish()
                }
                .addOnFailureListener { e ->

                    Toast.makeText(
                        this,
                        "Gagal masuk keranjang : ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
        }
    }
}