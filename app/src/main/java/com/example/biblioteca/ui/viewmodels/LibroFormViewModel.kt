package com.example.biblioteca.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.biblioteca.data.models.*
import com.example.biblioteca.data.repositories.*
import com.example.biblioteca.data.states.LibroFormState
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class LibroFormViewModel : ViewModel() {
    private val libroRepo = LibroRepository()
    private val generoRepo = GeneroRepository()
    private val _state = MutableStateFlow(LibroFormState())
    val state: StateFlow<LibroFormState> = _state

    fun loadGeneros() = viewModelScope.launch {
        _state.update { it.copy(loading = true, error = "") }
        try {
            val list = generoRepo.getGeneros()
            _state.update { it.copy(loading = false, generos = list) }
        } catch (e: Exception) {
            _state.update { it.copy(loading = false, error = e.message ?: "No se pudieron cargar los géneros") }
        }
    }

    fun getLibroById(id: Int, onLoaded: (Libro) -> Unit) = viewModelScope.launch {
        try {
            val libro = libroRepo.getLibroById(id)
            onLoaded(libro)
        } catch (e: Exception) {
            _state.update { it.copy(error = e.message ?: "No se pudo cargar el libro") }
        }
    }

    fun save(libroId: Int?, request: LibroRequest) = viewModelScope.launch {
        _state.update { it.copy(saving = true, error = "", success = false) }
        try {
            if (libroId == null) libroRepo.createLibro(request)
            else libroRepo.updateLibro(libroId, request)
            _state.update { it.copy(saving = false, success = true) }
        } catch (e: Exception) {
            _state.update { it.copy(saving = false, error = e.message ?: "No se pudo guardar el libro") }
        }
    }
}