package com.example.uteqnoticias

import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.launch

class VideosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_videos)

        Glide.with(this)
            .load(URL_LOGO_UTEQ)
            .fitCenter()
            .into(findViewById<ImageView>(R.id.ivEscudo))
        Glide.with(this)
            .load(URL_YOUTUBE_UTEQ)
            .fitCenter()
            .into(findViewById<ImageView>(R.id.ivYoutube))

        val lista = findViewById<ListView>(R.id.listView)

        lifecycleScope.launch {
            try {
                val datos = SupabaseProvider.client.from("videos_youtube").select {
                    order("fecha_publicacion", Order.DESCENDING)
                    limit(10)
                }.decodeList<VideoYoutube>()
                lista.adapter = VideoAdapter(this@VideosActivity, datos)
            } catch (e: Exception) {
                Log.e("UTEQ", "Error videos", e)
                Toast.makeText(this@VideosActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}