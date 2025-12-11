package com.turingalan.pokemon.di

import com.turingalan.pokemon.data.remote.PokemonApi
import com.turingalan.pokemon.data.PokemonDataSource
import com.turingalan.pokemon.data.remote.PokemonRemoteDataSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


/**
 * [MÓDULO DE HILT - CONFIGURACIÓN REMOTA]
 *
 * Este módulo proporciona las dependencias relacionadas con la API remota.
 * Hilt usa estos métodos para saber cómo crear instancias cuando alguien las necesita.
 *
 * @Module: Le dice a Hilt que esta clase es un módulo de configuración
 * @InstallIn(SingletonComponent::class): Las instancias creadas aquí viven durante toda la app
 *                                         (son Singleton, se crean una vez y se reutilizan)
 */
@Module
@InstallIn(SingletonComponent::class)
class RemoteModule {

    /**
     * Proporciona la instancia de PokemonApi (interfaz de Retrofit).
     *
     * @Provides: Le dice a Hilt "cuando alguien pida un PokemonApi, usa este método"
     * @Singleton: Solo se crea UNA instancia de Retrofit y PokemonApi para toda la app
     *             (es costoso crear múltiples instancias, mejor reutilizar)
     *
     * @return PokemonApi: La interfaz de Retrofit configurada y lista para usar
     */
    @Provides
    @Singleton
    fun providePokemonApi(): PokemonApi {
        // Retrofit.Builder: Constructor para configurar Retrofit
        val retrofit = Retrofit.Builder()
            .baseUrl("https://pokeapi.co") // URL base de la API
            // GsonConverterFactory: Convierte automáticamente JSON ↔ Objetos Kotlin
            // Cuando Retrofit recibe JSON, lo parsea a PokemonRemote, PokemonListRemote, etc.
            .addConverterFactory(GsonConverterFactory.create())
            .build() // Construye la instancia final

        // retrofit.create(): Retrofit genera automáticamente la implementación de PokemonApi
        // usando las anotaciones (@GET, @Path, @Query) que definiste en la interfaz
        return retrofit.create(PokemonApi::class.java)
    }

    /**
     * Proporciona un CoroutineScope para operaciones en background.
     *
     * @Provides: Cuando alguien pida un CoroutineScope (sin calificador), usa este
     *
     * @return CoroutineScope: Ámbito de corrutinas configurado para trabajo en background
     */
    @Provides
    fun provideCoroutineScope(): CoroutineScope {
        // CoroutineScope: Define dónde se ejecutan las corrutinas
        // SupervisorJob(): Si una corrutina falla, no cancela las demás (a diferencia de Job normal)
        // Dispatchers.Default: Hilo para trabajo de CPU (cálculos, procesamiento)
        //                     No es el hilo principal (UI), así que no bloquea la interfaz
        return CoroutineScope(SupervisorJob() + Dispatchers.Default)
    }
}