package com.example.biblioteca.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.biblioteca.ui.viewmodels.GeneroViewModel

@Composable
fun GeneroListScreen(vm: GeneroViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    var nombre by remember { mutableStateOf("") }

    LaunchedEffect(Unit) { vm.load() }

    Column {
        OutlinedTextField(value = nombre, onValueChange = { nombre = it })
        Button(onClick = { vm.create(nombre) }) { Text("Agregar") }

        LazyColumn {
            items(state.list) {
                Row {
                    Text(it.nombre)
                    Button(onClick = { it.id?.let { id -> vm.delete(id) } }) {
                        Text("X")
                    }
                }
            }
        }
    }
}