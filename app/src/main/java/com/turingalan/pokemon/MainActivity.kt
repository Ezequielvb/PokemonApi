package com.turingalan.pokemon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.turingalan.pokemon.ui.navigation.NavGraph
import com.turingalan.pokemon.ui.theme.PokemonTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * [ACTIVITY PRINCIPAL - PUNTO DE ENTRADA]
 *
 * Esta es la Activity principal de la aplicación. Es el primer componente que se ejecuta
 * cuando el usuario abre la app.
 *
 * @AndroidEntryPoint: Anotación de Hilt que permite inyectar dependencias en esta Activity.
 * Sin esto, no podrías usar @Inject en esta clase.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    
    /**
     * [CICLO DE VIDA - onCreate]
     *
     * Se ejecuta cuando la Activity se crea por primera vez.
     * Aquí configuramos la UI usando Jetpack Compose.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState) // Llama al método de la clase padre (obligatorio)
        
        // enableEdgeToEdge(): Hace que la app use toda la pantalla, incluso detrás de la barra de estado
        // Esto da un aspecto más moderno (fullscreen)
        enableEdgeToEdge()
        
        // setContent: Configura el contenido de la Activity usando Compose
        setContent {
            // PokemonTheme: Aplica el tema de colores y tipografía de la app
            PokemonTheme {
                // NavGraph: Define la navegación y muestra la primera pantalla
                NavGraph()
            }
        }
    }
}
