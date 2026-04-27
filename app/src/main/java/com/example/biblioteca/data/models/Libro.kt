package com.example.biblioteca.data.models

import com.google.gson.annotations.SerializedName

data class Libro(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("autor") val autor: String,
    @SerializedName("editorial") val editorial: String,
    @SerializedName("imagen") val imagen: String,
    @SerializedName("sinopsis") val sinopsis: String,
    @SerializedName("isbn") val isbn: String,
    @SerializedName("calificacion") val calificacion: Float,
    @SerializedName("generos") val generos: List<Any> = emptyList()
)

data class LibroRequest(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("autor") val autor: String,
    @SerializedName("editorial") val editorial: String,
    @SerializedName("imagen") val imagen: String,
    @SerializedName("sinopsis") val sinopsis: String,
    @SerializedName("isbn") val isbn: String,
    @SerializedName("calificacion") val calificacion: Float,
    @SerializedName("generos") val generos: List<Int>,
    @SerializedName("genero_ids") val generoIds: List<Int> = generos,
    @SerializedName("generos_ids") val generosIds: List<Int> = generos
)

fun Libro.extractGeneroIds(): Set<Int> {
    return generos.mapNotNull { raw ->
        when (raw) {
            is Number -> raw.toInt()
            is Genero -> raw.id
            is Map<*, *> -> (raw["id"] as? Number)?.toInt()
            else -> null
        }
    }.toSet()
}

fun Libro.extractGeneroNames(): List<String> {
    return generos.mapNotNull { raw ->
        when (raw) {
            is Genero -> raw.nombre
            is Map<*, *> -> raw["nombre"]?.toString()
            is String -> raw
            else -> null
        }
    }.filter { it.isNotBlank() }
}