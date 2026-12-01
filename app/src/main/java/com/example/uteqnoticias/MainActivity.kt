package com.example.uteqnoticias

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Glide.with(this)
            .load(URL_LOGO_UTEQ)
            .fitCenter()
            .into(findViewById<ImageView>(R.id.ivLogo))

        findViewById<Button>(R.id.btnNoticias).setOnClickListener {
            startActivity(Intent(this, NoticiasActivity::class.java))
        }
        findViewById<Button>(R.id.btnVideos).setOnClickListener {
            startActivity(Intent(this, VideosActivity::class.java))
        }
        findViewById<Button>(R.id.btnRevistas).setOnClickListener {
            startActivity(Intent(this, RevistasActivity::class.java))
        }
    }
}