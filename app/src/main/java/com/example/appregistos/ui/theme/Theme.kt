package com.example.appregistos.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = Emocion,
    onPrimary = TextoSobreEmocion,
    primaryContainer = Ambicion,
    onPrimaryContainer = TextoSobreAmbicion,

    secondary = Esperanza,
    onSecondary = TextoSobreAmbicion,
    secondaryContainer = Esperanza.copy(alpha = 0.14f),
    onSecondaryContainer = Ambicion,

    tertiary = Ambicion,
    onTertiary = TextoSobreAmbicion,

    background = FondoClaro,
    onBackground = TextoPrincipal,
    surface = SuperficieTarjeta,
    onSurface = TextoPrincipal,
    surfaceVariant = SuperficieTarjeta,
    onSurfaceVariant = TextoSecundario,
    outline = Esperanza,            // Bordes con Esperanza (#05A648)
    outlineVariant = Esperanza.copy(alpha = 0.45f)
)

private val DarkColorScheme = darkColorScheme(
    primary = Emocion,
    onPrimary = TextoSobreEmocion,
    primaryContainer = Ambicion,
    onPrimaryContainer = TextoSobreAmbicion,

    secondary = Esperanza,
    onSecondary = TextoSobreAmbicion,
    secondaryContainer = Esperanza.copy(alpha = 0.22f),
    onSecondaryContainer = Emocion,

    tertiary = Emocion,
    onTertiary = TextoSobreEmocion,

    background = FondoOscuro,
    onBackground = TextoOscuro,
    surface = SuperficieOscura,
    onSurface = TextoOscuro,
    surfaceVariant = SuperficieOscura,
    onSurfaceVariant = TextoOscuro.copy(alpha = 0.78f),
    outline = Esperanza,
    outlineVariant = Esperanza.copy(alpha = 0.5f)
)

@Composable
fun SaludTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}