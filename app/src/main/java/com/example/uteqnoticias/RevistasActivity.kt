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

class RevistasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_revistas)

        Glide.with(this)
            .load(URL_LOGO_UTEQ)
            .fitCenter()
            .into(findViewById<ImageView>(R.id.ivEscudo))
        Glide.with(this)
            .load(URL_REVISTA_BANNER_UTEQ)
            .fitCenter()
            .into(findViewById<ImageView>(R.id.ivYoutube))

        val lista = findViewById<ListView>(R.id.listView)

        lifecycleScope.launch {
            try {
                val datos = SupabaseProvider.client.from("revistas").select {
                    order("anio", Order.DESCENDING)
                    order("mes", Order.DESCENDING)
                    limit(10)
                }.decodeList<Revista>()
                lista.adapter = RevistaAdapter(this@RevistasActivity, datos)
            } catch (e: Exception) {
                Log.e("UTEQ", "Error revistas", e)
                Toast.makeText(this@RevistasActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}