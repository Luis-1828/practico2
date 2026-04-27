package com.example.biblioteca.ui.screens

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.biblioteca.ui.viewmodels.LibroListViewModel


@Composable
fun LibroListScreen(nav: NavController, vm: LibroListViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    LaunchedEffect(Unit) { vm.load() }
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { nav.navigate("form") }) {
                Text("+")
            }
        }
    ) { innerPadding ->
        when {
            state.loading -> CircularProgressIndicator(
                modifier = Modifier.padding(innerPadding)
            )
            state.list.isEmpty() -> Text(
                "Sin datos",
                modifier = Modifier.padding(innerPadding)
            )
            else -> LazyColumn(
                modifier = Modifier.padding(innerPadding)
            ) {
                items(state.list) { libro ->
                    Row {
                        Text(
                            libro.nombre,
                            modifier = Modifier
                                .weight(1f)
                                .padding(8.dp)
                        )

                        Button(onClick = {
                            libro.id?.let { vm.delete(it) }
                        }) {
                            Text("Eliminar")
                        }
                    }
                }
            }
        }
    }
}