package com.turingalan.pokemon.data.remote.model

import com.google.gson.annotations.SerializedName
import com.turingalan.pokemon.data.model.Pokemon

/**
 * [CAPA DE DATOS - REMOTA - MODELOS (DTOs)]
 *
 * Estas clases son "espejos" de la respuesta JSON que envía la API de PokeAPI.co.
 *
 * Regla de Oro: NUNCA uses estas clases en tu UI o en tu lógica de negocio.
 * Úsalas solo para recibir el JSON y luego conviértelas a tu modelo limpio 'Pokemon' (usando un mapper).
 *
 * ¿Por qué?
 * Si la API cambia mañana y renombra "sprites" a "images", solo tendrás que cambiar este archivo
 * y el mapper. El resto de tu app (ViewModels, UI, Base de datos) ni se enterará.
 */

/**
 * [DTO - LISTA DE POKÉMONS]
 *
 * Representa la respuesta JSON de la lista de Pokémons.
 * Endpoint: GET /api/v2/pokemon/
 *
 * Estructura del JSON:
 * {
 *    "count": 1302,
 *    "next": "https://pokeapi.co/api/v2/pokemon/?offset=20&limit=20",
 *    "previous": null,
 *    "results": [ ... ]  ← Solo usamos este campo
 * }
 *
 * @param results: Lista de elementos básicos (solo nombre y URL, sin imágenes)
 */
data class PokemonListRemote(
    val results: List<PokemonListItemRemote>
)

/**
 * [DTO - ELEMENTO DE LISTA]
 *
 * Representa un elemento individual en la lista de Pokémons.
 * La API solo devuelve el nombre y una URL, NO las imágenes.
 * Para obtener las imágenes, necesitas hacer otra petición al detalle.
 *
 * @param name: Nombre del Pokémon en minúsculas (ej: "pikachu")
 * @param url: URL completa del endpoint de detalle (ej: "https://pokeapi.co/api/v2/pokemon/25/")
 *            No se usa en este código, pero está disponible si lo necesitas
 */
data class PokemonListItemRemote(
    val name: String,
    val url: String,
)

/**
 * [DTO - DETALLE DE POKÉMON]
 *
 * Representa la respuesta JSON completa del detalle de un Pokémon.
 * Endpoint: GET /api/v2/pokemon/{id} o /api/v2/pokemon/{name}
 *
 * NOTA: El JSON real de la API es ENORME (tiene stats, moves, abilities, etc.),
 * pero aquí solo definimos los campos que necesitamos.
 * Retrofit/Gson ignorará automáticamente los campos que no están definidos aquí.
 *
 * @param id: ID numérico único del Pokémon (ej: 25 para Pikachu)
 * @param name: Nombre del Pokémon en minúsculas (ej: "pikachu")
 * @param sprites: Objeto anidado que contiene las URLs de las imágenes
 */
data class PokemonRemote(
    val id: Long,
    val name: String,
    val sprites: PokemonSprites, // Objeto anidado con las imágenes
)

/**
 * [DTO - SPRITES (IMÁGENES)]
 *
 * Estructura anidada que contiene las URLs de las diferentes imágenes del Pokémon.
 * El JSON tiene esta estructura:
 * {
 *   "sprites": {
 *     "front_default": "https://...",  ← Imagen pequeña frontal
 *     "other": { ... }                  ← Imágenes adicionales
 *   }
 * }
 *
 * @param front_default: URL de la imagen pequeña frontal (sprite)
 * @param other: Objeto con imágenes adicionales (artwork, dream world, etc.)
 */
data class PokemonSprites(
    val front_default: String, // URL del sprite frontal
    var other: PokemonOtherSprites, // Otras imágenes (artwork, etc.)
)

/**
 * [DTO - OTRAS IMÁGENES]
 *
 * Contiene imágenes adicionales del Pokémon (artwork oficial, dream world, etc.).
 * El JSON tiene esta estructura:
 * {
 *   "other": {
 *     "official-artwork": { ... }  ← Usamos @SerializedName para mapear el guión
 *   }
 * }
 *
 * @param officialArtwork: Imagen grande oficial del Pokémon (artwork)
 */
data class PokemonOtherSprites(
    // @SerializedName: Mapea el nombre del JSON (con guión) al nombre de la variable Kotlin (camelCase)
    // JSON: "official-artwork" → Kotlin: officialArtwork
    // Esto nos permite seguir las convenciones de Kotlin aunque el JSON use otros formatos
    @SerializedName("official-artwork")
    val officialArtwork: PokemonOfficialArtwork,
)

/**
 * [DTO - ARTWORK OFICIAL]
 *
 * Contiene la URL de la imagen grande oficial (artwork) del Pokémon.
 * Esta es la imagen de alta calidad que se muestra en la pantalla de detalle.
 *
 * @param front_default: URL de la imagen grande frontal oficial
 */
data class PokemonOfficialArtwork(
    val front_default: String
)