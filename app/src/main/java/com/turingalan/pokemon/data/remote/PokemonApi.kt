package com.turingalan.pokemon.data.remote

import androidx.compose.ui.geometry.Offset
import com.turingalan.pokemon.data.remote.model.PokemonListRemote
import com.turingalan.pokemon.data.remote.model.PokemonRemote
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * [CAPA DE DATOS - REMOTA - API]
 *
 * Esta interfaz define cómo hablamos con el servidor (PokeAPI).
 * Retrofit es una librería que lee estas anotaciones y genera automáticamente
 * el código HTTP real (llamadas HTTP, parsing JSON, etc.).
 *
 * IMPORTANTE: Esta interfaz NO se implementa manualmente.
 * Retrofit crea la implementación en tiempo de compilación usando estas anotaciones.
 */
interface PokemonApi {

    /**
     * Pide una lista de Pokémons desde la API.
     * Endpoint: GET https://pokeapi.co/api/v2/pokemon/
     *
     * @GET("/api/v2/pokemon/"): Anotación que indica el método HTTP (GET) y la ruta
     * @Query: Añade parámetros de consulta a la URL.
     *         Ejemplo: readAll(limit=20, offset=0) → /api/v2/pokemon/?limit=20&offset=0
     * @suspend: Las peticiones de red son lentas (pueden tardar segundos).
     *           'suspend' permite que la corrutina se pause y no bloquee el hilo principal.
     *           Mientras espera la respuesta, otras corrutinas pueden ejecutarse.
     *
     * @param limit: Número máximo de Pokémons a devolver (por defecto 60)
     * @param offset: Número de Pokémons a saltar (para paginación, por defecto 0)
     * @return Response<PokemonListRemote>: Respuesta de Retrofit que contiene:
     *         - body: Los datos si fue exitoso (200 OK)
     *         - code: Código HTTP (200, 404, 500, etc.)
     *         - isSuccessful: Boolean que indica si fue exitoso
     */
    @GET("/api/v2/pokemon/")
    suspend fun readAll(
        @Query("limit") limit: Int = 60,
        @Query("offset") offset: Int = 0
    ): Response<PokemonListRemote>

    /**
     * Pide un Pokémon específico por su ID numérico.
     * Endpoint: GET https://pokeapi.co/api/v2/pokemon/{id}
     *
     * @GET("/api/v2/pokemon/{id}"): La parte {id} es un placeholder que se reemplaza
     * @Path("id"): Indica que el parámetro 'id' reemplaza {id} en la URL
     *              Ejemplo: readOne(25) → /api/v2/pokemon/25
     *
     * @param id: ID numérico del Pokémon (ej: 25 para Pikachu)
     * @return Response<PokemonRemote>: Detalle completo del Pokémon
     */
    @GET("/api/v2/pokemon/{id}")
    suspend fun readOne(@Path("id") id: Long): Response<PokemonRemote>

    /**
     * Pide un Pokémon específico por su nombre.
     * Endpoint: GET https://pokeapi.co/api/v2/pokemon/{name}
     *
     * NOTA: Esta es una sobrecarga de la función anterior (mismo nombre, diferente parámetro).
     * Kotlin distingue entre ambas por el tipo del parámetro (Long vs String).
     *
     * @Path("name"): El parámetro 'name' reemplaza {name} en la URL
     *                Ejemplo: readOne("pikachu") → /api/v2/pokemon/pikachu
     *
     * @param name: Nombre del Pokémon en minúsculas (ej: "pikachu", "charizard")
     * @return Response<PokemonRemote>: Detalle completo del Pokémon
     */
    @GET("/api/v2/pokemon/{name}")
    suspend fun readOne(@Path("name") name: String): Response<PokemonRemote>
}