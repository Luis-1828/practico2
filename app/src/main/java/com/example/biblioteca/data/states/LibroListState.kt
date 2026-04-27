package com.example.biblioteca.data.states

import com.example.biblioteca.data.models.Libro

data class LibroListState(
    val list: List<Libro> = emptyList(),
    val loading: Boolean = false,
    val error: String = ""
)