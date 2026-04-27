package com.example.biblioteca.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.biblioteca.data.models.*
import com.example.biblioteca.data.repositories.*
import com.example.biblioteca.data.states.LibroFormState
import com.example.biblioteca.data.states.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class LibroFormViewModel : ViewModel() {
    private val repo = LibroRepository()
    private val _state = MutableStateFlow(LibroFormState())
    val state: StateFlow<LibroFormState> = _state

    fun save(libro: Libro) = viewModelScope.launch {
        try {
            if (libro.id == null) repo.createLibro(libro)
            else repo.updateLibro(libro.id, libro)
            _state.update { it.copy(success = true) }
        } catch (e: Exception) {
            _state.update { it.copy(error = e.message ?: "error") }
        }
    }
}