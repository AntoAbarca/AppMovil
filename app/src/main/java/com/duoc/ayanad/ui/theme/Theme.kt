package com.duoc.ayanad.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val AzulTecMundo = Color(0xFF0A9CFF)
private val FondoOscuro = Color(0xFF000000)
private val SuperficieOscura = Color(0xFF111111)
private val BordeOscuro = Color(0xFF2A2A2A)
private val TextoBlanco = Color(0xFFFFFFFF)
private val TextoGris = Color(0xFFA3A3A3)
private val RojoError = Color(0xFFFF4D57)

// La app usa el mismo estilo oscuro de TecMundo en modo claro y oscuro
private val LightColorScheme = darkColorScheme(
    primary = AzulTecMundo,
    onPrimary = Color.White,
    background = FondoOscuro,
    onBackground = TextoBlanco,
    surface = SuperficieOscura,
    onSurface = TextoBlanco,
    onSurfaceVariant = TextoGris,
    outline = BordeOscuro,
    outlineVariant = BordeOscuro,
    error = RojoError,

    surfaceContainer = SuperficieOscura,
    surfaceContainerHigh = SuperficieOscura,
    surfaceContainerLow = SuperficieOscura
)

private val DarkColorScheme = darkColorScheme(
    primary = AzulTecMundo,
    onPrimary = Color.White,
    background = FondoOscuro,
    onBackground = TextoBlanco,
    surface = SuperficieOscura,
    onSurface = TextoBlanco,
    onSurfaceVariant = TextoGris,
    outline = BordeOscuro,
    outlineVariant = BordeOscuro,
    error = RojoError,

    surfaceContainer = SuperficieOscura,
    surfaceContainerHigh = SuperficieOscura,
    surfaceContainerLow = SuperficieOscura
)

// Esquinas redondeadas como en el diseño
private val FormasTecMundo = Shapes(
    extraSmall = RoundedCornerShape(12.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp)
)

@Composable
fun AyanadTheme(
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
        shapes = FormasTecMundo,
        content = content
    )
}