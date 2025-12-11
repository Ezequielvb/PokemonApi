package com.turingalan.pokemon.di

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * [APLICACIÓN - INICIALIZACIÓN DE HILT]
 *
 * Esta clase representa la aplicación Android completa.
 * Se crea ANTES que cualquier Activity y vive durante toda la vida de la app.
 *
 * @HiltAndroidApp: Anotación CRÍTICA de Hilt.
 * - Genera el código necesario para la inyección de dependencias
 * - Crea el "Component" raíz donde se guardan todas las instancias Singleton
 * - Sin esta anotación, Hilt NO funcionará en ninguna parte de tu app
 *
 * IMPORTANTE: Esta clase debe estar registrada en el AndroidManifest.xml
 * como android:name=".di.PokemonApplication"
 */
@HiltAndroidApp
class PokemonApplication(): Application() {
    // No necesitamos código aquí, Hilt hace todo el trabajo automáticamente
    // cuando ve la anotación @HiltAndroidApp
}