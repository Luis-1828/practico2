package com.example.biblioteca.data.states

import com.example.biblioteca.data.models.Genero

data class LibroFormState(
    val loading: Boolean = false,
    val saving: Boolean = false,
    val generos: List<Genero> = emptyList(),
    val success: Boolean = false,
    val error: String = ""
)