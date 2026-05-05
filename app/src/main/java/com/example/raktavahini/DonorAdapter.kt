package com.example.raktavahini

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.raktavahini.model.Donor

class DonorAdapter(
    private val ctx: Context,
    private val list: ArrayList<Donor>
) : RecyclerView.Adapter<DonorAdapter.VH>() {

    class VH(val v: View) : RecyclerView.ViewHolder(v) {
        val text1: TextView = v.findViewById(android.R.id.text1)
        val text2: TextView = v.findViewById(android.R.id.text2)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(ctx)
            .inflate(android.R.layout.simple_list_item_2, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val donor = list[position]

        holder.text1.text = "${donor.name}  •  ${donor.bloodGroup}"
        holder.text2.text = "📍 ${donor.location}  |  Tap to call"

        holder.v.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:${donor.phone}")
            ctx.startActivity(intent)
        }
    }

    override fun getItemCount() = list.size
}