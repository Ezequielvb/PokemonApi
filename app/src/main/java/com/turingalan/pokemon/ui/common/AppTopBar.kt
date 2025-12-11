package com.turingalan.pokemon.ui.common

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavBackStackEntry
import com.turingalan.pokemon.R
import com.turingalan.pokemon.ui.detail.PokemonDetailViewModel

/**
 * [BARRA SUPERIOR - TOP BAR]
 *
 * Componente que muestra la barra superior de la aplicación.
 * Actualmente muestra siempre el nombre de la app, pero podría cambiar
 * según la pantalla actual (ej: "Lista de Pokémons" o "Detalle de Pikachu").
 *
 * @param backStackEntry: Información sobre la pantalla actual en la pila de navegación
 *                        Podríamos usarlo para cambiar el título según la ruta
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    backStackEntry: NavBackStackEntry? = null,
    // detailViewModel: Comentado - podría usarse para obtener el nombre del Pokémon
    // y mostrarlo en el título cuando estamos en la pantalla de detalle
    // detailViewModel: PokemonDetailViewModel = hiltViewModel()
) {
    // TODO: Completar el título en función del destino
    // Por ejemplo:
    // - Si estamos en Route.List -> "Lista de Pokémons"
    // - Si estamos en Route.Detail -> "Detalle de [nombre del Pokémon]"

    // TopAppBar: Componente de Material3 que muestra la barra superior
    TopAppBar(
        title = {
            // Text: Muestra el título de la app
            // stringResource: Obtiene el string desde el archivo strings.xml
            // R.string.app_name: Referencia al recurso "app_name" definido en strings.xml
            Text(text = stringResource(R.string.app_name))
        }
    )
}