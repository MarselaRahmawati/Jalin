package com.example.jalin

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class FotograferActivity : AppCompatActivity() {

    private lateinit var rvVendorFotografer: RecyclerView
    private lateinit var etCariVendor: EditText
    private lateinit var db: FirebaseFirestore

    private val listVendor =
        mutableListOf<VendorFotografer>()

    private val listVendorAsli =
        mutableListOf<VendorFotografer>()

    private lateinit var adapter:
            VendorFotograferAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_fotografer
        )

        db = FirebaseFirestore.getInstance()

        rvVendorFotografer =
            findViewById(R.id.rvVendorFotografer)

        etCariVendor =
            findViewById(R.id.etCariVendor)

        rvVendorFotografer.layoutManager =
            LinearLayoutManager(this)

        adapter =
            VendorFotograferAdapter(
                listVendor
            )

        rvVendorFotografer.adapter =
            adapter

        etCariVendor.addTextChangedListener(
            object : TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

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
                ) {
                }
            }
        )

        loadVendorFotografer()
    }

    private fun loadVendorFotografer() {

        db.collection("vendor_fotografer")
            .get()
            .addOnSuccessListener { result ->

                listVendor.clear()
                listVendorAsli.clear()

                for (doc in result) {

                    Log.d(
                        "FOTOGRAFER_DATA",
                        doc.data.toString()
                    )

                    val vendor =
                        doc.toObject(
                            VendorFotografer::class.java
                        )

                    Log.d(
                        "FOTOGRAFER_DATA",
                        "Nama=${vendor.nama}, Review=${vendor.review}, Rating=${vendor.rating}"
                    )

                    vendor.id = doc.id

                    listVendor.add(vendor)
                    listVendorAsli.add(vendor)
                }

                adapter.notifyDataSetChanged()

                Log.d(
                    "FOTOGRAFER",
                    "Jumlah vendor = ${listVendor.size}"
                )

                for (vendor in listVendor) {

                    Log.d(
                        "FOTOGRAFER_LIST",
                        "${vendor.nama} | Review=${vendor.review}"
                    )
                }
            }
            .addOnFailureListener { e ->

                Log.e(
                    "FOTOGRAFER_ERROR",
                    e.message.toString()
                )

                Toast.makeText(
                    this,
                    e.message,
                    Toast.LENGTH_LONG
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