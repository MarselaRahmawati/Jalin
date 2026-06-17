package com.example.jalin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvNama: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvUsername: TextView
    private lateinit var tvRole: TextView

    private lateinit var btnEdit: Button
    private lateinit var btnChangePassword: Button
    private lateinit var btnRiwayat: Button
    private lateinit var btnFavorit: Button
    private lateinit var btnLogout: Button
    private lateinit var btnDelete: Button

    private lateinit var auth: FirebaseAuth
    private lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_profile
        )

        auth = FirebaseAuth.getInstance()

        val uid =
            auth.currentUser!!.uid

        database =
            FirebaseDatabase.getInstance()
                .reference
                .child("users")
                .child(uid)

        tvNama =
            findViewById(R.id.tvNama)

        tvEmail =
            findViewById(R.id.tvEmail)

        tvUsername =
            findViewById(R.id.tvUsername)

        tvRole =
            findViewById(R.id.tvRole)

        btnEdit =
            findViewById(R.id.btnEdit)

        btnChangePassword =
            findViewById(R.id.btnChangePassword)

        btnRiwayat =
            findViewById(R.id.btnRiwayat)

        btnFavorit =
            findViewById(R.id.btnFavorit)

        btnLogout =
            findViewById(R.id.btnLogout)

        btnDelete =
            findViewById(R.id.btnDelete)

        loadProfile()

        btnEdit.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    EditProfileActivity::class.java
                )
            )
        }

        btnChangePassword.setOnClickListener {

            Toast.makeText(
                this,
                "Fitur Ganti Password",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnRiwayat.setOnClickListener {

            Toast.makeText(
                this,
                "Fitur Riwayat Booking",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnFavorit.setOnClickListener {

            Toast.makeText(
                this,
                "Fitur Vendor Favorit",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnLogout.setOnClickListener {

            auth.signOut()

            startActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                )
            )

            finishAffinity()
        }

        btnDelete.setOnClickListener {

            AlertDialog.Builder(this)
                .setTitle("Hapus Akun")
                .setMessage(
                    "Apakah Anda yakin ingin menghapus akun?"
                )
                .setPositiveButton("Ya") { _, _ ->

                    deleteAccount()
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }

    private fun loadProfile() {

        database.addListenerForSingleValueEvent(
            object : ValueEventListener {

                override fun onDataChange(
                    snapshot: DataSnapshot
                ) {

                    tvNama.text =
                        snapshot.child("nama")
                            .value.toString()

                    tvEmail.text =
                        snapshot.child("email")
                            .value.toString()

                    tvUsername.text =
                        snapshot.child("username")
                            .value.toString()

                    tvRole.text =
                        snapshot.child("role")
                            .value.toString()
                }

                override fun onCancelled(
                    error: DatabaseError
                ) {

                    Toast.makeText(
                        this@ProfileActivity,
                        error.message,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        )
    }

    private fun deleteAccount() {

        val uid =
            auth.currentUser!!.uid

        FirebaseDatabase.getInstance()
            .reference
            .child("users")
            .child(uid)
            .removeValue()

        auth.currentUser?.delete()

        Toast.makeText(
            this,
            "Akun berhasil dihapus",
            Toast.LENGTH_LONG
        ).show()

        startActivity(
            Intent(
                this,
                LoginActivity::class.java
            )
        )

        finishAffinity()
    }

    override fun onResume() {
        super.onResume()

        loadProfile()
    }
}