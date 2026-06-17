package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class VendorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_vendor
        )

        val imgVendorMua =
            findViewById<ImageView>(
                R.id.imgVendorMua
            )

        val imgVendorFotografer =
            findViewById<ImageView>(
                R.id.imgVendorFotografer
            )

        val imgVendorVenue =
            findViewById<ImageView>(
                R.id.imgVendorVenue
            )

        val imgVendorDekorasi =
            findViewById<ImageView>(
                R.id.imgVendorDekorasi
            )

        val imgVendorCatering =
            findViewById<ImageView>(
                R.id.imgVendorCatering
            )

        val imgVendorSouvenir =
            findViewById<ImageView>(
                R.id.imgVendorSouvenir
            )

        // MUA
        imgVendorMua.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    MuaActivity::class.java
                )
            )
        }

        // Fotografer
        imgVendorFotografer.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    FotograferActivity::class.java
                )
            )
        }

        // Venue
        imgVendorVenue.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    VenueActivity::class.java
                )
            )
        }

        // Dekorasi
        imgVendorDekorasi.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    DekorasiActivity::class.java
                )
            )
        }

        // Catering
        imgVendorCatering.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    CateringActivity::class.java
                )
            )
        }

        // Souvenir
        imgVendorSouvenir.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    SouvenirActivity::class.java
                )
            )
        }
    }
}