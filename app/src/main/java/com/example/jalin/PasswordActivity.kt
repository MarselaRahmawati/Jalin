package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class PasswordActivity : AppCompatActivity() {

    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_password)

        auth = FirebaseAuth.getInstance()

        val etPassword =
            findViewById<EditText>(R.id.etPassword)

        val etConfirm =
            findViewById<EditText>(R.id.etConfirm)

        val btnCreate =
            findViewById<Button>(R.id.btnCreateAccount)

        val email =
            intent.getStringExtra("email")

        btnCreate.setOnClickListener {

            Toast.makeText(
                this,
                "Button berhasil diklik",
                Toast.LENGTH_SHORT
            ).show()

            val password =
                etPassword.text.toString()

            val confirm =
                etConfirm.text.toString()

            if (password != confirm) {

                Toast.makeText(
                    this,
                    "Password tidak sama",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                auth.createUserWithEmailAndPassword(
                    email!!,
                    password
                ).addOnCompleteListener {

                    if (it.isSuccessful) {

                        Toast.makeText(
                            this,
                            "Akun berhasil dibuat",
                            Toast.LENGTH_LONG
                        ).show()

                        startActivity(
                            Intent(
                                this,
                                LoginActivity::class.java
                            )
                        )

                        finish()

                    } else {

                        Toast.makeText(
                            this,
                            it.exception?.message,
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
        }
    }
}