package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etEmail = findViewById<EditText>(R.id.etEmail)

        val btnNext = findViewById<Button>(R.id.btnNext)

        btnNext.setOnClickListener {

            val intent = Intent(
                this,
                PasswordActivity::class.java
            )

            intent.putExtra(
                "email",
                etEmail.text.toString()
            )

            startActivity(intent)
        }
    }
}