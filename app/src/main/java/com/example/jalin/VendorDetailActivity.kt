package com.example.jalin

import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class VendorDetailActivity : AppCompatActivity() {

    private lateinit var tvNamaVendor: TextView
    private lateinit var btnBack: ImageView
    private lateinit var rvPaket: RecyclerView

    private lateinit var db: FirebaseFirestore

    private val listPaket =
        mutableListOf<PaketWeddingOrganizer>()

    private lateinit var adapter:
            PaketWeddingOrganizerAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_vendor_detail
        )

        db = FirebaseFirestore.getInstance()

        tvNamaVendor =
            findViewById(R.id.tvNamaVendor)

        btnBack =
            findViewById(R.id.btnBack)

        rvPaket =
            findViewById(R.id.rvPaket)

        val namaVendor =
            intent.getStringExtra(
                "NAMA_VENDOR"
            ) ?: ""

        tvNamaVendor.text =
            namaVendor.uppercase()

        rvPaket.layoutManager =
            LinearLayoutManager(this)

        adapter =
            PaketWeddingOrganizerAdapter(
                listPaket
            )

        rvPaket.adapter =
            adapter

        btnBack.setOnClickListener {
            finish()
        }

        if (namaVendor.isNotEmpty()) {

            loadPaketVendor(
                namaVendor
            )

        } else {

            Toast.makeText(
                this,
                "Vendor tidak ditemukan",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun loadPaketVendor(
        namaVendor: String
    ) {

        db.collection("paket_vendor_mua")
            .whereEqualTo(
                "vendor",
                namaVendor
            )
            .get()
            .addOnSuccessListener { result ->

                listPaket.clear()

                for (doc in result) {

                    val paket =
                        doc.toObject(
                            PaketWeddingOrganizer::class.java
                        )

                    paket.id = doc.id

                    Log.d(
                        "PAKET_FIREBASE",
                        "Nama Paket = ${paket.nama}"
                    )

                    listPaket.add(
                        paket
                    )
                }

                adapter.notifyDataSetChanged()

                Log.d(
                    "PAKET_FIREBASE",
                    "Jumlah paket = ${listPaket.size}"
                )

                if (listPaket.isEmpty()) {

                    Toast.makeText(
                        this,
                        "Belum ada paket untuk vendor ini",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            .addOnFailureListener { e ->

                Log.e(
                    "PAKET_FIREBASE",
                    "Error Firestore",
                    e
                )

                Toast.makeText(
                    this,
                    "Gagal mengambil data paket",
                    Toast.LENGTH_SHORT
                ).show()
            }
    }
}