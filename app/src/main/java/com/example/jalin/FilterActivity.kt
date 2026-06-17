package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FilterActivity : AppCompatActivity() {

    private lateinit var etHargaMin: EditText
    private lateinit var etHargaMax: EditText
    private lateinit var rgVendor: RadioGroup
    private lateinit var btnTampilkanFilter: Button
    private lateinit var btnBack: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_filter)

        etHargaMin = findViewById(R.id.etHargaMin)
        etHargaMax = findViewById(R.id.etHargaMax)
        rgVendor = findViewById(R.id.rgVendor)
        btnTampilkanFilter = findViewById(R.id.btnTampilkanFilter)
        btnBack = findViewById(R.id.btnBack)

        btnBack.setOnClickListener {
            finish()
        }

        btnTampilkanFilter.setOnClickListener {

            val hargaMin =
                etHargaMin.text.toString().trim()

            val hargaMax =
                etHargaMax.text.toString().trim()

            if (hargaMin.isEmpty() || hargaMax.isEmpty()) {

                Toast.makeText(
                    this,
                    "Masukkan harga minimal dan maksimal",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            if (rgVendor.checkedRadioButtonId == -1) {

                Toast.makeText(
                    this,
                    "Pilih vendor terlebih dahulu",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val vendorDipilih =
                when (rgVendor.checkedRadioButtonId) {

                    R.id.rbWO -> "WO"

                    R.id.rbMua -> "MUA"

                    R.id.rbCatering -> "CATERING"

                    R.id.rbFoto -> "FOTO"

                    R.id.rbVenue -> "VENUE"

                    R.id.rbDekorasi -> "DEKORASI"

                    R.id.rbSouvenir -> "SOUVENIR"

                    else -> ""
                }

            val intent =
                Intent(
                    this,
                    HasilFilterActivity::class.java
                )

            intent.putExtra(
                "HARGA_MIN",
                hargaMin.toLong()
            )

            intent.putExtra(
                "HARGA_MAX",
                hargaMax.toLong()
            )

            intent.putExtra(
                "VENDOR",
                vendorDipilih
            )

            startActivity(intent)
        }
    }
}