package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class PembayaranActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pembayaran)

        val tvTotalBayar =
            findViewById<TextView>(R.id.tvTotalBayar)

        val btnSudahBayar =
            findViewById<Button>(R.id.btnSudahBayar)

        val totalBayar =
            intent.getLongExtra(
                "TOTAL_BAYAR",
                0
            )

        val idProdukDipilih =
            intent.getStringArrayListExtra(
                "ID_PRODUK_DIPILIH"
            ) ?: arrayListOf()

        tvTotalBayar.text =
            "Total Pembayaran : Rp ${
                String.format("%,d", totalBayar)
            }"

        btnSudahBayar.setOnClickListener {

            idProdukDipilih.forEach { id ->

                db.collection("keranjang")
                    .document(id)
                    .delete()
            }

            Toast.makeText(
                this,
                "Pembayaran Berhasil",
                Toast.LENGTH_LONG
            ).show()

            val intent =
                Intent(
                    this,
                    VendorActivity::class.java
                )

            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)

            finish()
        }
    }

}
