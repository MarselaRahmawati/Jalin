package com.example.jalin

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class SouvenirActivity : AppCompatActivity() {

    private lateinit var rvVendorSouvenir: RecyclerView
    private lateinit var db: FirebaseFirestore

    private val listVendor =
        mutableListOf<VendorSouvenir>()

    private lateinit var adapter:
            VendorSouvenirAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_souvenir
        )

        db = FirebaseFirestore.getInstance()

        rvVendorSouvenir =
            findViewById(R.id.rvVendorSouvenir)

        rvVendorSouvenir.layoutManager =
            LinearLayoutManager(this)

        adapter =
            VendorSouvenirAdapter(
                listVendor
            )

        rvVendorSouvenir.adapter =
            adapter

        loadVendorSouvenir()
    }

    private fun loadVendorSouvenir() {

        db.collection("vendor_souvenir")
            .get()
            .addOnSuccessListener { result ->

                listVendor.clear()

                for (doc in result) {

                    val vendor =
                        doc.toObject(
                            VendorSouvenir::class.java
                        )

                    vendor.id = doc.id

                    listVendor.add(vendor)
                }

                adapter.notifyDataSetChanged()

                if (listVendor.isEmpty()) {

                    Toast.makeText(
                        this,
                        "Data vendor souvenir kosong",
                        Toast.LENGTH_SHORT
                    ).show()
                }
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