package com.example.biblioteca.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.biblioteca.data.repositories.*
import com.example.biblioteca.data.states.LibroListState
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class LibroListViewModel : ViewModel() {
    private val repo = LibroRepository()
    private val _state = MutableStateFlow(LibroListState())
    val state: StateFlow<LibroListState> = _state

    fun load() = viewModelScope.launch {
        _state.update { it.copy(loading = true) }
        try {
            val data = repo.getLibros()
            println("LIBROS: $data")
            _state.update { it.copy(list = data, loading = false) }
        } catch (e: Exception) {
            _state.update { it.copy(error = e.message ?: "error", loading = false) }
        }
    }
    fun delete(id: Int) = viewModelScope.launch {
        try {
            repo.deleteLibro(id)
            load()
        } catch (e: Exception) {
            _state.update { it.copy(error = e.message ?: "error") }
        }
    }
}