package com.example.biblioteca.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.biblioteca.data.models.Genero
import com.example.biblioteca.data.repositories.GeneroRepository
import com.example.biblioteca.data.states.GeneroState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GeneroViewModel : ViewModel() {
    private val repo = GeneroRepository()
    private val _state = MutableStateFlow(GeneroState())
    val state: StateFlow<GeneroState> = _state

    fun load() = viewModelScope.launch {
        _state.update { it.copy(loading = true, error = "") }
        try {
            val data = repo.getGeneros()
            _state.update { it.copy(list = data, loading = false, successMessage = "Lista de géneros actualizada") }
        } catch (e: Exception) {
            _state.update { it.copy(error = e.message ?: "Error al cargar géneros", loading = false) }
        }
    }

    fun create(nombre: String) = viewModelScope.launch {
        if (nombre.isBlank()) {
            _state.update { it.copy(error = "El nombre del género es obligatorio") }
            return@launch
        }
        _state.update { it.copy(saving = true, error = "", successMessage = "") }
        try {
            repo.createGenero(Genero(nombre = nombre.trim()))
            _state.update { it.copy(saving = false, successMessage = "Género creado correctamente") }
            load()
        } catch (e: Exception) {
            _state.update { it.copy(saving = false, error = e.message ?: "No se pudo crear el género") }
        }
    }

    fun delete(id: Int) = viewModelScope.launch {
        _state.update { it.copy(error = "", successMessage = "") }
        try {
            repo.deleteGenero(id)
            _state.update { it.copy(successMessage = "Género eliminado correctamente") }
            load()
        } catch (e: Exception) {
            _state.update { it.copy(error = e.message ?: "No se pudo eliminar el género") }
        }
    }
}