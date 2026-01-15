package com.muhammada.sperpodcast.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.muhammada.sperpodcast.R
import com.muhammada.sperpodcast.model.Podcast

class PodcastAdapter(
    private var items: List<Podcast>,
    private val onClick: (Podcast) -> Unit
) : RecyclerView.Adapter<PodcastAdapter.PodcastVH>() {

    class PodcastVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvArtist: TextView = itemView.findViewById(R.id.tvArtist)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PodcastVH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.row_podcast, parent, false)
        return PodcastVH(view)
    }

    override fun onBindViewHolder(holder: PodcastVH, position: Int) {
        val item = items[position]
        holder.tvName.text = item.name
        holder.tvArtist.text = item.artist
        holder.itemView.setOnClickListener { onClick(item) }
    }

    override fun getItemCount(): Int = items.size

    fun update(newItems: List<Podcast>) {
        items = newItems
        notifyDataSetChanged()
    }
}
