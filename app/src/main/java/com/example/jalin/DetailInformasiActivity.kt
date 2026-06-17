package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class DetailInformasiActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_informasi)

        db = FirebaseFirestore.getInstance()

        val namaPaket =
            intent.getStringExtra("NAMA_PAKET")

        val hargaPaket =
            intent.getStringExtra("HARGA_PAKET")

        val txtNamaPaket =
            findViewById<TextView>(R.id.txtNamaPaket)

        val txtHarga =
            findViewById<TextView>(R.id.txtHarga)

        val txtDetailPaket =
            findViewById<TextView>(R.id.txtDetailPaket)

        txtNamaPaket.text =
            namaPaket ?: "Make up Hemat"

        when (namaPaket) {

            "Make up Akad" -> {

                txtHarga.text = "Rp 20.000.000"

                txtDetailPaket.text = """


• Make up Premium by Professional MUA (Akad)

• 1 Pasang Busana Eksklusif
(Pengantin Pria & Wanita)

• Sepatu & Aksesoris Pengantin Lengkap

• Rangkaian Riasan Bunga Melati Asli

• 1x Touch-up selama acara
""".trimIndent()
            }

            "Make up Hemat" -> {

            txtHarga.text = "Rp 35.000.000"

            txtDetailPaket.text = """


• Make up Professional MUA

• 1 Pasang Busana Pengantin

• Sepatu & Aksesoris Pengantin

• Bunga Melati Asli

• 1x Touch-up

• Free Hijab Styling
""".trimIndent()
        }

            "Make up Silver" -> {

            txtHarga.text = "Rp 70.000.000"

            txtDetailPaket.text = """

• Make up by Top Professional MUA
(Akad & Resepsi)

• 2 Pasang Busana Pengantin
(Ganti Akad & Resepsi)

• Sepatu Mewah Custom &
Aksesoris Premium Designer

• Bunga Melati Eksklusif &
1 Fresh Hand Bouquet

• Free Make up & Busana
untuk 2 Orang Ibu

• Free Make up untuk
4 Orang Bridesmaids

• Tim MUA Standby &
Touch-up sepanjang acara
""".trimIndent()
        }

            "Make up Premium" -> {

            txtHarga.text = "Rp 90.000.000"

            txtDetailPaket.text = """

• Masterpiece Make up by
Owner / Celebrity MUA

• Busana Custom New
(Bikin Baru/Hak Milik)
Akad & Resepsi

• Sepatu Kristal Eksklusif &
Aksesoris Luxury Mewah

• Riasan Melati VIP &
2 Fresh Hand Bouquet Eksklusif

• Free Make up & Busana Lengkap
untuk 2 Pasang Orang Tua

• Free Make up untuk
8 Orang Pagar Ayu / Keluarga

• Unlimited Retouch

• Free Pre-Wedding Make up (1x)
""".trimIndent()
        }

            else -> {

                txtHarga.text =
                    hargaPaket ?: "Rp 35.000.000"

                txtDetailPaket.text =
                    "Detail paket belum tersedia."
            }
        }

        findViewById<ImageView>(R.id.btnBack)
            .setOnClickListener {
                finish()
            }

        findViewById<Button>(R.id.btnKembali)
            .setOnClickListener {
                finish()
            }

        findViewById<Button>(R.id.btnChat)
            .setOnClickListener {

                val intent =
                    Intent(
                        this,
                        ChatVendorActivity::class.java
                    )

                intent.putExtra(
                    "NAMA_VENDOR",
                    "AZANA"
                )

                startActivity(intent)
            }

        findViewById<Button>(R.id.btnBooking)
            .setOnClickListener {

                val intent =
                    Intent(
                        this,
                        BookingTanggalActivity::class.java
                    )

                intent.putExtra(
                    "NAMA_VENDOR",
                    "Azana Make Up Wedding"
                )

                intent.putExtra(
                    "NAMA_PAKET",
                    txtNamaPaket.text.toString()
                )

                intent.putExtra(
                    "HARGA_PAKET",
                    txtHarga.text.toString()
                )

                startActivity(intent)
            }

        val btnKeranjang =
            findViewById<Button>(R.id.btnKeranjang)

        btnKeranjang.setOnClickListener {

            val data = hashMapOf(

                "nama" to "Azana Make Up Wedding",

                "paket" to txtNamaPaket.text.toString(),

                "harga" to txtHarga.text.toString()
            )

            db.collection("keranjang")
                .add(data)
                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Berhasil ditambahkan ke keranjang",
                        Toast.LENGTH_SHORT
                    ).show()

                    startActivity(
                        Intent(
                            this,
                            KeranjangActivity::class.java
                        )
                    )
                }
                .addOnFailureListener {

                    Toast.makeText(
                        this,
                        "Gagal menambahkan ke keranjang",
                        Toast.LENGTH_SHORT
                    ).show()
                }
        }
    }

}
