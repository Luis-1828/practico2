package com.example.biblioteca.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.biblioteca.ui.NavRoutes
import coil.compose.AsyncImage
import com.example.biblioteca.ui.viewmodels.LibroListViewModel


@Composable
fun LibroListScreen(nav: NavController, vm: LibroListViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    LaunchedEffect(Unit) { vm.load() }
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { vm.load() }
    Scaffold { innerPadding ->
        when {
            state.loading -> Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
                Text("Estado: Loading - Cargando libros...")
                CircularProgressIndicator(modifier = Modifier.padding(top = 8.dp))
            }
            state.error.isNotBlank() -> Text("Estado: Error - ${state.error}", modifier = Modifier.padding(innerPadding).padding(16.dp))
            state.list.isEmpty() -> Text("Estado: Success - Sin Datos", modifier = Modifier.padding(innerPadding).padding(16.dp))
            else -> LazyColumn(
                modifier = Modifier.padding(innerPadding)
            ) {
                item {
                    Text("Estado: Success", modifier = Modifier.padding(8.dp))
                }
                items(state.list) { libro ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AsyncImage(
                            model = libro.imagen,
                            contentDescription = libro.nombre,
                            modifier = Modifier.size(56.dp)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(libro.nombre)
                            Text("Autor: ${libro.autor}")
                        }
                        androidx.compose.material3.Button(onClick = { libro.id?.let { nav.navigate(NavRoutes.libroDetail(it)) } }) { Text("Ver") }
                    }
                }
            }
        }
    }
}