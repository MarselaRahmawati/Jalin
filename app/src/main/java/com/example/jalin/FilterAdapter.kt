package com.example.jalin

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class FilterAdapter(
    private val listVendor: MutableList<Vendor>
) : RecyclerView.Adapter<FilterAdapter.ViewHolder>() {

    class ViewHolder(view: View)
        : RecyclerView.ViewHolder(view) {

        val imgVendor: ImageView =
            view.findViewById(R.id.imgVendor)

        val tvNamaVendor: TextView =
            view.findViewById(R.id.tvNamaVendor)

        val tvHargaVendor: TextView =
            view.findViewById(R.id.tvHargaVendor)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_filter,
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

        holder.imgVendor.setImageResource(
            vendor.gambar
        )

        holder.tvNamaVendor.text =
            vendor.nama

        holder.tvHargaVendor.text =
            "Rp ${String.format("%,d", vendor.harga)}"
    }

    override fun getItemCount(): Int {
        return listVendor.size
    }
}