package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etNama =
            findViewById<EditText>(R.id.etNama)

        val etUsername =
            findViewById<EditText>(R.id.etUsername)

        val etEmail =
            findViewById<EditText>(R.id.etEmail)

        val btnNext =
            findViewById<Button>(R.id.btnNext)

        btnNext.setOnClickListener {

            val nama =
                etNama.text.toString()

            val username =
                etUsername.text.toString()

            val email =
                etEmail.text.toString()

            if (nama.isEmpty()
                || username.isEmpty()
                || email.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Isi semua data",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val intent = Intent(
                    this,
                    PasswordActivity::class.java
                )

                // kirim email
                intent.putExtra(
                    "email",
                    email
                )

                // kirim nama
                intent.putExtra(
                    "nama",
                    nama
                )

                // kirim username
                intent.putExtra(
                    "username",
                    username
                )

                startActivity(intent)
            }
        }
    }
}