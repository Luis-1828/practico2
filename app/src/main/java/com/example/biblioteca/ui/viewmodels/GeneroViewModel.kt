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
        _state.update { it.copy(loading = true) }
        try {
            val data = repo.getGeneros()
            _state.update { it.copy(list = data, loading = false) }
        } catch (e: Exception) {
            _state.update { it.copy(error = e.message ?: "error", loading = false) }
        }
    }

    fun create(nombre: String) = viewModelScope.launch {
        repo.createGenero(Genero(nombre = nombre))
        load()
    }

    fun delete(id: Int) = viewModelScope.launch {
        repo.deleteGenero(id)
        load()
    }
}