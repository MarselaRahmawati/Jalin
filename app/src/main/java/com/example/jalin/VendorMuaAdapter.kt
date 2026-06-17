package com.example.jalin

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VendorMuaAdapter(
    private val listVendor: List<VendorMua>
) : RecyclerView.Adapter<VendorMuaAdapter.ViewHolder>() {

    class ViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val imgVendor: ImageView =
            view.findViewById(R.id.imgVendor)

        val tvNama: TextView =
            view.findViewById(R.id.tvNama)

        val tvKategori: TextView =
            view.findViewById(R.id.tvKategori)

        val tvKlien: TextView =
            view.findViewById(R.id.tvKlien)

        val tvLokasi: TextView =
            view.findViewById(R.id.tvLokasi)

        val tvRating: TextView =
            view.findViewById(R.id.tvRating)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_vendor_mua,
                    parent,
                    false
                )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val vendor =
            listVendor[position]

        holder.tvNama.text =
            vendor.nama

        holder.tvKategori.text =
            vendor.kategori

        holder.tvKlien.text =
            "👤 ${vendor.review}"

        holder.tvLokasi.text =
            "📍 ${vendor.lokasi}"

        holder.tvRating.text =
            "⭐⭐⭐⭐⭐ (${vendor.rating})"

        if (vendor.gambar.isNotEmpty()) {

            val imageRes =
                holder.itemView.context.resources
                    .getIdentifier(
                        vendor.gambar,
                        "drawable",
                        holder.itemView.context.packageName
                    )

            if (imageRes != 0) {

                holder.imgVendor.setImageResource(
                    imageRes
                )
            }
        }

        holder.itemView.setOnClickListener {

            val intent =
                Intent(
                    holder.itemView.context,
                    VendorDetailActivity::class.java
                )

            intent.putExtra(
                "NAMA_VENDOR",
                vendor.nama
            )

            holder.itemView.context.startActivity(
                intent
            )
        }
    }

    override fun getItemCount(): Int {
        return listVendor.size
    }
}