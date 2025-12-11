package com.turingalan.pokemon.ui.navigation

import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.turingalan.pokemon.ui.detail.PokemonDetailScreen
import com.turingalan.pokemon.ui.list.PokemonListScreen
import kotlinx.serialization.Serializable

/**
 * [RUTAS - NAVEGACIÓN TYPE-SAFE]
 *
 * Las rutas definen todas las pantallas posibles de la app.
 * Usamos un 'sealed class' para que el compilador nos avise si olvidamos manejar alguna ruta.
 *
 * @Serializable: Permite que Navigation Compose convierta automáticamente
 * los argumentos (como el ID) en parámetros de URL y viceversa.
 */
@Serializable
sealed class Route(val route: String) {
    /**
     * Ruta para la pantalla de lista de Pokémons.
     * data object: Es un singleton (solo existe una instancia).
     */
    @Serializable
    data object List : Route("pokemon_list")
    
    /**
     * Ruta para la pantalla de detalle de un Pokémon.
     * data class: Puede llevar datos (el ID del Pokémon).
     * El formato "pokemon_detail[$id]" es la sintaxis de Navigation Compose para argumentos.
     */
    @Serializable
    data class Detail(val id: Long) : Route(route = "pokemon_detail[$id]")
}

/**
 * [FUNCIÓN DE EXTENSIÓN - NAVEGACIÓN]
 *
 * Función de extensión que añade un método conveniente a NavController.
 * En lugar de escribir: navController.navigate(Route.Detail(id))
 * Podemos escribir: navController.navigateToPokemonDetails(id)
 */
fun NavController.navigateToPokemonDetails(id: Long) {
    // this.navigate(): Navega a la ruta especificada
    // Route.Detail(id): Crea una instancia de la ruta con el ID del Pokémon
    this.navigate(Route.Detail(id))
}

/**
 * [DESTINO DE NAVEGACIÓN - DETALLE]
 *
 * Define cómo se muestra la pantalla de detalle cuando navegamos a ella.
 *
 * @param modifier: Modificador de Compose para aplicar estilos/espaciado
 */
fun NavGraphBuilder.pokemonDetailDestination(
    modifier: Modifier = Modifier,
) {
    // composable<Route.Detail>: Le dice a Navigation que cuando la ruta sea Route.Detail,
    // muestre el contenido de este bloque
    composable<Route.Detail> {
        // backStackEntry: Contiene información sobre esta pantalla (argumentos, etc.)
        // En este caso no lo usamos, pero está disponible si necesitas leer el ID
        backStackEntry ->
        
        // PokemonDetailScreen: La pantalla de detalle
        // El ViewModel se obtiene automáticamente con hiltViewModel() dentro de la pantalla
        PokemonDetailScreen(
            modifier = modifier,
        )
    }
}

/**
 * [DESTINO DE NAVEGACIÓN - LISTA]
 *
 * Define cómo se muestra la pantalla de lista cuando navegamos a ella.
 *
 * @param modifier: Modificador de Compose para aplicar estilos/espaciado
 * @param onNavigateToDetails: Callback que se ejecuta cuando el usuario quiere ver un detalle
 *                            Recibe el ID del Pokémon como parámetro
 */
fun NavGraphBuilder.pokemonListDestination(
    modifier: Modifier = Modifier,
    onNavigateToDetails: (Long) -> Unit
) {
    // composable<Route.List>: Cuando la ruta sea Route.List, muestra este contenido
    composable<Route.List> {
        // PokemonListScreen: La pantalla de lista
        PokemonListScreen(
            modifier = modifier,
            // onShowDetail: Callback que se pasa a la pantalla
            // Cuando el usuario hace click, se ejecuta y navega al detalle
            onShowDetail = { id ->
                onNavigateToDetails(id)
            }
        )
    }
}