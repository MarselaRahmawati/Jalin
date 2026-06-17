package com.example.jalin

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ChatVendorActivity : AppCompatActivity() {

    private lateinit var rvChat: RecyclerView
    private lateinit var etPesan: EditText
    private lateinit var btnKirim: Button
    private lateinit var tvNamaVendor: TextView

    private val listChat =
        mutableListOf<Chat>()

    private lateinit var adapter: ChatAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_chat_vendor
        )

        rvChat =
            findViewById(R.id.rvChat)

        etPesan =
            findViewById(R.id.etPesan)

        btnKirim =
            findViewById(R.id.btnKirim)

        tvNamaVendor =
            findViewById(R.id.tvNamaVendor)

        rvChat.layoutManager =
            LinearLayoutManager(this)

        adapter =
            ChatAdapter(listChat)

        rvChat.adapter =
            adapter

        val namaVendor =
            intent.getStringExtra(
                "NAMA_VENDOR"
            ) ?: "Vendor"

        android.util.Log.d(
            "CHAT_VENDOR",
            "Vendor diterima = $namaVendor"
        )

        val namaVendorLengkap =
            when {

                namaVendor.contains(
                    "ANAKINDO",
                    true
                ) -> "ANAKINDO WEDDING ORGANIZER"

                namaVendor.contains(
                    "AZANA",
                    true
                ) -> "AZANA MAKE UP WEDDING"

                namaVendor.contains(
                    "GLAMOR",
                    true
                ) -> "GLAMOR WEDDING ORGANIZER"

                namaVendor.contains(
                    "AMARANTA",
                    true
                ) -> "AMARANTA WEDDING ORGANIZER"

                namaVendor.contains(
                    "NIKAHMU",
                    true
                ) -> "NIKAHMU WEDDING ORGANIZER"

                namaVendor.contains(
                    "SAND",
                    true
                ) -> "SAND WEDDING ORGANIZER"

                else -> namaVendor.uppercase()
            }

        tvNamaVendor.text =
            namaVendorLengkap

        listChat.add(
            Chat(
                "Halo Kak 😊 Selamat datang di $namaVendorLengkap. Ada yang bisa kami bantu?",
                "vendor"
            )
        )

        adapter.notifyDataSetChanged()

        btnKirim.setOnClickListener {

            val pesanUser =
                etPesan.text.toString().trim()

            if (pesanUser.isEmpty()) {
                return@setOnClickListener
            }

            listChat.add(
                Chat(
                    pesanUser,
                    "user"
                )
            )

            val balasan = when {

                pesanUser.contains(
                    "halo",
                    true
                ) ||
                        pesanUser.contains(
                            "hai",
                            true
                        ) ||
                        pesanUser.contains(
                            "hi",
                            true
                        ) ->

                    "Halo Kak 😊 Ada yang bisa kami bantu?"

                pesanUser.contains(
                    "harga",
                    true
                ) ||
                        pesanUser.contains(
                            "biaya",
                            true
                        ) ->

                    "Untuk informasi harga lengkap, silakan lihat daftar paket pada vendor $namaVendorLengkap."

                pesanUser.contains(
                    "paket",
                    true
                ) ->

                    "Vendor $namaVendorLengkap memiliki beberapa pilihan paket yang bisa disesuaikan dengan kebutuhan Kakak."

                pesanUser.contains(
                    "booking",
                    true
                ) ||
                        pesanUser.contains(
                            "reservasi",
                            true
                        ) ->

                    "Silakan gunakan fitur Booking Tanggal untuk melakukan reservasi."

                pesanUser.contains(
                    "tanggal",
                    true
                ) ||
                        pesanUser.contains(
                            "jadwal",
                            true
                        ) ->

                    "Silakan cek ketersediaan tanggal melalui halaman Booking."

                pesanUser.contains(
                    "alamat",
                    true
                ) ||
                        pesanUser.contains(
                            "lokasi",
                            true
                        ) ->

                    "Silakan lihat informasi vendor pada halaman detail vendor."

                pesanUser.contains(
                    "terima kasih",
                    true
                ) ||
                        pesanUser.contains(
                            "makasih",
                            true
                        ) ->

                    "Sama-sama Kak 😊"

                else ->

                    "Terima kasih telah menghubungi $namaVendorLengkap. Tim kami akan segera membantu Anda 😊"
            }

            listChat.add(
                Chat(
                    balasan,
                    "vendor"
                )
            )

            adapter.notifyDataSetChanged()

            rvChat.scrollToPosition(
                listChat.size - 1
            )

            etPesan.setText("")
        }
    }
}