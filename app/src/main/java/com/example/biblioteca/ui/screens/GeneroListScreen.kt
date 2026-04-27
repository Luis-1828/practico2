package com.example.biblioteca.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.biblioteca.ui.viewmodels.GeneroViewModel

@Composable
fun GeneroListScreen(vm: GeneroViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    var nombre by remember { mutableStateOf("") }
    var generoToDelete by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(Unit) { vm.load() }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(16.dp)) {
        Text("Gestión de géneros", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre del género") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                vm.create(nombre)
                if (nombre.isNotBlank()) nombre = ""
            },
            enabled = !state.saving
        ) {
            Text(if (state.saving) "Guardando..." else "Crear género")
        }

        when {
            state.loading -> {
                Text("Estado: Loading - Cargando géneros...")
                CircularProgressIndicator()
            }
            state.error.isNotBlank() -> Text("Estado: Error - ${state.error}", color = MaterialTheme.colorScheme.error)
            else -> {
                Text("Estado: Success - ${state.successMessage.ifBlank { "Géneros cargados" }}")
                LazyColumn {
                    items(state.list) { genero ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(genero.nombre)
                            Button(onClick = { genero.id?.let { generoToDelete = it } }) {
                                Text("Eliminar")
                            }
                        }
                    }
                }
            }
        }
    }

    if (generoToDelete != null) {
        AlertDialog(
            onDismissRequest = { generoToDelete = null },
            title = { Text("Confirmar eliminación") },
            text = { Text("¿Deseas eliminar este género?") },
            confirmButton = {
                TextButton(onClick = {
                    vm.delete(generoToDelete!!)
                    generoToDelete = null
                }) { Text("Eliminar") }
            },
            dismissButton = { TextButton(onClick = { generoToDelete = null }) { Text("Cancelar") } }
        )
    }
}