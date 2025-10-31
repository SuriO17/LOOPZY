package com.example.music

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PlaylistActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playlist)

        val recycler = findViewById<RecyclerView>(R.id.recyclerPlaylist)
        recycler.layoutManager = LinearLayoutManager(this)

        val songs = listOf(

            Song("Perfect", "Ed Sheeran", R.drawable.cover1, R.raw.song1, R.drawable.fondo),
            Song("Soñé", "Zoé", R.drawable.cover2, R.raw.song2, R.drawable.fondo1) ,
                    Song("La Gloria Eres Tú", "Luis Miguel", R.drawable.cover3, R.raw.song3, R.drawable.fondo2)
        )

        val adapter = SongAdapter(songs) { index ->
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("SONG_INDEX", index)
            startActivity(intent)
        }

        recycler.adapter = adapter
    }
}
