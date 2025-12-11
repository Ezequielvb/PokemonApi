package com.turingalan.pokemon.data.model

/**
 * [MODELO DE DOMINIO - POKEMON]
 *
 * Esta es la representación "limpia" de un Pokémon en tu aplicación.
 * Es el modelo que se usa en toda la app (ViewModel, Repository, etc.)
 * y NO depende de cómo se almacenan los datos (BD, API, etc.).
 *
 * Esta clase es parte de la "Capa de Dominio" en Clean Architecture.
 * Es el "idioma común" que hablan todas las capas.
 *
 * data class: En Kotlin, las data classes generan automáticamente:
 * - equals() y hashCode()
 * - toString()
 * - copy()
 * - componentN() (para desestructuración)
 *
 * @param id: Identificador único del Pokémon (ej: 25 para Pikachu)
 * @param name: Nombre del Pokémon en minúsculas (ej: "pikachu")
 * @param sprite: URL de la imagen pequeña (sprite frontal)
 * @param artwork: URL de la imagen grande oficial (artwork)
 */
data class Pokemon(
    val id: Long,
    val name: String,
    val sprite: String,
    val artwork: String,
)