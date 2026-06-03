package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class PasswordActivity : AppCompatActivity() {

    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_password)

        // firebase auth
        auth = FirebaseAuth.getInstance()

        // realtime database
        val database =
            FirebaseDatabase.getInstance().reference

        // input
        val etPassword =
            findViewById<EditText>(R.id.etPassword)

        val etConfirm =
            findViewById<EditText>(R.id.etConfirm)

        // button
        val btnCreate =
            findViewById<Button>(R.id.btnCreateAccount)

        // ambil data dari register
        val email =
            intent.getStringExtra("email")

        val nama =
            intent.getStringExtra("nama")

        val username =
            intent.getStringExtra("username")

        btnCreate.setOnClickListener {

            val password =
                etPassword.text.toString()

            val confirm =
                etConfirm.text.toString()

            // cek kosong
            if (password.isEmpty()
                || confirm.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Isi password terlebih dahulu",
                    Toast.LENGTH_SHORT
                ).show()

            }

            // cek password sama
            else if (password != confirm) {

                Toast.makeText(
                    this,
                    "Password tidak sama",
                    Toast.LENGTH_SHORT
                ).show()

            }

            else {

                // create auth firebase
                auth.createUserWithEmailAndPassword(
                    email!!,
                    password
                ).addOnCompleteListener {

                    if (it.isSuccessful) {

                        // ambil uid user
                        val uid =
                            auth.currentUser!!.uid

                        // object user
                        val user = User(

                            nama,
                            username,
                            email,
                            "customer"

                        )

                        // simpan ke realtime database
                        database.child("users")
                            .child(uid)
                            .setValue(user)

                        Toast.makeText(
                            this,
                            "Akun berhasil dibuat",
                            Toast.LENGTH_LONG
                        ).show()

                        // pindah login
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