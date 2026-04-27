package com.example.biblioteca.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Category
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.biblioteca.ui.screens.GeneroListScreen
import com.example.biblioteca.ui.screens.LibroDetailScreen
import com.example.biblioteca.ui.screens.LibroFormScreen
import com.example.biblioteca.ui.screens.LibroListScreen

@Composable
fun NavigationApp(navController: NavHostController = rememberNavController()) {
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    data class BottomTab(val route: String, val label: String)
    val bottomTabs = listOf(
        BottomTab(NavScreens.HOME.name, "Libros"),
        BottomTab(NavScreens.GENEROS.name, "Géneros"),
        BottomTab(NavRoutes.libroForm(), "Agregar")
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                bottomTabs.forEach { tab ->
                    val selected = when {
                        tab.route == NavRoutes.libroForm() -> currentRoute?.startsWith(NavScreens.LIBRO_FORM.name) == true
                        else -> currentRoute == tab.route
                    }
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(tab.route) {
                                launchSingleTop = true
                                if (tab.route == NavScreens.HOME.name || tab.route == NavScreens.GENEROS.name) {
                                    popUpTo(NavScreens.HOME.name)
                                }
                            }
                        },
                        icon = {
                            when (tab.route) {
                                NavScreens.HOME.name -> Icon(Icons.Default.Book, contentDescription = tab.label)
                                NavScreens.GENEROS.name -> Icon(Icons.Default.Category, contentDescription = tab.label)
                                else -> Icon(Icons.Default.AddCircle, contentDescription = tab.label)
                            }
                        },
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavScreens.HOME.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(NavScreens.HOME.name) {
                LibroListScreen(nav = navController)
            }
            composable(NavScreens.GENEROS.name) {
                GeneroListScreen()
            }
            composable(
                route = NavRoutes.LIBRO_FORM_ROUTE,
                arguments = listOf(navArgument("id") { type = NavType.IntType; defaultValue = 0 })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("id") ?: 0
                LibroFormScreen(nav = navController, libroId = id.takeIf { it > 0 })
            }
            composable(
                route = NavRoutes.LIBRO_DETAIL_ROUTE,
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("id") ?: return@composable
                LibroDetailScreen(nav = navController, libroId = id)
            }
        }
    }
}
