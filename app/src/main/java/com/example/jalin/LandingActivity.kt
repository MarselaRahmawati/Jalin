package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class LandingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_landing)

        val logo = findViewById<ImageView>(R.id.logoJalin)

        // animasi zoom
        logo.animate()
            .scaleX(1.3f)
            .scaleY(1.3f)
            .setDuration(1500)
            .start()

        // pindah ke welcome activity
        Handler(Looper.getMainLooper()).postDelayed({

            val intent = Intent(
                this@LandingActivity,
                WelcomeActivity::class.java
            )

            startActivity(intent)
            finish()

        }, 2000)
    }
}