package com.example.music

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SongAdapter(
    private val songs: List<Song>,
    private val onItemClick: (Int) -> Unit
) : RecyclerView.Adapter<SongAdapter.SongViewHolder>() {

    class SongViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgCoverItem: ImageView = view.findViewById(R.id.imgCoverItem)
        val tvSongTitleItem: TextView = view.findViewById(R.id.tvSongTitleItem)
        val tvArtistItem: TextView = view.findViewById(R.id.tvArtistItem)
        val imgDownload: ImageView = view.findViewById(R.id.imgDownload)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SongViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_song, parent, false)
        return SongViewHolder(view)
    }

    override fun onBindViewHolder(holder: SongViewHolder, position: Int) {
        val song = songs[position]
        holder.imgCoverItem.setImageResource(song.cover)
        holder.tvSongTitleItem.text = song.title
        holder.tvArtistItem.text = song.artist

        holder.itemView.setOnClickListener {
            onItemClick(position)
        }

        // animación de toque en el icono de descarga
        holder.imgDownload.setOnClickListener {
            holder.imgDownload.animate().rotationBy(360f).setDuration(400).start()
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, MainActivity::class.java)
            intent.putExtra("songIndex", position) // 🔹 enviamos el índice correcto
            holder.itemView.context.startActivity(intent)
        }

    }

    override fun getItemCount() = songs.size
}
