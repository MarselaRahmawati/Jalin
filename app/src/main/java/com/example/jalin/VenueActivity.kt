package com.example.jalin

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class VenueActivity : AppCompatActivity() {

    private lateinit var rvVendorVenue: RecyclerView
    private lateinit var etCariVendor: EditText
    private lateinit var db: FirebaseFirestore

    private val listVendor =
        mutableListOf<Venue>()

    private val listVendorAsli =
        mutableListOf<Venue>()

    private lateinit var adapter:
            VendorVenueAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_venue
        )

        db = FirebaseFirestore.getInstance()

        rvVendorVenue =
            findViewById(R.id.rvVendorVenue)

        etCariVendor =
            findViewById(R.id.etCariVendor)

        rvVendorVenue.layoutManager =
            LinearLayoutManager(this)

        adapter =
            VendorVenueAdapter(
                listVendor
            )

        rvVendorVenue.adapter =
            adapter

        etCariVendor.addTextChangedListener(
            object : TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {}

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {

                    filterVendor(
                        s.toString()
                    )
                }

                override fun afterTextChanged(
                    s: Editable?
                ) {}
            }
        )

        loadVendorVenue()
    }

    private fun loadVendorVenue() {

        db.collection("vendor_venue")
            .get()
            .addOnSuccessListener { result ->

                listVendor.clear()
                listVendorAsli.clear()

                for (doc in result) {

                    val vendor =
                        doc.toObject(
                            Venue::class.java
                        )

                    vendor.id = doc.id

                    listVendor.add(vendor)
                    listVendorAsli.add(vendor)
                }

                adapter.notifyDataSetChanged()
            }

            .addOnFailureListener {

                Toast.makeText(
                    this,
                    "Gagal mengambil data",
                    Toast.LENGTH_SHORT
                ).show()
            }
    }

    private fun filterVendor(
        keyword: String
    ) {

        listVendor.clear()

        if (keyword.isEmpty()) {

            listVendor.addAll(
                listVendorAsli
            )

        } else {

            val hasilFilter =
                listVendorAsli.filter {

                    it.nama.contains(
                        keyword,
                        ignoreCase = true
                    )
                }

            listVendor.addAll(
                hasilFilter
            )
        }

        adapter.notifyDataSetChanged()
    }
}