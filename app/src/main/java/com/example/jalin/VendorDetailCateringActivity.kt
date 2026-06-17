package com.example.jalin

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class VendorDetailCateringActivity : AppCompatActivity() {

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
            R.layout.activity_vendor_detail_catering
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

        loadPaketVendor(
            namaVendor
        )
    }

    private fun loadPaketVendor(
        namaVendor: String
    ) {

        db.collection("paket_vendor_catering")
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

                    listPaket.add(
                        paket
                    )
                }

                adapter.notifyDataSetChanged()

                if (listPaket.isEmpty()) {

                    Toast.makeText(
                        this,
                        "Belum ada paket untuk vendor ini",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
    }
}