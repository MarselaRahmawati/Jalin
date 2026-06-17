package com.example.jalin

import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.SearchView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class WeddingOrganizerListActivity : AppCompatActivity() {

    private lateinit var rvWO: RecyclerView
    private lateinit var searchWO: SearchView
    private lateinit var btnBack: ImageView

    private lateinit var adapter: WeddingOrganizerAdapter

    private val listWO = mutableListOf<WeddingOrganizer>()
    private val listFilter = mutableListOf<WeddingOrganizer>()

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wedding_organizer_list)

        rvWO = findViewById(R.id.rvWO)
        searchWO = findViewById(R.id.searchWO)
        btnBack = findViewById(R.id.btnBack)

        rvWO.layoutManager = LinearLayoutManager(this)

        adapter = WeddingOrganizerAdapter(listFilter)
        rvWO.adapter = adapter

        loadDataWO()

        btnBack.setOnClickListener {
            finish()
        }

        searchWO.setOnQueryTextListener(
            object : SearchView.OnQueryTextListener {

                override fun onQueryTextSubmit(query: String?): Boolean {
                    return false
                }

                override fun onQueryTextChange(newText: String?): Boolean {
                    filterData(newText ?: "")
                    return true
                }
            }
        )
    }

    private fun loadDataWO() {

        db.collection("wedding_organizer")
            .get()
            .addOnSuccessListener { result ->

                listWO.clear()

                Log.d("CEK_WO", "Jumlah Dokumen = ${result.size()}")

                for (doc in result) {

                    Log.d(
                        "CEK_WO",
                        "DOC=${doc.id} DATA=${doc.data}"
                    )

                    try {

                        val wo = WeddingOrganizer()

                        wo.id = doc.id

                        wo.nama =
                            doc.get("nama")
                                ?.toString()
                                ?.trim()
                                ?: ""

                        wo.lokasi =
                            doc.get("lokasi")
                                ?.toString()
                                ?.trim()
                                ?: ""

                        wo.gambar =
                            doc.get("gambar")
                                ?.toString()
                                ?.trim()
                                ?: ""

                        val hargaData =
                            doc.get("harga")

                        wo.harga =
                            when (hargaData) {

                                is Long -> hargaData

                                is Int -> hargaData.toLong()

                                is Double -> hargaData.toLong()

                                is String ->
                                    hargaData.toLongOrNull() ?: 0

                                else -> 0
                            }

                        Log.d(
                            "CEK_WO",
                            "ID=${wo.id} | NAMA=${wo.nama} | GAMBAR=${wo.gambar}"
                        )

                        listWO.add(wo)

                    } catch (e: Exception) {

                        Log.e(
                            "CEK_WO",
                            "Error Parsing",
                            e
                        )
                    }
                }

                listFilter.clear()
                listFilter.addAll(listWO)

                adapter.notifyDataSetChanged()

                Toast.makeText(
                    this,
                    "Jumlah Vendor = ${listWO.size}",
                    Toast.LENGTH_SHORT
                ).show()
            }

            .addOnFailureListener { e ->

                Log.e(
                    "CEK_WO",
                    "Firestore Error",
                    e
                )

                Toast.makeText(
                    this,
                    "Gagal memuat data : ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
    }

    private fun filterData(keyword: String) {

        listFilter.clear()

        if (keyword.isEmpty()) {

            listFilter.addAll(listWO)

        } else {

            for (wo in listWO) {

                if (
                    wo.nama.contains(
                        keyword,
                        ignoreCase = true
                    )
                ) {

                    listFilter.add(wo)
                }
            }
        }

        adapter.notifyDataSetChanged()
    }

}
