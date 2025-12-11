package com.turingalan.pokemon.ui.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.turingalan.pokemon.R


/**
 * [PANTALLA DE DETALLE - COMPOSABLE PRINCIPAL]
 *
 * Esta es la pantalla que muestra el detalle de un Pokémon específico.
 * Hay dos funciones con el mismo nombre pero diferentes parámetros (sobrecarga):
 * - Una que obtiene el ViewModel y el estado
 * - Otra que recibe los datos directamente (útil para previews y testing)
 *
 * @param modifier: Modificador para aplicar estilos
 * @param viewModel: ViewModel que contiene la lógica y el estado (inyectado por Hilt)
 */
@Composable
fun PokemonDetailScreen(
    modifier: Modifier = Modifier,
    // hiltViewModel(): Hilt busca o crea el ViewModel automáticamente
    // El ViewModel lee el ID del Pokémon desde los argumentos de navegación
    viewModel: PokemonDetailViewModel = hiltViewModel()
) {
    // collectAsStateWithLifecycle(): Similar a collectAsState, pero respeta el ciclo de vida
    // Si la pantalla está en background, no procesa actualizaciones (ahorra recursos)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    
    // Llamamos a la versión "pura" del composable pasándole los datos del estado
    PokemonDetailScreen(
        modifier = modifier,
        name = uiState.name,
        artwork = uiState.artwork,
    )
}

/**
 * [PANTALLA DE DETALLE - COMPOSABLE PURO]
 *
 * Esta versión recibe los datos directamente, sin depender del ViewModel.
 * Es útil para:
 * - Previews en Android Studio
 * - Testing (más fácil de testear sin ViewModel)
 * - Reutilización en otros contextos
 *
 * @param modifier: Modificador para aplicar estilos
 * @param name: Nombre del Pokémon
 * @param artwork: URL de la imagen grande (artwork) del Pokémon, puede ser null
 */
@Composable
fun PokemonDetailScreen(
    modifier: Modifier = Modifier,
    name: String,
    artwork: String?,
) {
    // Column: Layout vertical que apila elementos
    Column(
        modifier = modifier.fillMaxSize(), // Ocupa toda la pantalla disponible
        horizontalAlignment = Alignment.CenterHorizontally // Centra horizontalmente el contenido
    ) {
        // Verificamos si tenemos una imagen antes de mostrarla
        if (artwork != null) {
            // AsyncImage: Carga la imagen desde la URL de forma asíncrona
            // Coil maneja automáticamente el caché y la carga en background
            AsyncImage(
                contentDescription = name, // Texto descriptivo para accesibilidad
                model = artwork // URL de la imagen grande del Pokémon
            )
        }
        // Si artwork es null, no mostramos nada (o podrías mostrar un placeholder)
    }
}

//@Preview
//@Composable
//fun PokemonDetailScreenPreview() {
//    Surface {
//        PokemonDetailScreen(name = "Eeve", artworkId = R.drawable.artwork_133)
//
//    }
//
//}