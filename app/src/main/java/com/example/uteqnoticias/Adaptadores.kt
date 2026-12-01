package com.example.uteqnoticias

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide

class NoticiaAdapter(ctx: Context, datos: List<Noticia>) :
    ArrayAdapter<Noticia>(ctx, 0, datos) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val v = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_noticia, parent, false)
        val n = getItem(position)!!

        val tvCategoria = v.findViewById<TextView>(R.id.tvCategoria)
        tvCategoria.text = n.categoria
        val color = if (n.categoria.equals("Académica", true))
            R.color.uteq_amarillo else R.color.uteq_verde
        tvCategoria.setTextColor(ContextCompat.getColor(context, color))

        v.findViewById<TextView>(R.id.tvTitular).text = n.titular
        v.findViewById<TextView>(R.id.tvFecha).text = "Publicada el: ${n.fecha.take(10)}"
        v.findViewById<TextView>(R.id.tvEnlace).comoEnlace(n.enlace)
        Glide.with(context)
            .load(n.imagenResuelta())
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .centerCrop()
            .into(v.findViewById<ImageView>(R.id.ivPortada))
        return v
    }
}

class VideoAdapter(ctx: Context, datos: List<VideoYoutube>) :
    ArrayAdapter<VideoYoutube>(ctx, 0, datos) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val v = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_video, parent, false)
        val item = getItem(position)!!

        v.findViewById<TextView>(R.id.tvTitulo).text = item.titulo
        v.findViewById<TextView>(R.id.tvFecha).text = "Publicado el: ${item.fecha.take(10)}"
        v.findViewById<TextView>(R.id.tvEnlace).comoEnlace(item.enlace)
        val portada = v.findViewById<ImageView>(R.id.ivPortada)
        Glide.with(context)
            .load(item.imagen)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .centerCrop()
            .into(portada)
        portada.setOnClickListener { context.abrirEnlace(item.enlace) }
        return v
    }
}

class RevistaAdapter(ctx: Context, datos: List<Revista>) :
    ArrayAdapter<Revista>(ctx, 0, datos) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val v = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_revista, parent, false)
        val r = getItem(position)!!

        v.findViewById<TextView>(R.id.tvTitulo).text = r.titulo
        v.findViewById<TextView>(R.id.tvPeriodo).text = "Año: ${r.anio} Mes ${r.mes}"
        v.findViewById<TextView>(R.id.tvEnlace).comoEnlace(r.enlace)
        Glide.with(context)
            .load(r.imagenResuelta())
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .centerCrop()
            .into(v.findViewById<ImageView>(R.id.ivPortada))
        return v
    }
}