package com.turingalan.pokemon.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * [TIPOGRAFÍA DE LA APLICACIÓN]
 *
 * Define los estilos de texto que se usarán en toda la app.
 * Material3 proporciona estilos predefinidos (titleLarge, bodyMedium, labelSmall, etc.)
 * que puedes personalizar aquí.
 *
 * Si no defines un estilo, Material3 usa sus valores por defecto.
 */
val Typography = Typography(
    // bodyLarge: Estilo para texto de cuerpo grande (párrafos largos, descripciones)
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,      // Fuente del sistema (Roboto en Android)
        fontWeight = FontWeight.Normal,        // Peso normal (no bold)
        fontSize = 16.sp,                      // Tamaño de fuente: 16 scaled pixels
        lineHeight = 24.sp,                    // Altura de línea: 24sp (espaciado entre líneas)
        letterSpacing = 0.5.sp                 // Espaciado entre letras: 0.5sp
    )
    /* Otros estilos de texto que puedes personalizar:
    titleLarge = TextStyle(                    // Títulos grandes (ej: nombre de pantalla)
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(                    // Etiquetas pequeñas (ej: hints, captions)
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,        // Peso medio (ligeramente bold)
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)