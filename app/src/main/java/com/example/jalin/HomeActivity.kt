package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var navSale: ImageView
    private lateinit var navKerjasama: ImageView
    private lateinit var navHome: ImageView
    private lateinit var navWO: ImageView
    private lateinit var navProfile: ImageView

    private lateinit var btnVendor: Button
    private lateinit var btnFilter: Button
    private lateinit var btnWO: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Tombol Vendor
        btnVendor = findViewById(R.id.btnVendor)

        btnVendor.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    VendorActivity::class.java
                )
            )
        }

        // Tombol Wedding Organizer
        btnWO = findViewById(R.id.btnWO)

        btnWO.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    WeddingOrganizerActivity::class.java
                )
            )
        }

        // Tombol Filter
        btnFilter = findViewById(R.id.btnFilter)

        btnFilter.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    FilterActivity::class.java
                )
            )
        }

        // Bottom Navigation
        navSale = findViewById(R.id.navSale)
        navKerjasama = findViewById(R.id.navKerjasama)
        navHome = findViewById(R.id.navHome)
        navWO = findViewById(R.id.navWO)
        navProfile = findViewById(R.id.navProfile)

        navSale.setOnClickListener {
            Toast.makeText(
                this,
                "Menu Sale",
                Toast.LENGTH_SHORT
            ).show()
        }

        navKerjasama.setOnClickListener {
            Toast.makeText(
                this,
                "Menu Kerjasama",
                Toast.LENGTH_SHORT
            ).show()
        }

        navHome.setOnClickListener {
            Toast.makeText(
                this,
                "Anda sedang berada di Home",
                Toast.LENGTH_SHORT
            ).show()
        }

        navWO.setOnClickListener {
            Toast.makeText(
                this,
                "Menu Wedding Organizer",
                Toast.LENGTH_SHORT
            ).show()
        }

        navProfile.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ProfileActivity::class.java
                )
            )
        }
    }
}