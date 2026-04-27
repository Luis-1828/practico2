package com.example.biblioteca.data.models

import com.google.gson.annotations.SerializedName

data class Genero(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("nombre") val nombre: String
)