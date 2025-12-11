package com.turingalan.pokemon.ui.navigation

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.turingalan.pokemon.ui.navigation.Route
import com.turingalan.pokemon.ui.common.AppTopBar
import com.turingalan.pokemon.ui.detail.PokemonDetailScreen
import com.turingalan.pokemon.ui.list.PokemonListScreen


/**
 * [NAVEGACIÓN PRINCIPAL - GRAFO DE NAVEGACIÓN]
 *
 * Este composable es el "director de tráfico" de la app.
 * Define todas las pantallas posibles y cómo navegar entre ellas.
 *
 * @OptIn(ExperimentalMaterial3Api::class): Necesario porque Scaffold es experimental
 * en algunas versiones de Material3
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph() {
    // rememberNavController(): Crea y recuerda el controlador de navegación
    // Es como el "GPS" que sabe en qué pantalla estás y cómo ir a otras
    val navController = rememberNavController()
    
    // startDestination: La primera pantalla que se muestra al abrir la app
    val startDestination = Route.List
    
    // backStackEntry: Información sobre la pantalla actual (para el título, por ejemplo)
    // by navController.currentBackStackEntryAsState(): Observa cambios en la navegación
    val backStackEntry by navController.currentBackStackEntryAsState()

    // Scaffold: Layout base que proporciona estructura común (AppBar, contenido, etc.)
    Scaffold(
        modifier = Modifier.fillMaxSize(), // Ocupa toda la pantalla disponible
        topBar = {
            // AppTopBar: Barra superior que muestra el título
            // Le pasamos backStackEntry para que pueda cambiar el título según la pantalla
            AppTopBar(backStackEntry)
        }
    )
    {
        // innerPadding: Espacio que Scaffold reserva para la TopBar
        // Lo usamos para que el contenido no quede oculto debajo de la barra
        innerPadding ->

            // contentModifier: Modificador que aplica el padding necesario
            // consumeWindowInsets: Consume los insets del sistema (barra de estado, etc.)
            // padding(innerPadding): Añade el espacio de la TopBar
            val contentModifier = Modifier.consumeWindowInsets(innerPadding).padding(innerPadding)
            
            // NavHost: Contenedor que muestra la pantalla actual según la ruta
            NavHost(
                navController = navController, // El controlador que maneja la navegación
                startDestination = startDestination // Pantalla inicial (Route.List)
            )
            {
                // Definimos las dos pantallas posibles:

                // Pantalla de lista de Pokémons
                pokemonListDestination(
                    contentModifier,
                    onNavigateToDetails = {
                        // Callback: Cuando el usuario hace click en un Pokémon,
                        // navegamos a su detalle
                        navController.navigateToPokemonDetails(it)
                    }
                )
                
                // Pantalla de detalle de un Pokémon
                pokemonDetailDestination(contentModifier)
            }
    }
}





