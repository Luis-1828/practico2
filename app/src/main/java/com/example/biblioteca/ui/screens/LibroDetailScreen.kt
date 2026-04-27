package com.example.biblioteca.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.navigation.NavController
import com.example.biblioteca.ui.NavRoutes
import com.example.biblioteca.ui.NavScreens
import com.example.biblioteca.data.models.extractGeneroNames
import coil.compose.AsyncImage
import com.example.biblioteca.ui.viewmodels.LibroDetailViewModel
import com.example.biblioteca.ui.viewmodels.LibroListViewModel

@Composable
fun LibroDetailScreen(
    nav: NavController,
    libroId: Int,
    vm: LibroDetailViewModel = viewModel(),
    listVm: LibroListViewModel = viewModel()
) {
    val state by vm.state.collectAsState()
    var askDelete by remember { mutableStateOf(false) }
    LaunchedEffect(libroId) { vm.loadById(libroId) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        when {
            state.loading -> {
                Text("Estado: Loading - Cargando detalle...")
                CircularProgressIndicator()
            }
            state.error.isNotBlank() -> Text("Estado: Error - ${state.error}", color = MaterialTheme.colorScheme.error)
            state.libro != null -> {
                val libro = state.libro!!
                Text("Estado: Success - Detalle cargado")
                Text(libro.nombre, style = MaterialTheme.typography.titleLarge)
                AsyncImage(
                    model = libro.imagen,
                    contentDescription = libro.nombre,
                    modifier = Modifier.fillMaxWidth().height(220.dp)
                )
                Text("Autor: ${libro.autor}")
                Text("Editorial: ${libro.editorial}")
                Text("Sinopsis: ${libro.sinopsis}")
                Text("ISBN: ${libro.isbn}")
                Text("Calificación: ${libro.calificacion}")
                val genreText = libro.extractGeneroNames().joinToString()
                Text("Géneros: ${genreText.ifBlank { "Sin géneros asignados" }}")

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { nav.navigate(NavRoutes.libroForm(libro.id ?: 0)) }) { Text("Editar") }
                    Button(onClick = { askDelete = true }) { Text("Eliminar") }
                    Button(onClick = { nav.popBackStack() }) { Text("Volver") }
                }
            }
        }
    }

    if (askDelete) {
        AlertDialog(
            onDismissRequest = { askDelete = false },
            title = { Text("Confirmar eliminación") },
            text = { Text("¿Deseas eliminar este libro?") },
            confirmButton = {
                TextButton(onClick = {
                    state.libro?.id?.let { listVm.delete(it) }
                    askDelete = false
                    nav.navigate(NavScreens.HOME.name) {
                        popUpTo(NavScreens.HOME.name) { inclusive = false }
                        launchSingleTop = true
                    }
                }) { Text("Eliminar") }
            },
            dismissButton = { TextButton(onClick = { askDelete = false }) { Text("Cancelar") } }
        )
    }
}
