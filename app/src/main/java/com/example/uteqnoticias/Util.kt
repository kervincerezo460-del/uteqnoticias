package com.example.uteqnoticias

import android.content.Context
import android.content.Intent
import android.graphics.Paint
import android.net.Uri
import android.widget.TextView
import android.widget.Toast

const val URL_LOGO_UTEQ = "https://www.uteq.edu.ec/assets/img/logo-grd_.webp"
const val URL_YOUTUBE_UTEQ = "https://www.uteq.edu.ec/assets/images/news/others/youtube.png"
const val URL_REVISTA_BANNER_UTEQ = "https://www.uteq.edu.ec/assets/images/news/others/issuu.png"

private val MESES_REVISTA = mapOf(
    1 to "enero",
    2 to "febrero",
    3 to "marzo",
    4 to "abril",
    5 to "mayo",
    6 to "junio",
    7 to "julio",
    8 to "agosto",
    9 to "septiembre",
    10 to "octubre",
    11 to "noviembre",
    12 to "diciembre"
)

fun Noticia.imagenResuelta(): String {
    if (imagen.isNotBlank() && !imagen.contains("TU_IMAGEN", ignoreCase = true)) {
        return imagen
    }
    return when {
        enlace.contains("potencia-futuro-profesional", ignoreCase = true) ||
            titular.contains("ventajas de cursar una maestr", ignoreCase = true) ->
            "https://www.uteq.edu.ec/assets/images/news/pagina/potencia-futuro-profesional-ventajas-cursar-maestria-portada-uteq.jpg"
        enlace.contains("iv-cohorte-maestria-agronomia", ignoreCase = true) ||
            titular.contains("IV Cohorte de Maestr", ignoreCase = true) ->
            "https://www.uteq.edu.ec/assets/images/news/pagina/portada-iv-cohorte-maestria-agronomia-uteq.jpg"
        else ->
            "https://www.uteq.edu.ec/assets/images/front-pages/imagen_noticias_uteq_es.jpg"
    }
}

fun Revista.imagenResuelta(): String {
    if (imagen.isNotBlank() && !imagen.contains("TU_PORTADA", ignoreCase = true)) {
        return imagen
    }
    val mesNombre = MESES_REVISTA[mes]
    return if (anio > 0 && mesNombre != null) {
        "https://www.uteq.edu.ec/assets/images/newspapers/portada-revista-universitaria-$mesNombre-$anio-uteq.webp"
    } else {
        "https://www.uteq.edu.ec/assets/images/newspapers/portada-revista-universitaria-junio-2025-uteq.webp"
    }
}

fun Context.abrirEnlace(url: String) {
    try {
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    } catch (e: Exception) {
        Toast.makeText(this, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show()
    }
}

fun TextView.comoEnlace(url: String) {
    text = url
    paintFlags = paintFlags or Paint.UNDERLINE_TEXT_FLAG
    setOnClickListener { context.abrirEnlace(url) }
}

