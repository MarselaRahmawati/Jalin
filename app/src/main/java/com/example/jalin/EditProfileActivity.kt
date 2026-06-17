package com.example.jalin

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class EditProfileActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etUsername: EditText
    private lateinit var etNoHp: EditText
    private lateinit var etAlamat: EditText
    private lateinit var btnSimpan: Button

    private lateinit var auth: FirebaseAuth
    private lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_edit_profile
        )

        auth = FirebaseAuth.getInstance()

        val uid =
            auth.currentUser!!.uid

        database =
            FirebaseDatabase.getInstance()
                .reference
                .child("users")
                .child(uid)

        etNama =
            findViewById(R.id.etNama)

        etUsername =
            findViewById(R.id.etUsername)

        etNoHp =
            findViewById(R.id.etNoHp)

        etAlamat =
            findViewById(R.id.etAlamat)

        btnSimpan =
            findViewById(R.id.btnSimpan)

        loadData()

        btnSimpan.setOnClickListener {

            val data =
                HashMap<String, Any>()

            data["nama"] =
                etNama.text.toString()

            data["username"] =
                etUsername.text.toString()

            data["noHp"] =
                etNoHp.text.toString()

            data["alamat"] =
                etAlamat.text.toString()

            database.updateChildren(data)

            Toast.makeText(
                this,
                "Profil berhasil diperbarui",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }

    private fun loadData() {

        database.addListenerForSingleValueEvent(
            object : ValueEventListener {

                override fun onDataChange(
                    snapshot: DataSnapshot
                ) {

                    etNama.setText(
                        snapshot.child("nama")
                            .value.toString()
                    )

                    etUsername.setText(
                        snapshot.child("username")
                            .value.toString()
                    )

                    etNoHp.setText(
                        snapshot.child("noHp")
                            .value?.toString() ?: ""
                    )

                    etAlamat.setText(
                        snapshot.child("alamat")
                            .value?.toString() ?: ""
                    )
                }

                override fun onCancelled(
                    error: DatabaseError
                ) {
                }
            }
        )
    }
}