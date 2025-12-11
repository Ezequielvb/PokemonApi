package com.turingalan.pokemon.data.repository

import com.turingalan.pokemon.data.model.Pokemon
import kotlinx.coroutines.flow.Flow

/**
 * [REPOSITORIO - INTERFAZ (CONTRATO)]
 *
 * Esta interfaz define QUÉ operaciones de datos necesita la aplicación,
 * pero NO dice CÓMO se implementan.
 *
 * Es el "contrato" que debe cumplir cualquier implementación del repositorio.
 * Esto permite cambiar la implementación (ej: de una API real a datos de prueba)
 * sin modificar el código que usa el repositorio (ViewModels).
 *
 * Principios:
 * - Abstracción: La UI no sabe si los datos vienen de internet, BD o memoria
 * - Single Source of Truth: El repositorio es la única fuente de datos para la UI
 * - Testabilidad: Puedes crear implementaciones falsas para testing
 */
interface PokemonRepository {

    /**
     * Lee un Pokémon específico por su ID.
     *
     * @param id: ID del Pokémon a buscar
     * @return Result<Pokemon>: Resultado que puede ser éxito (con el Pokémon) o error
     *         Result es una clase de Kotlin que encapsula éxito/fallo de forma segura
     */
    suspend fun readOne(id: Long): Result<Pokemon>

    /**
     * Lee todos los Pokémons disponibles.
     *
     * @return Result<List<Pokemon>>: Lista de Pokémons o un error
     */
    suspend fun readAll(): Result<List<Pokemon>>

    /**
     * Observa cambios en la lista de Pokémons (programación reactiva).
     *
     * A diferencia de readAll() que devuelve una "foto" instantánea,
     * observe() devuelve un Flow que emite nuevos valores cada vez que los datos cambian.
     *
     * Ejemplo: Si guardas un nuevo Pokémon en la BD, este Flow emitirá automáticamente
     * la nueva lista, y la UI se actualizará sola.
     *
     * @return Flow<Result<List<Pokemon>>>: Flujo reactivo de la lista de Pokémons
     */
    fun observe(): Flow<Result<List<Pokemon>>>
}