package com.example.jalin

import android.graphics.Color
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ChatAdapter(
    private val listChat: MutableList<Chat>
) : RecyclerView.Adapter<ChatAdapter.ViewHolder>() {

    class ViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val tvPesan: TextView =
            view.findViewById(R.id.tvPesan)

        val layoutChat: LinearLayout =
            view.findViewById(R.id.layoutChat)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_chat,
                    parent,
                    false
                )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val chat = listChat[position]

        holder.tvPesan.text = chat.pesan

        if (chat.pengirim == "user") {

            holder.layoutChat.gravity =
                Gravity.END

            holder.tvPesan.setBackgroundColor(
                Color.parseColor("#DCF8C6")
            )

        } else {

            holder.layoutChat.gravity =
                Gravity.START

            holder.tvPesan.setBackgroundColor(
                Color.parseColor("#F8BBD0")
            )
        }
    }

    override fun getItemCount(): Int {
        return listChat.size
    }
}