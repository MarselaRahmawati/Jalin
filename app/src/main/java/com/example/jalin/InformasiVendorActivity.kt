package com.example.jalin

import android.content.Intent // Jangan lupa import Intent
import android.os.Bundle
import android.widget.Button // Jangan lupa import Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class InformasiVendorActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_informasi_vendor)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- TAMBAHAN LOGIKA TOMBOL ---

        // Tombol Portofolio
        findViewById<Button>(R.id.btnPortofolio).setOnClickListener {
            val intent = Intent(this, PortofolioActivity::class.java)
            startActivity(intent)
        }

        // Tombol Kembali
        findViewById<Button>(R.id.btnKembali).setOnClickListener {
            finish() // Menutup activity ini dan kembali ke halaman sebelumnya
        }
    }
}