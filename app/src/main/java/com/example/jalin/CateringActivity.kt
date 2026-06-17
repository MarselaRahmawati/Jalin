package com.example.jalin

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class CateringActivity : AppCompatActivity() {

    private lateinit var rvVendorCatering: RecyclerView
    private lateinit var db: FirebaseFirestore

    private val listVendor =
        mutableListOf<VendorCatering>()

    private lateinit var adapter:
            VendorCateringAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_catering
        )

        db = FirebaseFirestore.getInstance()

        rvVendorCatering =
            findViewById(R.id.rvVendorCatering)

        rvVendorCatering.layoutManager =
            LinearLayoutManager(this)

        adapter =
            VendorCateringAdapter(
                listVendor
            )

        rvVendorCatering.adapter =
            adapter

        loadVendorCatering()
    }

    private fun loadVendorCatering() {

        db.collection("vendor_catering")
            .get()
            .addOnSuccessListener { result ->

                listVendor.clear()

                for (doc in result) {

                    Log.d(
                        "CATERING_DATA",
                        doc.data.toString()
                    )

                    val vendor =
                        doc.toObject(
                            VendorCatering::class.java
                        )

                    Log.d(
                        "CATERING_DATA",
                        "Nama=${vendor.nama}, Review=${vendor.review}, Rating=${vendor.rating}"
                    )

                    vendor.id =
                        doc.id

                    listVendor.add(
                        vendor
                    )
                }

                adapter.notifyDataSetChanged()

                Log.d(
                    "CATERING",
                    "Jumlah vendor = ${listVendor.size}"
                )

                if (listVendor.isEmpty()) {

                    Toast.makeText(
                        this,
                        "Data vendor catering kosong",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            .addOnFailureListener { e ->

                Log.e(
                    "CATERING_ERROR",
                    e.message.toString()
                )

                Toast.makeText(
                    this,
                    "Gagal mengambil data : ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
    }
}