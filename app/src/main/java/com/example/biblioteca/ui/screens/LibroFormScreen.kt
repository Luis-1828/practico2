package com.example.biblioteca.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.biblioteca.data.models.Libro
import com.example.biblioteca.ui.viewmodels.*

@Composable
fun LibroFormScreen(nav: NavController, vm: LibroFormViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    var nombre by remember { mutableStateOf("") }

    if (state.success) nav.popBackStack()

    Column {
        OutlinedTextField(value = nombre, onValueChange = { nombre = it })
        Button(onClick = {
            vm.save(
                Libro(
                    nombre = nombre,
                    autor = "",
                    editorial = "",
                    imagen = "",
                    sinopsis = "",
                    isbn = "1234567890123",
                    calificacion = 0f
                )
            )
        }) { Text("Guardar") }
    }
}