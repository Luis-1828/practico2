package com.example.biblioteca.data.states

import com.example.biblioteca.data.models.Genero

data class GeneroState(
    val list: List<Genero> = emptyList(),
    val loading: Boolean = false,
    val saving: Boolean = false,
    val error: String = "",
    val successMessage: String = ""
)