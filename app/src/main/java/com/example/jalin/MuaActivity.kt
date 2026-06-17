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

class MuaActivity : AppCompatActivity() {

    private lateinit var rvVendorMua: RecyclerView
    private lateinit var etCariVendor: EditText
    private lateinit var db: FirebaseFirestore

    private val listVendor =
        mutableListOf<VendorMua>()

    private val listVendorAsli =
        mutableListOf<VendorMua>()

    private lateinit var adapter:
            VendorMuaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_mua
        )

        db = FirebaseFirestore.getInstance()

        rvVendorMua =
            findViewById(R.id.rvVendorMua)

        etCariVendor =
            findViewById(R.id.etCariVendor)

        rvVendorMua.layoutManager =
            LinearLayoutManager(this)

        adapter =
            VendorMuaAdapter(
                listVendor
            )

        rvVendorMua.adapter =
            adapter

        loadVendorMua()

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
    }

    private fun loadVendorMua() {

        db.collection("vendor_mua")
            .get()
            .addOnSuccessListener { result ->

                Log.d(
                    "FIREBASE_MUA",
                    "Jumlah data = ${result.size()}"
                )

                listVendor.clear()
                listVendorAsli.clear()

                for (doc in result) {

                    val vendor =
                        doc.toObject(
                            VendorMua::class.java
                        )

                    vendor.id =
                        doc.id

                    listVendor.add(
                        vendor
                    )

                    listVendorAsli.add(
                        vendor
                    )
                }

                adapter.notifyDataSetChanged()

                if (listVendor.isEmpty()) {

                    Toast.makeText(
                        this,
                        "Data vendor kosong",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            .addOnFailureListener { e ->

                Log.e(
                    "FIREBASE_MUA",
                    e.message.toString()
                )

                Toast.makeText(
                    this,
                    "Gagal mengambil data: ${e.message}",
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

            val hasil =
                listVendorAsli.filter {

                    it.nama.contains(
                        keyword,
                        ignoreCase = true
                    )
                }

            listVendor.addAll(
                hasil
            )
        }

        adapter.notifyDataSetChanged()
    }
}