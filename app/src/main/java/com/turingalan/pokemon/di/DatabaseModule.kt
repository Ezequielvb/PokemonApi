package com.turingalan.pokemon.di

import android.content.Context
import androidx.room.Room
import com.turingalan.pokemon.data.local.PokemonDao
import com.turingalan.pokemon.data.local.PokemonDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * [MÓDULO DE HILT - CONFIGURACIÓN DE BASE DE DATOS]
 *
 * Este módulo proporciona las dependencias relacionadas con Room (base de datos local).
 * Hilt usa estos métodos para crear la base de datos y el DAO cuando se necesitan.
 *
 * @Module: Le dice a Hilt que esta clase es un módulo de configuración
 * @InstallIn(SingletonComponent::class): La base de datos vive durante toda la app (Singleton)
 */
@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {

    /**
     * Proporciona la instancia de la base de datos Room.
     *
     * @Provides: Cuando alguien pida un PokemonDatabase, usa este método
     * @Singleton: Solo se crea UNA instancia de la base de datos (es costoso crear múltiples)
     * @ApplicationContext: Hilt inyecta automáticamente el Context de la aplicación
     *
     * @param applicationContext: Context de la aplicación (inyectado por Hilt)
     * @return PokemonDatabase: La base de datos configurada y lista para usar
     */
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext applicationContext: Context
    ): PokemonDatabase {
        // Room.databaseBuilder: Constructor para crear la base de datos
        val database = Room.databaseBuilder(
            context = applicationContext, // Context necesario para crear archivos en el dispositivo
            PokemonDatabase::class.java, // Clase abstracta que representa la BD
            name = "pokemon-db" // Nombre del archivo de la base de datos SQLite
        ).build() // Construye la instancia final
        
        return database
    }

    /**
     * Proporciona el DAO (Data Access Object) para acceder a la tabla de Pokémons.
     *
     * @Provides: Cuando alguien pida un PokemonDao, usa este método
     * @param database: La base de datos (inyectada automáticamente por Hilt)
     *                  Hilt sabe que necesita provideDatabase() primero
     *
     * @return PokemonDao: El DAO que permite hacer queries a la tabla de Pokémons
     */
    @Provides
    fun providePokemonDao(
        database: PokemonDatabase
    ): PokemonDao {
        // getPokemonDao(): Método abstracto definido en PokemonDatabase
        // Room genera la implementación automáticamente
        return database.getPokemonDao()
    }
}