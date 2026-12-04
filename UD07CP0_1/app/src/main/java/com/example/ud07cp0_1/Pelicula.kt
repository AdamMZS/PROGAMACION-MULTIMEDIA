package com.example.ud07cp0_1

import java.io.Serializable

data class Pelicula(
    var id: Int,
    var titulo: String,
    var descripcion: String,
    val provider: Int,
    var duracion: Int,
    var anyo: Int,
    var pais: String,
) : Serializable
