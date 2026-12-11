package com.duoc.ayanad.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.duoc.ayanad.R
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Azul = TmAzul
private val Fondo = TmFondo
private val BordeAzul = TmBorde

@Composable
fun InicioProductor(
    solicitudesActivas: Int = 2,
    ofertasNuevas: Int = 3,
    onNuevaSolicitud: () -> Unit = {},
    onMisSolicitudes: () -> Unit = {},
    onMiPerfil: () -> Unit = {}
) {
    Scaffold(
        containerColor = Fondo,
        bottomBar = { BarraNavegacionTm() }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = padding.calculateBottomPadding())
                .verticalScroll(rememberScrollState())
        ) {
            // Encabezado: logo a la izquierda, tipo de cuenta a la derecha y "Bienvenido" debajo
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Fondo)
                    .statusBarsPadding()
                    .padding(start = 20.dp, end = 20.dp, top = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logo_tecmundo),
                        contentDescription = "Logo TecMundo",
                        contentScale = ContentScale.Fit,
                        alignment = Alignment.CenterStart,
                        modifier = Modifier.width(140.dp)
                    )
                    Surface(shape = RoundedCornerShape(50), color = Color.Transparent, border = BorderStroke(1.dp, TmBorde)) {
                        Text(
                            text = "Cuenta productor",
                            color = TmTextoSec,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
                Text("Bienvenido", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            }

            Column(modifier = Modifier.padding(20.dp)) {

                // Tarjeta grande: Nueva solicitud
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Azul,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { onNuevaSolicitud() }
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(48.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.25f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null, tint = Color.White)
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Nueva solicitud", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Text("Publica una aplicación", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                        }
                        Text(">", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Dos tarjetas: Mis solicitudes y Mi perfil
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    TarjetaAccion(
                        modifier = Modifier.weight(1f),
                        icono = Icons.Default.Menu,
                        titulo = "Mis solicitudes",
                        subtitulo = "Revisa tus ofertas",
                        onClick = onMisSolicitudes
                    )
                    TarjetaAccion(
                        modifier = Modifier.weight(1f),
                        icono = Icons.Default.Person,
                        titulo = "Mi perfil",
                        subtitulo = "Tus datos",
                        onClick = onMiPerfil
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Resumen
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = TmSuperficie,
                    border = BorderStroke(1.dp, BordeAzul),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Resumen", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(solicitudesActivas.toString(), color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                                Text("Solicitudes activas", color = TmTextoSec, fontSize = 12.sp)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(ofertasNuevas.toString(), color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                                Text("Ofertas nuevas", color = TmTextoSec, fontSize = 12.sp)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Actividad reciente
                Text("Actividad reciente", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(8.dp))
                TarjetaActividad("Nueva oferta de John Dutton", "Granulada - 10 ha")
                Spacer(modifier = Modifier.height(8.dp))
                TarjetaActividad("Solicitud finalizada", "Líquida - 14 ha")
            }
        }
    }
}

@Composable
private fun TarjetaAccion(
    modifier: Modifier,
    icono: ImageVector,
    titulo: String,
    subtitulo: String,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = TmSuperficie,
        border = BorderStroke(1.dp, BordeAzul),
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier.size(44.dp).clip(CircleShape).background(TmCirculo),
                contentAlignment = Alignment.Center
            ) {
                Icon(icono, contentDescription = null, tint = Color.White)
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text(titulo, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text(subtitulo, color = TmTextoSec, fontSize = 12.sp)
        }
    }
}

@Composable
private fun TarjetaActividad(titulo: String, detalle: String) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = TmSuperficie,
        border = BorderStroke(1.dp, BordeAzul),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(TmRojo))
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(titulo, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text(detalle, color = TmTextoSec, fontSize = 12.sp)
            }
        }
    }
}

