package com.turingalan.pokemon.ui.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil3.compose.AsyncImage

/**
 * [PANTALLA DE LISTA - COMPOSABLE PRINCIPAL]
 *
 * Esta es la pantalla que muestra la lista de todos los Pokémons.
 * Es un composable que observa el estado del ViewModel y muestra diferentes UI según ese estado.
 *
 * @param modifier: Permite aplicar modificadores de Compose desde fuera (padding, tamaño, etc.)
 * @param viewModel: El ViewModel que contiene la lógica y el estado. Se obtiene automáticamente con Hilt
 * @param onShowDetail: Callback que se ejecuta cuando el usuario quiere ver el detalle de un Pokémon
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun PokemonListScreen(
    modifier: Modifier = Modifier,
    // hiltViewModel(): Hilt busca o crea el ViewModel y lo inyecta automáticamente
    // Si la pantalla se recrea (por rotación), Hilt devuelve el mismo ViewModel (sobrevive)
    viewModel: PokemonListViewModel = hiltViewModel(),
    onShowDetail: (Long) -> Unit,
) {
    // collectAsState(): Observa el StateFlow del ViewModel y convierte cada cambio en un recomposition
    // Cuando _uiState cambia en el ViewModel, este composable se redibuja automáticamente
    val uiState by viewModel.uiState.collectAsState()
    
    // when: Expresión que evalúa el estado actual y muestra la UI correspondiente
    when (uiState) {
        // Estado inicial: La app acaba de arrancar, aún no hay datos
        is ListUiState.Initial -> {
            // Por ahora no mostramos nada, pero podrías mostrar un mensaje de bienvenida
        }
        
        // Estado de carga: Estamos esperando datos (de la red o BD)
        is ListUiState.Loading -> {
            PokemonLoadingScreen(modifier)
        }
        
        // Estado de éxito: Tenemos datos, los mostramos
        is ListUiState.Success -> {
            // Pasamos el estado completo (que contiene la lista) y el callback de navegación
            PokemonList(modifier, uiState, onShowDetail)
        }
        
        // Estado de error: Algo salió mal (sin internet, error del servidor, etc.)
        is ListUiState.Error -> {
            PokemonError()
        }
    }
}

/**
 * [PANTALLA DE ERROR]
 *
 * Muestra un mensaje cuando ocurre un error al cargar los datos.
 * Es un composable privado (solo se usa dentro de este archivo).
 *
 * @param modifier: Modificador para aplicar estilos
 */
@Composable
private fun PokemonError(
    modifier: Modifier = Modifier
) {
    // Column: Layout vertical que apila elementos uno debajo del otro
    Column(
        modifier = modifier.fillMaxSize(), // Ocupa toda la pantalla disponible
        verticalArrangement = Arrangement.Center, // Centra verticalmente el contenido
        horizontalAlignment = Alignment.CenterHorizontally // Centra horizontalmente el contenido
    ) {
        // Text: Muestra el mensaje de error
        // MaterialTheme.typography.titleLarge: Usa el estilo de texto grande del tema
        Text("Se ha producido un error", style = MaterialTheme.typography.titleLarge)
    }
}

/**
 * [PANTALLA DE CARGA]
 *
 * Muestra un indicador de carga mientras se obtienen los datos.
 * Es un composable privado (solo se usa dentro de este archivo).
 *
 * @param modifier: Modificador para aplicar estilos
 */
@Composable
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
private fun PokemonLoadingScreen(modifier: Modifier) {
    // Column: Layout vertical centrado
    Column(
        modifier = modifier.fillMaxSize(), // Ocupa toda la pantalla
        verticalArrangement = Arrangement.Center, // Centra verticalmente
        horizontalAlignment = Alignment.CenterHorizontally // Centra horizontalmente
    ) {
        // LoadingIndicator: Componente de Material3 que muestra una animación de carga
        LoadingIndicator(
            modifier = Modifier.size(128.dp) // Tamaño del indicador (128x128 dp)
        )
    }
}

/**
 * [LISTA DE POKÉMONS]
 *
 * Muestra la lista scrollable de Pokémons usando LazyColumn.
 * LazyColumn solo renderiza los elementos visibles (y algunos cercanos), lo que la hace eficiente
 * incluso con miles de elementos.
 *
 * @param modifier: Modificador para aplicar estilos
 * @param uiState: El estado que contiene la lista de Pokémons (debe ser Success)
 * @param onShowDetail: Callback para navegar al detalle cuando se hace click
 */
@Composable
private fun PokemonList(
    modifier: Modifier,
    uiState: ListUiState,
    onShowDetail: (Long) -> Unit
) {
    // LazyColumn: Lista vertical que solo renderiza elementos visibles (lazy loading)
    LazyColumn(
        modifier = modifier, // Aplica el modificador recibido
        contentPadding = PaddingValues(horizontal = 8.dp), // Padding horizontal para que no toque los bordes
        verticalArrangement = Arrangement.spacedBy(4.dp) // Espacio de 4dp entre cada elemento
    ) {
        // items: Define los elementos de la lista
        items(
            // items: La lista de Pokémons a mostrar
            // (uiState as ListUiState.Success): Hacemos un cast porque sabemos que en este punto
            // el estado es Success (lo verificamos en el when de arriba)
            items = (uiState as ListUiState.Success).pokemons,
            // key: Identificador único para cada elemento
            // Compose usa esto para optimizar recomposiciones: si un Pokémon cambia,
            // solo redibuja ese elemento, no toda la lista
            key = { item ->
                item.id // El ID del Pokémon es único, perfecto como key
            }
        )
        {
            // it: Cada elemento de la lista (un ListItemUiState)
            // Renderizamos una tarjeta para cada Pokémon
            PokemonListItemCard(
                pokemonId = it.id,
                name = it.name,
                sprite = it.sprite,
                onShowDetail = onShowDetail
            )
        }
    }
}

/**
 * [TARJETA DE ELEMENTO DE LISTA]
 *
 * Representa un Pokémon individual en la lista.
 * Muestra la imagen (sprite) y el nombre, y es clickeable para ver el detalle.
 *
 * @param modifier: Modificador para aplicar estilos adicionales
 * @param pokemonId: ID único del Pokémon (se usa para navegar al detalle)
 * @param name: Nombre del Pokémon
 * @param sprite: URL de la imagen pequeña del Pokémon
 * @param onShowDetail: Callback que se ejecuta cuando el usuario hace click
 */
@Composable
fun PokemonListItemCard(
    modifier: Modifier = Modifier,
    pokemonId: Long,
    name: String,
    sprite: String,
    onShowDetail: (Long) -> Unit,
) {
    // Card: Componente de Material3 que muestra una tarjeta elevada
    Card(
        modifier = Modifier
            .fillMaxWidth() // Ocupa todo el ancho disponible
            .height(128.dp) // Altura fija de 128dp
            // clickable: Hace que toda la tarjeta sea clickeable
            .clickable(
                enabled = true, // La tarjeta está habilitada para clicks
                onClick = {
                    // Cuando se hace click, ejecutamos el callback con el ID del Pokémon
                    onShowDetail(pokemonId)
                }
            )
    ) {
        // Row: Layout horizontal que coloca elementos uno al lado del otro
        Row(
            verticalAlignment = Alignment.CenterVertically, // Centra verticalmente los elementos
            horizontalArrangement = Arrangement.SpaceAround // Distribuye el espacio entre elementos
        ) {
            // AsyncImage: Componente de Coil que carga imágenes desde una URL de forma asíncrona
            // Es mejor que Image porque maneja automáticamente el caché y la carga en background
            AsyncImage(
                modifier = Modifier.size(64.dp), // Tamaño de la imagen (64x64 dp)
                model = sprite, // URL de la imagen
                contentDescription = name, // Texto descriptivo para accesibilidad (lectores de pantalla)
                contentScale = ContentScale.Fit // Escala la imagen para que quepa sin recortar
            )
            
            // Text: Muestra el nombre del Pokémon
            Text(
                text = name,
                style = MaterialTheme.typography.headlineSmall // Estilo de texto mediano del tema
            )
        }
    }
}