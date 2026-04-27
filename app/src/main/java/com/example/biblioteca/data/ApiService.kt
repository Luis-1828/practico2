package com.example.biblioteca.data

import com.example.biblioteca.data.models.*
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*

interface ApiService {
    @GET("libros") suspend fun getLibros(): List<Libro>
    @GET("libros/{id}") suspend fun getLibroById(@Path("id") id: Int): Libro
    @POST("libros") suspend fun createLibro(@Body l: LibroRequest): Libro
    @PUT("libros/{id}") suspend fun updateLibro(@Path("id") id: Int, @Body l: LibroRequest): Libro
    @DELETE("libros/{id}") suspend fun deleteLibro(@Path("id") id: Int)

    @GET("generos") suspend fun getGeneros(): List<Genero>
    @POST("generos") suspend fun createGenero(@Body g: Genero): Genero
    @DELETE("generos/{id}") suspend fun deleteGenero(@Path("id") id: Int)
}