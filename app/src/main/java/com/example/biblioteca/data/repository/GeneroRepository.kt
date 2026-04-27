package com.example.biblioteca.data.repositories

import com.example.biblioteca.data.RetrofitInstance
import com.example.biblioteca.data.models.*

class GeneroRepository {
    suspend fun getGeneros() = RetrofitInstance.api.getGeneros()
    suspend fun createGenero(g: Genero) = RetrofitInstance.api.createGenero(g)
    suspend fun deleteGenero(id: Int) = RetrofitInstance.api.deleteGenero(id)
}