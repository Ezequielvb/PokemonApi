package com.turingalan.pokemon.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

/**
 * [ESQUEMA DE COLORES - TEMA OSCURO]
 *
 * Define los colores que se usarán cuando la app esté en modo oscuro.
 * Los colores "80" son versiones más claras para mejor contraste en fondos oscuros.
 */
private val DarkColorScheme = darkColorScheme(
    primary = Purple80,        // Color principal (botones, elementos destacados)
    secondary = PurpleGrey80,  // Color secundario (elementos de apoyo)
    tertiary = Pink80          // Color terciario (acentos, detalles)
)

/**
 * [ESQUEMA DE COLORES - TEMA CLARO]
 *
 * Define los colores que se usarán cuando la app esté en modo claro.
 * Los colores "40" son versiones más oscuras para mejor contraste en fondos claros.
 */
private val LightColorScheme = lightColorScheme(
    primary = Purple40,        // Color principal
    secondary = PurpleGrey40,  // Color secundario
    tertiary = Pink40          // Color terciario

    /* Otros colores por defecto que puedes personalizar:
    background = Color(0xFFFFFBFE),      // Color de fondo principal
    surface = Color(0xFFFFFBFE),         // Color de superficies (cards, sheets)
    onPrimary = Color.White,             // Color del texto sobre elementos primary
    onSecondary = Color.White,           // Color del texto sobre elementos secondary
    onTertiary = Color.White,            // Color del texto sobre elementos tertiary
    onBackground = Color(0xFF1C1B1F),    // Color del texto sobre el fondo
    onSurface = Color(0xFF1C1B1F),       // Color del texto sobre superficies
    */
)

/**
 * [TEMA PRINCIPAL DE LA APLICACIÓN]
 *
 * Composable que aplica el tema (colores, tipografía) a toda la app.
 * Debe envolver todo el contenido de la aplicación (normalmente en MainActivity).
 *
 * @param darkTheme: Si es true, usa el tema oscuro. Por defecto, sigue la preferencia del sistema
 * @param dynamicColor: Si es true y el dispositivo lo soporta, usa colores dinámicos (Material You)
 * @param content: Lambda que contiene el contenido de la app (las pantallas)
 */
@Composable
fun PokemonTheme(
    // isSystemInDarkTheme(): Detecta automáticamente si el sistema está en modo oscuro
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color (Material You) está disponible desde Android 12+ (API 31)
    dynamicColor: Boolean = true,
    // content: Lambda con el contenido que se renderizará con este tema
    content: @Composable () -> Unit
) {
    // Elegimos el esquema de colores según las preferencias y capacidades del dispositivo
    val colorScheme = when {
        // Si dynamicColor está habilitado Y el dispositivo es Android 12+ (API 31+)
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            // LocalContext.current: Obtiene el Context actual (necesario para colores dinámicos)
            val context = LocalContext.current
            // Colores dinámicos: Se adaptan al wallpaper del usuario (Material You)
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        // Si el usuario prefiere tema oscuro, usa el esquema oscuro
        darkTheme -> DarkColorScheme
        // Si no, usa el esquema claro
        else -> LightColorScheme
    }

    // MaterialTheme: Aplica el tema a todos los componentes hijos
    // Todos los componentes de Material3 dentro de 'content' usarán estos colores y tipografía
    MaterialTheme(
        colorScheme = colorScheme,    // Esquema de colores elegido
        typography = Typography,      // Tipografía definida en Type.kt
        content = content             // Contenido que se renderizará con este tema
    )
}