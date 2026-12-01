package com.example.uteqnoticias

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Noticia(
    val categoria: String = "",
    val titular: String = "",
    val imagen: String = "",
    @SerialName("fecha_publicacion") val fecha: String = "",
    val enlace: String = ""
)

@Serializable
data class VideoYoutube(
    val titulo: String = "",
    val imagen: String = "",
    @SerialName("fecha_publicacion") val fecha: String = "",
    val enlace: String = ""
)

@Serializable
data class Revista(
    val titulo: String = "Revista Mensual UTEQ",
    val imagen: String = "",
    val anio: Int = 0,
    val mes: Int = 0,
    val enlace: String = ""
)