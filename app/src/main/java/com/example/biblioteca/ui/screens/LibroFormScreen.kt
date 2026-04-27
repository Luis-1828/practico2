package com.example.biblioteca.ui.screens

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.biblioteca.data.models.LibroRequest
import com.example.biblioteca.data.models.extractGeneroIds
import com.example.biblioteca.ui.NavScreens
import com.example.biblioteca.ui.viewmodels.*

@Composable
fun LibroFormScreen(nav: NavController, libroId: Int? = null, vm: LibroFormViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    var nombre by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }
    var editorial by remember { mutableStateOf("") }
    var imagen by remember { mutableStateOf("") }
    var sinopsis by remember { mutableStateOf("") }
    var isbn by remember { mutableStateOf("") }
    var calificacion by remember { mutableStateOf("") }
    var selectedGeneros by remember { mutableStateOf(setOf<Int>()) }
    var localError by remember { mutableStateOf("") }
    var loadedInitialData by remember(libroId) { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        vm.loadGeneros()
    }
    LaunchedEffect(libroId) {
        if (libroId != null && !loadedInitialData) {
            vm.getLibroById(libroId) { libro ->
                nombre = libro.nombre
                autor = libro.autor
                editorial = libro.editorial
                imagen = libro.imagen
                sinopsis = libro.sinopsis
                isbn = libro.isbn
                calificacion = libro.calificacion.toString()
                selectedGeneros = libro.extractGeneroIds()
                loadedInitialData = true
            }
        }
    }

    LaunchedEffect(state.success) {
        if (state.success) nav.popBackStack()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(if (libroId == null) "Crear libro" else "Editar libro", style = MaterialTheme.typography.titleLarge)
        Text("Estado: Success - Formulario listo")
        OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre *") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = autor, onValueChange = { autor = it }, label = { Text("Autor *") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = editorial, onValueChange = { editorial = it }, label = { Text("Editorial *") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = imagen, onValueChange = { imagen = it }, label = { Text("Imagen URL *") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = sinopsis, onValueChange = { sinopsis = it }, label = { Text("Sinopsis *") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = isbn, onValueChange = { isbn = it }, label = { Text("ISBN *") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = calificacion, onValueChange = { calificacion = it }, label = { Text("Calificación") }, modifier = Modifier.fillMaxWidth())
        if (imagen.isNotBlank()) {
            AsyncImage(
                model = imagen,
                contentDescription = "Vista previa imagen",
                modifier = Modifier.fillMaxWidth().height(180.dp)
            )
        }

        Text("Géneros")
        if (state.loading) {
            Text("Estado: Loading - Cargando géneros...")
            CircularProgressIndicator()
        } else {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                state.generos.forEach { genero ->
                    val id = genero.id ?: return@forEach
                    FilterChip(
                        selected = selectedGeneros.contains(id),
                        onClick = {
                            selectedGeneros = if (selectedGeneros.contains(id)) {
                                selectedGeneros - id
                            } else {
                                selectedGeneros + id
                            }
                        },
                        label = { Text(genero.nombre) }
                    )
                }
            }
        }

        if (localError.isNotBlank()) {
            Text("Estado: Error - $localError", color = MaterialTheme.colorScheme.error)
        } else if (state.error.isNotBlank()) {
            Text("Estado: Error - ${state.error}", color = MaterialTheme.colorScheme.error)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                enabled = !state.saving,
                onClick = {
                    val validation = validateForm(nombre, autor, editorial, imagen, sinopsis, isbn)
                    if (validation != null) {
                        localError = validation
                        return@Button
                    }
                    localError = ""
                    vm.save(
                        libroId = libroId,
                        request = LibroRequest(
                            nombre = nombre.trim(),
                            autor = autor.trim(),
                            editorial = editorial.trim(),
                            imagen = imagen.trim(),
                            sinopsis = sinopsis.trim(),
                            isbn = isbn.trim().replace("-", ""),
                            calificacion = calificacion.toFloatOrNull() ?: 0f,
                            generos = selectedGeneros.toList()
                        )
                    )
                }
            ) {
                if (state.saving) {
                    Text("Guardando... ")
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                } else {
                    Text("Guardar")
                }
            }
            TextButton(
                onClick = {
                    nav.navigate(NavScreens.HOME.name) {
                        popUpTo(NavScreens.HOME.name) { inclusive = false }
                        launchSingleTop = true
                    }
                }
            ) { Text("Cancelar") }
        }
    }
}

private fun validateForm(
    nombre: String,
    autor: String,
    editorial: String,
    imagen: String,
    sinopsis: String,
    isbn: String
): String? {
    if (nombre.isBlank() || autor.isBlank() || editorial.isBlank() || imagen.isBlank() || sinopsis.isBlank() || isbn.isBlank()) {
        return "Completa todos los campos obligatorios"
    }
    val cleanIsbn = isbn.replace("-", "").trim()
    if (!Regex("^(97(8|9))?\\d{9}(\\d|X)$").matches(cleanIsbn)) return "ISBN inválido"
    if (!Regex("^https?://.+").matches(imagen.trim())) return "URL de imagen inválida"
    return null
}