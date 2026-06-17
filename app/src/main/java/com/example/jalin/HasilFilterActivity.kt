package com.example.jalin

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HasilFilterActivity : AppCompatActivity() {

    private lateinit var rvHasilFilter: RecyclerView
    private lateinit var tvInfoFilter: TextView

    private val listVendor = mutableListOf<Vendor>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hasil_filter)

        rvHasilFilter = findViewById(R.id.rvHasilFilter)
        tvInfoFilter = findViewById(R.id.tvInfoFilter)

        findViewById<ImageView>(R.id.btnBack)
            .setOnClickListener {
                finish()
            }

        val hargaMin =
            intent.getLongExtra("HARGA_MIN", 0)

        val hargaMax =
            intent.getLongExtra("HARGA_MAX", 999999999)

        val vendorDipilih =
            intent.getStringExtra("VENDOR") ?: ""

        tvInfoFilter.text =
            "Vendor : $vendorDipilih | Rp $hargaMin - Rp $hargaMax"

        loadDataVendor()

        val hasilFilter =
            listVendor.filter {

                it.kategori == vendorDipilih &&
                        it.harga in hargaMin..hargaMax
            }

        rvHasilFilter.layoutManager =
            LinearLayoutManager(this)

        rvHasilFilter.adapter =
            FilterAdapter(
                hasilFilter.toMutableList()
            )
    }

    private fun loadDataVendor() {

        listVendor.add(
            Vendor(
                "Azana Make Up Wedding",
                "MUA",
                20000000,
                R.drawable.mua_azana
            )
        )

        listVendor.add(
            Vendor(
                "Yeni Make Up Wedding",
                "MUA",
                35000000,
                R.drawable.mua_yeni
            )
        )

        listVendor.add(
            Vendor(
                "Khadijah Make Up Wedding",
                "MUA",
                70000000,
                R.drawable.mua_khadijah
            )
        )

        listVendor.add(
            Vendor(
                "Jalin Catering",
                "CATERING",
                15000000,
                R.drawable.catering
            )
        )
    }
}