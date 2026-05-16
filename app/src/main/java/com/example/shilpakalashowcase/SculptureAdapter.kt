package com.example.shilpakalashowcase

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SculptureAdapter(
    private val list: List<Sculpture>,
    private val context: Context
) : RecyclerView.Adapter<SculptureAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.image)
        val title: TextView = itemView.findViewById(R.id.title)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_sculpture, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.title.text = item.title

        val imageResId = context.resources.getIdentifier(
            item.image,
            "drawable",
            context.packageName
        )
        holder.image.setImageResource(imageResId)

        holder.itemView.setOnClickListener {
            val intent = Intent(context, DetailActivity::class.java)
            intent.putExtra("title", item.title)
            intent.putExtra("desc", item.desc)
            intent.putExtra("image", item.image)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = list.size
}