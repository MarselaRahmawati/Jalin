package com.example.jalin

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class WeddingOrganizerAdapter(
    private val listWO: MutableList<WeddingOrganizer>
) : RecyclerView.Adapter<WeddingOrganizerAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgWO: ImageView = view.findViewById(R.id.imgWO)
        val tvNamaWO: TextView = view.findViewById(R.id.tvNamaWO)
        val tvKategori: TextView = view.findViewById(R.id.tvKategori)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_wedding_organizer, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val wo = listWO[position]

        android.util.Log.d(
            "ADAPTER_WO",
            "POS=$position NAMA=${wo.nama} GAMBAR=${wo.gambar}"
        )

        holder.tvNamaWO.text = wo.nama
        holder.tvKategori.text = "Wedding Organizer"

        val imageRes = holder.itemView.context.resources.getIdentifier(
            wo.gambar,
            "drawable",
            holder.itemView.context.packageName
        )

        if (imageRes != 0) {
            holder.imgWO.setImageResource(imageRes)
        }

        // REVISI: Menambahkan pengiriman ID agar bisa di-query di halaman berikutnya
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, PaketWeddingOrganizerActivity::class.java).apply {
                putExtra("EXTRA_WO_ID", wo.id)
                putExtra("NAMA_VENDOR", wo.nama)
                putExtra("GAMBAR_VENDOR", wo.gambar)
            }
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return listWO.size
    }
}