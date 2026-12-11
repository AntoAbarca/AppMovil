package com.duoc.ayanad.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.duoc.ayanad.ui.navigation.NavegacionItem
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Colores compartidos (tema oscuro TecMundo)
val TmAzul = Color(0xFF0A9CFF)          // azul de acción
val TmFondo = Color(0xFF000000)         // fondo de pantalla
val TmSuperficie = Color(0xFF111111)    // tarjetas, barra inferior, campos
val TmBorde = Color(0xFF2A2A2A)         // borde fino de tarjetas
val TmCirculo = Color(0xFF262626)       // círculos de iconos / item seleccionado
val TmTextoSec = Color(0xFFA3A3A3)      // texto secundario
val TmRojo = Color(0xFFFF4D57)          // punto de "nuevo" y errores

val REGIONES = listOf(
    "Arica y Parinacota", "Tarapacá", "Antofagasta", "Atacama", "Coquimbo",
    "Valparaíso", "Región Metropolitana", "O'Higgins", "Maule", "Ñuble",
    "Biobío", "La Araucanía", "Los Ríos", "Los Lagos", "Aysén", "Magallanes"
)

val TIPOS_PRODUCTO = listOf("Granulada", "Líquida")

// Los pone AppNavegacion: si son null la pantalla no muestra el botón de inicio/perfil
/** Menú de la barra inferior: lo arma AppNavegacion con lo que entrega NavegacionRepository. */
class MenuNavegacion(
    val items: List<NavegacionItem>,
    val rutaActual: String,
    val onNavegar: (String) -> Unit
)

val LocalMenuNavegacion = compositionLocalOf<MenuNavegacion?> { null }

/** Campos de texto oscuros con letras blancas y borde fino. */
@Composable
fun tmCamposColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = Color.White,
    unfocusedTextColor = Color.White,
    errorTextColor = Color.White,
    disabledTextColor = TmTextoSec,
    focusedContainerColor = TmSuperficie,
    unfocusedContainerColor = TmSuperficie,
    errorContainerColor = TmSuperficie,
    disabledContainerColor = TmSuperficie,
    cursorColor = TmAzul,
    errorCursorColor = TmRojo,
    focusedBorderColor = TmAzul,
    unfocusedBorderColor = TmBorde,
    errorBorderColor = TmRojo,
    focusedLabelColor = TmAzul,
    unfocusedLabelColor = TmTextoSec,
    errorLabelColor = TmRojo,
    focusedPlaceholderColor = TmTextoSec,
    unfocusedPlaceholderColor = TmTextoSec,
    focusedTrailingIconColor = TmTextoSec,
    unfocusedTrailingIconColor = TmTextoSec,
    focusedPrefixColor = Color.White,
    unfocusedPrefixColor = Color.White
)


@Composable
fun EncabezadoTm(titulo: String, onVolver: (() -> Unit)? = null) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(TmFondo)
            .statusBarsPadding()
            .padding(horizontal = 12.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onVolver != null) {
            IconButton(onClick = onVolver) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = Color.White)
            }
        } else {
            Spacer(Modifier.width(12.dp))
        }
        Text(
            titulo,
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun ItemBarraTm(icono: ImageVector, descripcion: String, seleccionado: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .width(56.dp)
            .height(42.dp)
            .clip(CircleShape)
            .background(if (seleccionado) TmCirculo else Color.Transparent)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            icono,
            contentDescription = descripcion,
            tint = if (seleccionado) Color.White else TmTextoSec,
            modifier = Modifier.size(22.dp)
        )
    }
}

/** Barra inferior flotante en forma de píldora, con el item seleccionado resaltado. */
@Composable
fun BarraNavegacionTm(onInicio: () -> Unit = {}, onPerfil: () -> Unit = {}) {
    val menu = LocalMenuNavegacion.current
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(TmFondo)
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = CircleShape,
            color = TmSuperficie,
            border = BorderStroke(1.dp, TmBorde)
        ) {
            Row(
                modifier = Modifier.padding(6.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (menu != null) {
                    // Un botón por cada item que entrega el repositorio según el tipo de usuario
                    menu.items.forEach { item ->
                        ItemBarraTm(
                            icono = item.icono,
                            descripcion = item.titulo,
                            seleccionado = menu.rutaActual == item.ruta,
                            onClick = { menu.onNavegar(item.ruta) }
                        )
                    }
                } else {
                    ItemBarraTm(Icons.Outlined.Home, "Inicio", false, onInicio)
                    ItemBarraTm(Icons.Outlined.Person, "Perfil", false, onPerfil)
                }
            }
        }
    }
}

@Composable
fun EtiquetaEstado(texto: String) {
    Surface(shape = RoundedCornerShape(50), color = TmAzul.copy(alpha = 0.18f)) {
        Text(
            texto, color = TmAzul, fontSize = 12.sp, fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
        )
    }
}


@Composable
fun TarjetaTm(modifier: Modifier = Modifier, onClick: (() -> Unit)? = null, content: @Composable ColumnScope.() -> Unit) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = TmSuperficie,
        border = BorderStroke(1.dp, TmBorde),
        modifier = modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
    ) {
        Column(modifier = Modifier.padding(16.dp), content = content)
    }
}


@Composable
fun SelectorTm(
    etiqueta: String,
    valor: String,
    opciones: List<String>,
    onSeleccion: (String) -> Unit,
    modifier: Modifier = Modifier,
    error: String? = null
) {
    var abierto by remember { mutableStateOf(false) }
    Column(modifier) {
        Box {
            OutlinedTextField(
                value = valor,
                onValueChange = {},
                readOnly = true,
                label = { Text(etiqueta) },
                trailingIcon = { Icon(Icons.Default.KeyboardArrowDown, contentDescription = null) },
                isError = error != null,
                colors = tmCamposColors(),
                modifier = Modifier.fillMaxWidth()
            )
            // Capa transparente para capturar el click sobre el campo
            Box(
                Modifier
                    .matchParentSize()
                    .clickable { abierto = true }
            )
            DropdownMenu(
                expanded = abierto,
                onDismissRequest = { abierto = false },
                modifier = Modifier.background(TmSuperficie)
            ) {
                opciones.forEach { opcion ->
                    DropdownMenuItem(
                        text = { Text(opcion, color = Color.White) },
                        onClick = { onSeleccion(opcion); abierto = false }
                    )
                }
            }
        }
        if (error != null) Text(error, color = TmRojo, fontSize = 12.sp)
    }
}
