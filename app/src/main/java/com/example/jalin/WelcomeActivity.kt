package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        // ambil button dari XML
        val btnCustomer = findViewById<Button>(R.id.btnCustomer)
        val btnVendor = findViewById<Button>(R.id.btnVendor)

        // klik customer
        btnCustomer.setOnClickListener {

            val intent = Intent(
                this,
                LoginActivity::class.java
            )

            startActivity(intent)
        }

        // klik vendor
        btnVendor.setOnClickListener {

            val intent = Intent(
                this,
                LoginActivity::class.java
            )

            startActivity(intent)
        }
    }
}