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

class PaketWeddingOrganizerActivity : AppCompatActivity() {

    private lateinit var btnBack: ImageView
    private lateinit var tvNamaVendor: TextView
    private lateinit var rvPaket: RecyclerView

    private lateinit var adapter: PaketWeddingOrganizerAdapter

    private val listPaket =
        mutableListOf<PaketWeddingOrganizer>()

    private val db =
        FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_paket_wedding_organizer
        )

        btnBack =
            findViewById(R.id.btnBack)

        tvNamaVendor =
            findViewById(R.id.tvNamaVendor)

        rvPaket =
            findViewById(R.id.rvPaket)

        val namaVendor =
            intent.getStringExtra(
                "NAMA_VENDOR"
            ) ?: ""

        Log.d(
            "PAKET_VENDOR",
            "Vendor yang diterima = $namaVendor"
        )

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

        loadDataPaket(
            namaVendor
        )

        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun loadDataPaket(
        namaVendor: String
    ) {

        db.collection(
            "paket_wedding_organizer"
        )
            .whereEqualTo(
                "vendor",
                namaVendor
            )
            .get()
            .addOnSuccessListener { result ->

                Log.d(
                    "PAKET_VENDOR",
                    "Jumlah hasil query = ${result.size()}"
                )

                listPaket.clear()

                for (doc in result) {

                    val paket =
                        doc.toObject(
                            PaketWeddingOrganizer::class.java
                        )

                    paket.id =
                        doc.id

                    Log.d(
                        "PAKET_VENDOR",
                        "Paket = ${paket.nama} | Vendor = ${paket.vendor}"
                    )

                    listPaket.add(
                        paket
                    )
                }

                adapter.notifyDataSetChanged()

                Toast.makeText(
                    this,
                    "Jumlah Paket = ${listPaket.size}",
                    Toast.LENGTH_SHORT
                ).show()
            }

            .addOnFailureListener { e ->

                Log.e(
                    "PAKET_VENDOR",
                    "Error Firestore",
                    e
                )

                Toast.makeText(
                    this,
                    "Gagal mengambil data: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
    }

}
