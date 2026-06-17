package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class KeranjangActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore

    private lateinit var rvKeranjang: RecyclerView
    private lateinit var tvTotal: TextView
    private lateinit var btnCheckout: Button

    private var totalHarga = 0L

    private val daftarProduk =
        mutableListOf<Produk>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_keranjang
        )

        db = FirebaseFirestore.getInstance()

        rvKeranjang =
            findViewById(R.id.rvKeranjang)

        tvTotal =
            findViewById(R.id.tvTotal)

        btnCheckout =
            findViewById(R.id.btnCheckout)

        rvKeranjang.layoutManager =
            LinearLayoutManager(this)

        loadKeranjang()

        btnCheckout.setOnClickListener {

            if (totalHarga <= 0) {

                Toast.makeText(
                    this,
                    "Pilih produk terlebih dahulu",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val intent =
                Intent(
                    this,
                    PembayaranActivity::class.java
                )

            intent.putExtra(
                "TOTAL_BAYAR",
                totalHarga
            )

            val idProdukDipilih =
                ArrayList<String>()

            daftarProduk.forEach { produk ->

                if (produk.dipilih) {

                    idProdukDipilih.add(
                        produk.id
                    )
                }
            }

            intent.putStringArrayListExtra(
                "ID_PRODUK_DIPILIH",
                idProdukDipilih
            )

            startActivity(intent)
        }
    }

    private fun loadKeranjang() {

        db.collection("keranjang")
            .addSnapshotListener { snapshots, error ->

                if (error != null) {

                    Toast.makeText(
                        this,
                        "Gagal memuat data : ${error.message}",
                        Toast.LENGTH_SHORT
                    ).show()

                    return@addSnapshotListener
                }

                daftarProduk.clear()

                snapshots?.forEach { doc ->

                    val produk =
                        doc.toObject(
                            Produk::class.java
                        )

                    produk.id =
                        doc.id

                    daftarProduk.add(
                        produk
                    )
                }

                rvKeranjang.adapter =
                    KeranjangAdapter(
                        daftarProduk
                    ) {
                        hitungTotal()
                    }

                hitungTotal()
            }
    }

    private fun hitungTotal() {

        totalHarga = 0

        daftarProduk.forEach { produk ->

            if (produk.dipilih) {

                val hargaBersih =
                    produk.harga
                        .replace("Rp", "")
                        .replace("rp", "")
                        .replace(".", "")
                        .replace(",", "")
                        .replace(" ", "")
                        .trim()

                val harga =
                    hargaBersih.toLongOrNull()
                        ?: 0L

                totalHarga += harga
            }
        }

        tvTotal.text =
            "Total : Rp ${String.format("%,d", totalHarga)}"
    }
}