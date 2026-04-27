package com.example.biblioteca.data.repositories

import com.example.biblioteca.data.RetrofitInstance
import com.example.biblioteca.data.models.*

class LibroRepository {
    suspend fun getLibros() = RetrofitInstance.api.getLibros()
    suspend fun createLibro(l: Libro) = RetrofitInstance.api.createLibro(l)
    suspend fun updateLibro(id: Int, l: Libro) = RetrofitInstance.api.updateLibro(id, l)
    suspend fun deleteLibro(id: Int) = RetrofitInstance.api.deleteLibro(id)
}