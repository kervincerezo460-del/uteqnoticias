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

class NoticiasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_noticias)

        Glide.with(this)
            .load(URL_LOGO_UTEQ)
            .fitCenter()
            .into(findViewById<ImageView>(R.id.ivLogo))

        val lista = findViewById<ListView>(R.id.listView)

        lifecycleScope.launch {
            try {
                val datos = SupabaseProvider.client.from("noticias").select {
                    order("fecha_publicacion", Order.DESCENDING)
                    limit(10)
                }.decodeList<Noticia>()
                lista.adapter = NoticiaAdapter(this@NoticiasActivity, datos)
            } catch (e: Exception) {
                Log.e("UTEQ", "Error noticias", e)
                Toast.makeText(this@NoticiasActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}