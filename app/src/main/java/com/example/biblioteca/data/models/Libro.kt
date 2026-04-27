package com.example.biblioteca.data.models

data class Libro(
    val id: Int? = null,
    val nombre: String,
    val autor: String,
    val editorial: String,
    val imagen: String,
    val sinopsis: String,
    val isbn: String,
    val calificacion: Float,
    val generos: List<Int> = emptyList()
)