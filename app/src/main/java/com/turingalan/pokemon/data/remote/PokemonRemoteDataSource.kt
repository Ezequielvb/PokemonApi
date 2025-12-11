package com.turingalan.pokemon.data.remote

import com.turingalan.pokemon.data.PokemonDataSource
import com.turingalan.pokemon.data.model.Pokemon
import com.turingalan.pokemon.data.remote.model.PokemonRemote
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.shareIn
import javax.inject.Inject

/**
 * [CAPA DE DATOS - REMOTA - DATA SOURCE]
 *
 * Esta clase implementa 'PokemonDataSource' usando la API (Internet).
 * Se encarga de llamar a la API, recibir los datos "crudos" (JSON/DTOs) y convertirlos al Dominio.
 */
class PokemonRemoteDataSource @Inject constructor(
    private val api: PokemonApi,
    private val scope: CoroutineScope
): PokemonDataSource {

    /**
     * Añadir Pokémons a la API remota.
     * 
     * En este ejemplo, la API de PokeAPI es de solo lectura (no permite crear/modificar Pokémons).
     * Por eso esta función no tiene implementación.
     * 
     * En una app real con tu propia API, aquí harías un POST para crear nuevos Pokémons.
     */
    override suspend fun addAll(pokemonList: List<Pokemon>) {
        TODO("Not yet implemented")
    }

    /**
     * Observa cambios en los datos remotos.
     * 
     * NOTA: En una app real, el Flow reactivo normalmente viene de la Base de Datos Local,
     * no de la API remota (las APIs REST no son reactivas por naturaleza).
     * 
     * Esta implementación es básica: emite una lista vacía primero y luego los datos de la red.
     * 
     * @return Flow<Result<List<Pokemon>>>: Flujo que emite los datos de la red
     */
    override fun observe(): Flow<Result<List<Pokemon>>> {
        // flow { }: Crea un Flow manualmente
        return flow {
            // 1. Emitimos una lista vacía al principio (estado inicial)
            emit(Result.success(listOf<Pokemon>()))
            
            // 2. Llamamos a la red para obtener los datos reales
            val result = readAll()
            
            // 3. Emitimos el resultado de la red (éxito o error)
            emit(result)
        }.shareIn(
            // shareIn: Comparte este Flow entre múltiples suscriptores
            // Si varios ViewModels observan, solo se hace una llamada a la red
            scope = scope, // Ámbito de corrutina donde se ejecuta
            // WhileSubscribed(5_000L): Mantiene el Flow activo mientras hay suscriptores
            // y 5 segundos después de que el último se desuscriba (para evitar reconexiones rápidas)
            started = SharingStarted.WhileSubscribed(5_000L),
            // replay = 1: Cuando un nuevo suscriptor se conecta, recibe inmediatamente
            // el último valor emitido (útil para que la UI no empiece vacía)
            replay = 1
        )
    }

    /**
     * Descarga la lista completa de Pokémons desde la API.
     * 
     * IMPORTANTE: La API de PokeAPI tiene una limitación:
     * - /api/v2/pokemon/ solo devuelve nombres y URLs, NO las imágenes
     * - Para obtener las imágenes (sprites), debemos hacer una petición adicional
     *   por cada Pokémon (patrón N+1)
     * 
     * Esto es ineficiente pero es cómo funciona esta API específica.
     * En una API propia, normalmente devolverías todos los datos en una sola petición.
     *
     * @return Result<List<Pokemon>>: Lista de Pokémons o un error
     */
    override suspend fun readAll(): Result<List<Pokemon>> {
        try {
            // 1. Llamada a la API para obtener la lista básica
            // Aunque parece "síncrona", está dentro de una función suspend, así que
            // no bloquea el hilo principal. La corrutina se pausa hasta que llegue la respuesta.
            val response = api.readAll(limit = 20, offset = 0)
            
            // Lista mutable donde acumularemos los Pokémons completos
            val finalList = mutableListOf<Pokemon>()

            // 2. Verificamos si el servidor respondió exitosamente (código 200-299)
            return if (response.isSuccessful) {
                // response.body(): Obtiene el cuerpo de la respuesta (los datos JSON parseados)
                // !!: Operador de aserción no-null (peligroso, pero sabemos que si isSuccessful es true, body existe)
                // En producción, mejor usar: response.body()?.let { ... }
                val body = response.body()!!
                
                // 3. La API solo devuelve nombres, así que debemos pedir el detalle de CADA Pokémon
                // para obtener las imágenes. Esto genera N+1 requests (1 para la lista + N para cada detalle)
                for (result in body.results) {
                    // Llamamos a la sobrecarga que acepta String (nombre)
                    val remotePokemon = readOne(name = result.name)
                    
                    // Si la petición fue exitosa, añadimos el Pokémon a la lista
                    remotePokemon?.let {
                        finalList.add(it)
                    }
                }
                
                // Devolvemos la lista completa como éxito
                Result.success(finalList)
            } else {
                // Error del servidor (ej. 404 Not Found, 500 Internal Server Error)
                Result.failure(RuntimeException("Error code: ${response.code()}"))
            }
        } catch (e: Exception) {
            // Error de conexión (ej. Sin internet, timeout, DNS no resuelve)
            // Capturamos cualquier excepción y la devolvemos como fallo
            return Result.failure(e)
        }
    }

    /**
     * Función auxiliar privada para leer un Pokémon por su nombre.
     * 
     * Se usa internamente dentro de readAll() para obtener los detalles de cada Pokémon.
     * 
     * @param name: Nombre del Pokémon en minúsculas (ej: "pikachu")
     * @return Pokemon?: El Pokémon si se obtuvo exitosamente, null si hubo error
     */
    private suspend fun readOne(name: String): Pokemon? {
        // Llamamos a la API usando la sobrecarga que acepta String
        val response = api.readOne(name)
        
        return if (response.isSuccessful) {
            // Si fue exitoso, convertimos el DTO (PokemonRemote) al modelo de dominio (Pokemon)
            // usando la función de extensión toExternal()
            response.body()!!.toExternal() // Mapper de Remote -> Domain
        } else {
            // Si falló, devolvemos null (el caller manejará esto)
            null
        }
    }

    /**
     * Lee un Pokémon específico por su ID numérico.
     * 
     * Esta función se usa cuando ya conoces el ID del Pokémon
     * (ej: cuando navegas desde la lista al detalle).
     *
     * @param id: ID numérico del Pokémon (ej: 25 para Pikachu)
     * @return Result<Pokemon>: El Pokémon si fue exitoso, o un error
     */
    override suspend fun readOne(id: Long): Result<Pokemon> {
        try {
            // Llamamos a la API usando la sobrecarga que acepta Long (ID)
            val response = api.readOne(id)
            
            return if (response.isSuccessful) {
                // Convertimos el DTO al modelo de dominio
                val pokemon = response.body()!!.toExternal()
                Result.success(pokemon)
            } else {
                // Error del servidor
                Result.failure(RuntimeException("Error code: ${response.code()}"))
            }
        } catch (e: Exception) {
            // Error de conexión
            return Result.failure(e)
        }
    }

    /**
     * Verifica si hay errores en la fuente de datos remota.
     * 
     * NOTA: Esta función está incompleta. En una implementación completa,
     * podría verificar cosas como:
     * - Si hay conexión a internet
     * - Si la API está disponible
     * - Si hay errores de autenticación
     */
    override suspend fun isError() {
        TODO("Not yet implemented")
    }
}

/**
 * [MAPPER - REMOTE → DOMAIN]
 * 
 * Función de extensión que convierte el objeto de la API (PokemonRemote/DTO)
 * al objeto de Dominio (Pokemon).
 * 
 * ¿Por qué es importante?
 * - Desacopla la estructura JSON de tu lógica de negocio
 * - Si la API cambia mañana, solo modificas este mapper
 * - El resto de tu app (ViewModel, Repository, etc.) sigue funcionando igual
 * 
 * @receiver PokemonRemote: El objeto DTO que viene de la API
 * @return Pokemon: El modelo limpio de dominio
 */
fun PokemonRemote.toExternal(): Pokemon {
    return Pokemon(
        id = this.id, // El ID viene directo
        name = this.name, // El nombre viene directo
        // Extraemos la URL del sprite desde la estructura anidada
        sprite = this.sprites.front_default,
        // Extraemos la URL del artwork desde una estructura más anidada
        artwork = this.sprites.other.officialArtwork.front_default
    )
}