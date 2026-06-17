package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class WeddingOrganizerActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wedding_organizer)

        val btnNext = findViewById<Button>(R.id.btnNext)

        btnNext.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    WeddingOrganizerListActivity::class.java
                )
            )

        }
    }
}