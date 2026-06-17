package com.example.jalin

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale

class PaketWeddingOrganizerAdapter(
    private val listPaket: MutableList<PaketWeddingOrganizer>
) : RecyclerView.Adapter<PaketWeddingOrganizerAdapter.ViewHolder>() {

    class ViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val imgPaket: ImageView =
            view.findViewById(R.id.imgPaket)

        val tvNamaPaket: TextView =
            view.findViewById(R.id.tvNamaPaket)

        val tvHarga: TextView =
            view.findViewById(R.id.tvHarga)

        val btnDetail: Button =
            view.findViewById(R.id.btnDetail)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_paket_wedding_organizer,
                    parent,
                    false
                )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val paket = listPaket[position]

        holder.tvNamaPaket.text =
            paket.nama

        val formatRupiah =
            NumberFormat.getCurrencyInstance(
                Locale("id", "ID")
            )

        holder.tvHarga.text =
            formatRupiah.format(
                paket.harga
            )

        val imageRes =
            holder.itemView.context.resources
                .getIdentifier(
                    paket.gambar,
                    "drawable",
                    holder.itemView.context.packageName
                )

        if (imageRes != 0) {

            holder.imgPaket.setImageResource(
                imageRes
            )
        }

        holder.btnDetail.setOnClickListener {

            val intent =
                Intent(
                    holder.itemView.context,
                    DetailPaketActivity::class.java
                )

            intent.putExtra(
                "PAKET",
                paket.nama
            )

            intent.putExtra(
                "HARGA",
                paket.harga
            )

            intent.putExtra(
                "GAMBAR",
                paket.gambar
            )

            intent.putExtra(
                "DESKRIPSI",
                paket.deskripsi
            )

            intent.putExtra(
                "VENDOR",
                paket.vendor
            )

            holder.itemView.context.startActivity(
                intent
            )
        }
    }

    override fun getItemCount(): Int {
        return listPaket.size
    }

}
