package com.example.jalin

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class KeranjangAdapter(
    private val listProduk: MutableList<Produk>,
    private val onCheckedChanged: () -> Unit
) : RecyclerView.Adapter<KeranjangAdapter.ViewHolder>() {

    private val db = FirebaseFirestore.getInstance()

    class ViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val cardProduk: CardView =
            view.findViewById(R.id.cardProduk)

        val cbPilih: CheckBox =
            view.findViewById(R.id.cbPilih)

        val imgProduk: ImageView =
            view.findViewById(R.id.imgProduk)

        val namaProduk: TextView =
            view.findViewById(R.id.tvNamaProduk)

        val paketProduk: TextView =
            view.findViewById(R.id.tvPaket)

        val hargaProduk: TextView =
            view.findViewById(R.id.tvHargaProduk)

        val btnHapus: ImageView =
            view.findViewById(R.id.btnHapus)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_keranjang,
                    parent,
                    false
                )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val produk = listProduk[position]

        holder.namaProduk.text =
            produk.nama

        holder.paketProduk.text =
            produk.paket

        holder.hargaProduk.text =
            produk.harga

        // Tampilkan gambar sesuai vendor
        if (produk.gambar.isNotEmpty()) {

            val imageRes =
                holder.itemView.context.resources
                    .getIdentifier(
                        produk.gambar,
                        "drawable",
                        holder.itemView.context.packageName
                    )

            if (imageRes != 0) {

                holder.imgProduk.setImageResource(
                    imageRes
                )
            }
        }

        holder.cbPilih.setOnCheckedChangeListener(
            null
        )

        holder.cbPilih.isChecked =
            produk.dipilih

        if (produk.dipilih) {

            holder.cardProduk.setCardBackgroundColor(
                Color.parseColor("#FCE4EC")
            )

        } else {

            holder.cardProduk.setCardBackgroundColor(
                Color.WHITE
            )
        }

        holder.cbPilih.setOnCheckedChangeListener {
                _,
                isChecked ->

            produk.dipilih =
                isChecked

            if (isChecked) {

                holder.cardProduk.setCardBackgroundColor(
                    Color.parseColor("#FCE4EC")
                )

            } else {

                holder.cardProduk.setCardBackgroundColor(
                    Color.WHITE
                )
            }

            onCheckedChanged()
        }

        holder.btnHapus.setOnClickListener {

            AlertDialog.Builder(
                holder.itemView.context
            )
                .setTitle(
                    "Hapus Produk"
                )
                .setMessage(
                    "Apakah Anda yakin ingin menghapus produk ini dari keranjang?"
                )
                .setNegativeButton(
                    "Tidak"
                ) { dialog, _ ->

                    dialog.dismiss()
                }
                .setPositiveButton(
                    "Ya, Hapus"
                ) { _, _ ->

                    db.collection(
                        "keranjang"
                    )
                        .document(
                            produk.id
                        )
                        .delete()
                        .addOnSuccessListener {

                            Toast.makeText(
                                holder.itemView.context,
                                "Produk berhasil dihapus",
                                Toast.LENGTH_SHORT
                            ).show()

                            listProduk.removeAt(
                                position
                            )

                            notifyItemRemoved(
                                position
                            )

                            notifyItemRangeChanged(
                                position,
                                listProduk.size
                            )

                            onCheckedChanged()
                        }
                }
                .show()
        }
    }

    override fun getItemCount(): Int {
        return listProduk.size
    }

}
