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

class VendorDetailSouvenirActivity : AppCompatActivity() {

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
            R.layout.activity_vendor_detail_souvenir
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
            namaVendor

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

        Log.d(
            "SOUVENIR",
            "Mencari paket vendor = $namaVendor"
        )

        db.collection(
            "paket_vendor_souvenir"
        )
            .whereEqualTo(
                "vendor",
                namaVendor
            )
            .get()
            .addOnSuccessListener { result ->

                listPaket.clear()

                Log.d(
                    "SOUVENIR",
                    "Jumlah paket = ${result.size()}"
                )

                for (doc in result) {

                    Log.d(
                        "SOUVENIR_DATA",
                        doc.data.toString()
                    )

                    val paket =
                        doc.toObject(
                            PaketWeddingOrganizer::class.java
                        )

                    paket.id =
                        doc.id

                    listPaket.add(
                        paket
                    )
                }

                adapter.notifyDataSetChanged()

                if (listPaket.isEmpty()) {

                    Toast.makeText(
                        this,
                        "Belum ada paket untuk vendor ini",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
            .addOnFailureListener { e ->

                Log.e(
                    "SOUVENIR_ERROR",
                    e.message.toString()
                )

                Toast.makeText(
                    this,
                    "Gagal mengambil data paket",
                    Toast.LENGTH_LONG
                ).show()
            }
    }
}