package com.turingalan.pokemon.di

import com.turingalan.pokemon.data.PokemonDataSource
import com.turingalan.pokemon.data.local.PokemonLocalDataSource
import com.turingalan.pokemon.data.remote.PokemonRemoteDataSource
import com.turingalan.pokemon.data.repository.PokemonRepository
import com.turingalan.pokemon.data.repository.PokemonRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Qualifier
import javax.inject.Singleton

/**
 * [MÓDULO DE HILT - CONFIGURACIÓN PRINCIPAL]
 *
 * Este módulo conecta las implementaciones concretas con sus interfaces.
 * Usa @Binds en lugar de @Provides porque las clases ya existen, solo las "vinculamos".
 *
 * @Module: Le dice a Hilt que esta clase es un módulo de configuración
 * @InstallIn(SingletonComponent::class): Las instancias viven durante toda la app
 * abstract class: Los métodos @Binds deben estar en una clase abstracta
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    /**
     * Vincula PokemonRemoteDataSource como la implementación de PokemonDataSource para datos remotos.
     *
     * @Binds: Más eficiente que @Provides cuando solo necesitas conectar una clase con su interfaz
     * @Singleton: Solo una instancia de PokemonRemoteDataSource para toda la app
     * @RemoteDataSource: Calificador que distingue esta implementación de la local
     *                    Cuando alguien pida @RemoteDataSource PokemonDataSource, usa esta
     *
     * @param ds: PokemonRemoteDataSource (Hilt lo crea automáticamente usando su constructor @Inject)
     * @return PokemonDataSource: La interfaz que se expone (el tipo que otros componentes verán)
     */
    @Binds
    @Singleton
    @RemoteDataSource
    abstract fun bindsRemotePokemonDataSource(ds: PokemonRemoteDataSource): PokemonDataSource

    /**
     * Vincula PokemonLocalDataSource como la implementación de PokemonDataSource para datos locales.
     *
     * @LocalDataSource: Calificador que distingue esta implementación de la remota
     *                  Cuando alguien pida @LocalDataSource PokemonDataSource, usa esta
     *
     * @param ds: PokemonLocalDataSource (Hilt lo crea automáticamente)
     * @return PokemonDataSource: La interfaz expuesta
     */
    @Binds
    @Singleton
    @LocalDataSource
    abstract fun bindsLocalPokemonDataSource(ds: PokemonLocalDataSource): PokemonDataSource

    /**
     * Vincula PokemonRepositoryImpl como la implementación de PokemonRepository.
     *
     * Esta es la conexión más importante: cuando un ViewModel pide PokemonRepository,
     * Hilt le dará una instancia de PokemonRepositoryImpl.
     *
     * @param repository: PokemonRepositoryImpl (Hilt lo crea e inyecta sus dependencias)
     * @return PokemonRepository: La interfaz que los ViewModels usarán
     */
    @Binds
    @Singleton
    abstract fun bindPokemonRepository(repository: PokemonRepositoryImpl): PokemonRepository

    // COMENTARIOS: Ejemplos de cómo podrías cambiar la implementación para testing:
    // Si comentas la línea de arriba y descomentas una de estas, cambiarías toda la fuente de datos
    // sin modificar los ViewModels (ejemplo de la flexibilidad de Clean Architecture)
    //abstract fun bindPokemonRepository(repository: PokemonFakeRemoteRepository): PokemonRepository
    //abstract fun bindPokemonRepository(repository: PokemonInMemoryRepository): PokemonRepository
}

/**
 * [CALIFICADOR - LOCAL DATA SOURCE]
 *
 * Calificador de Hilt que permite distinguir entre múltiples implementaciones
 * de la misma interfaz (PokemonDataSource).
 *
 * Uso: Cuando inyectas PokemonDataSource, puedes especificar cuál quieres:
 * - @LocalDataSource PokemonDataSource → PokemonLocalDataSource
 * - @RemoteDataSource PokemonDataSource → PokemonRemoteDataSource
 *
 * @Qualifier: Le dice a Hilt que esta anotación es un calificador
 * @Retention(AnnotationRetention.BINARY): La anotación se mantiene en tiempo de compilación
 *                                         pero no en tiempo de ejecución (optimización)
 */
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class LocalDataSource

/**
 * [CALIFICADOR - REMOTE DATA SOURCE]
 *
 * Calificador de Hilt que distingue la implementación remota de PokemonDataSource.
 *
 * @Qualifier: Le dice a Hilt que esta anotación es un calificador
 * @Retention(AnnotationRetention.BINARY): Se mantiene en compilación, no en ejecución
 */
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class RemoteDataSource