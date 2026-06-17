package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

class DetailPaketActivity : AppCompatActivity() {

    private lateinit var imgBanner: ImageView

    private lateinit var txtNamaPaket: TextView
    private lateinit var txtHarga: TextView
    private lateinit var txtDeskripsi: TextView

    private lateinit var btnDetail: Button
    private lateinit var btnBooking: Button
    private lateinit var btnChat: Button
    private lateinit var btnKeranjang: Button
    private lateinit var btnKembali: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_detail_paket
        )

        imgBanner =
            findViewById(R.id.imgBanner)

        txtNamaPaket =
            findViewById(R.id.txtNamaPaket)

        txtHarga =
            findViewById(R.id.txtHarga)

        txtDeskripsi =
            findViewById(R.id.txtDeskripsi)

        btnDetail =
            findViewById(R.id.btnDetail)

        btnBooking =
            findViewById(R.id.btnBooking)

        btnChat =
            findViewById(R.id.btnChat)

        btnKeranjang =
            findViewById(R.id.btnKeranjang)

        btnKembali =
            findViewById(R.id.btnKembali)

        // Data dari Adapter
        val namaPaket =
            intent.getStringExtra("PAKET")
                ?: ""

        val harga =
            intent.getLongExtra(
                "HARGA",
                0
            )

        val gambar =
            intent.getStringExtra("GAMBAR")
                ?: ""

        val deskripsi =
            intent.getStringExtra("DESKRIPSI")
                ?: ""

        val vendor =
            intent.getStringExtra("VENDOR")
                ?: ""

        Log.d(
            "DETAIL_PAKET",
            "Vendor = $vendor | Paket = $namaPaket | Gambar = $gambar"
        )

        txtNamaPaket.text =
            namaPaket

        val formatRupiah =
            NumberFormat.getCurrencyInstance(
                Locale("id", "ID")
            )

        txtHarga.text =
            formatRupiah.format(harga)

        txtDeskripsi.text =
            deskripsi

        // Tampilkan gambar paket
        if (gambar.isNotEmpty()) {

            val imageRes =
                resources.getIdentifier(
                    gambar,
                    "drawable",
                    packageName
                )

            if (imageRes != 0) {

                imgBanner.setImageResource(
                    imageRes
                )

            } else {

                Log.e(
                    "DETAIL_PAKET",
                    "Drawable tidak ditemukan : $gambar"
                )
            }
        }

        // Tombol Detail Paket
        btnDetail.setOnClickListener {

            if (
                txtDeskripsi.visibility ==
                TextView.VISIBLE
            ) {

                txtDeskripsi.visibility =
                    TextView.GONE

                btnDetail.text =
                    "Detail Paket"

            } else {

                txtDeskripsi.visibility =
                    TextView.VISIBLE

                btnDetail.text =
                    "Tutup Detail"
            }
        }

        // Booking
        btnBooking.setOnClickListener {

            Log.d(
                "DETAIL_PAKET",
                "Vendor dikirim ke booking = $vendor"
            )

            val intent =
                Intent(
                    this,
                    BookingTanggalActivity::class.java
                )

            intent.putExtra(
                "NAMA_VENDOR",
                vendor
            )

            intent.putExtra(
                "NAMA_PAKET",
                namaPaket
            )

            intent.putExtra(
                "GAMBAR_VENDOR",
                gambar
            )

            intent.putExtra(
                "HARGA",
                harga.toString()
            )

            startActivity(intent)
        }
        // Chat Vendor
        btnChat.setOnClickListener {

            Log.d(
                "CHAT_VENDOR",
                "Vendor yang dikirim = $vendor"
            )

            val intent =
                Intent(
                    this,
                    ChatVendorActivity::class.java
                )

            intent.putExtra(
                "NAMA_VENDOR",
                vendor
            )

            startActivity(intent)
        }

        // Keranjang
        btnKeranjang.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    KeranjangActivity::class.java
                )
            )
        }

        // Kembali
        btnKembali.setOnClickListener {
            finish()
        }
    }

}
