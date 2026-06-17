package com.example.jalin

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class DekorasiActivity : AppCompatActivity() {

    private lateinit var rvVendorDekorasi: RecyclerView
    private lateinit var db: FirebaseFirestore

    private val listVendor =
        mutableListOf<VendorDekorasi>()

    private lateinit var adapter:
            VendorDekorasiAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_dekorasi
        )

        db = FirebaseFirestore.getInstance()

        rvVendorDekorasi =
            findViewById(R.id.rvVendorDekorasi)

        rvVendorDekorasi.layoutManager =
            LinearLayoutManager(this)

        adapter =
            VendorDekorasiAdapter(
                listVendor
            )

        rvVendorDekorasi.adapter =
            adapter

        loadVendorDekorasi()
    }

    private fun loadVendorDekorasi() {

        db.collection("vendor_dekorasi")
            .get()
            .addOnSuccessListener { result ->

                listVendor.clear()

                for (doc in result) {

                    val vendor =
                        doc.toObject(
                            VendorDekorasi::class.java
                        )

                    vendor.id = doc.id

                    listVendor.add(vendor)
                }

                adapter.notifyDataSetChanged()

                Log.d(
                    "DEKORASI",
                    "Jumlah vendor = ${listVendor.size}"
                )
            }
            .addOnFailureListener { e ->

                Toast.makeText(
                    this,
                    e.message,
                    Toast.LENGTH_LONG
                ).show()
            }
    }
}