package com.example.music

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var mediaPlayer: MediaPlayer
    private var currentSongIndex = 0
    private var isPlaying = false

    private lateinit var seekBar: SeekBar
    private val handler = Handler(Looper.getMainLooper())

    private val songs = listOf(
        R.raw.song1,
        R.raw.song2,
        R.raw.song3
    )

    private val covers = listOf(
        R.drawable.cover1,
        R.drawable.cover2,
        R.drawable.cover3
    )

    private val titles = listOf(
        "Perfect",
        "Soñé",
        "La Gloria Eres Tú"
    )

    private val artists = listOf(
        "Ed Sheeran",
        "Zoé",
        "Luis Miguel"
    )

    private val backgrounds = listOf(
        R.drawable.fondo,
        R.drawable.fondo1,
        R.drawable.fondo2
    )

    // 🎯 Nuevo: lista de likes para cada canción
    private val likes = MutableList(songs.size) { false }

    override fun onCreate(savedInstanceState: Bundle?) {
        currentSongIndex = intent.getIntExtra("songIndex", 0)

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val imgCover = findViewById<ImageView>(R.id.imgCover)
        val imgBackground = findViewById<ImageView>(R.id.imgBackground)
        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tvArtist = findViewById<TextView>(R.id.tvArtist)
        val btnPlayPause = findViewById<ImageButton>(R.id.btnPlayPause)
        val btnNext = findViewById<ImageButton>(R.id.btnNext)
        val btnPrev = findViewById<ImageButton>(R.id.btnPrev)
        val btnLike = findViewById<ImageButton>(R.id.btnLike)
        seekBar = findViewById(R.id.seekBar)

        mediaPlayer = MediaPlayer.create(this, songs[currentSongIndex])

        fun updateLikeButton() {
            val color = if (likes[currentSongIndex]) android.R.color.holo_red_light else android.R.color.white
            btnLike.setColorFilter(resources.getColor(color))
        }

        fun loadSong(index: Int) {
            mediaPlayer.reset()
            mediaPlayer = MediaPlayer.create(this, songs[index])
            imgCover.setImageResource(covers[index])
            tvTitle.text = titles[index]
            tvArtist.text = artists[index]
            imgBackground.setImageResource(backgrounds[index])
            seekBar.progress = 0
            seekBar.max = mediaPlayer.duration

            updateLikeButton() // 🔥 actualiza la estrella según la canción

            mediaPlayer.setOnCompletionListener {
                btnPlayPause.setImageResource(android.R.drawable.ic_media_play)
                isPlaying = false
            }
        }

        // Carga inicial
        loadSong(currentSongIndex)

        runOnUiThread(object : Runnable {
            override fun run() {
                if (this@MainActivity::mediaPlayer.isInitialized && mediaPlayer.isPlaying) {
                    seekBar.progress = mediaPlayer.currentPosition
                }
                handler.postDelayed(this, 500)
            }
        })

        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) {
                    mediaPlayer.seekTo(progress)
                }
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })

        btnPlayPause.setOnClickListener {
            if (isPlaying) {
                mediaPlayer.pause()
                btnPlayPause.setImageResource(android.R.drawable.ic_media_play)
            } else {
                mediaPlayer.start()
                seekBar.max = mediaPlayer.duration
                btnPlayPause.setImageResource(android.R.drawable.ic_media_pause)
            }
            isPlaying = !isPlaying
        }

        btnNext.setOnClickListener {
            currentSongIndex = (currentSongIndex + 1) % songs.size
            loadSong(currentSongIndex)
            mediaPlayer.start()
            btnPlayPause.setImageResource(android.R.drawable.ic_media_pause)
            isPlaying = true
        }

        btnPrev.setOnClickListener {
            currentSongIndex = if (currentSongIndex - 1 < 0) songs.size - 1 else currentSongIndex - 1
            loadSong(currentSongIndex)
            mediaPlayer.start()
            btnPlayPause.setImageResource(android.R.drawable.ic_media_pause)
            isPlaying = true
        }

        btnLike.setOnClickListener {
            likes[currentSongIndex] = !likes[currentSongIndex]
            updateLikeButton()
        }

        btnBack.setOnClickListener {
            val intent = Intent(this, PlaylistActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
        mediaPlayer.release()
    }
}
