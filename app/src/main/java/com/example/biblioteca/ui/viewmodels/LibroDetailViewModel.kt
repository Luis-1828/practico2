package com.example.biblioteca.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.biblioteca.data.models.Libro
import com.example.biblioteca.data.repositories.LibroRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LibroDetailState(
    val loading: Boolean = false,
    val libro: Libro? = null,
    val error: String = ""
)

class LibroDetailViewModel : ViewModel() {
    private val repo = LibroRepository()
    private val _state = MutableStateFlow(LibroDetailState())
    val state: StateFlow<LibroDetailState> = _state

    fun loadById(id: Int) = viewModelScope.launch {
        _state.update { it.copy(loading = true, error = "") }
        try {
            val libro = repo.getLibroById(id)
            _state.update { it.copy(loading = false, libro = libro) }
        } catch (e: Exception) {
            _state.update { it.copy(loading = false, error = e.message ?: "No se pudo cargar el libro") }
        }
    }
}
