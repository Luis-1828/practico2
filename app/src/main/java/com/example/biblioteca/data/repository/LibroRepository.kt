package com.example.biblioteca.data.repositories

import com.example.biblioteca.data.RetrofitInstance
import com.example.biblioteca.data.models.*

class LibroRepository {
    private val api = RetrofitInstance.api

    suspend fun getLibros(): List<Libro> = api.getLibros()
    suspend fun getLibroById(id: Int): Libro = api.getLibroById(id)

    suspend fun createLibro(l: LibroRequest): Libro = api.createLibro(l)

    suspend fun updateLibro(id: Int, l: LibroRequest): Libro = api.updateLibro(id, l)

    suspend fun deleteLibro(id: Int): Boolean {
        return try {
            api.deleteLibro(id)
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}