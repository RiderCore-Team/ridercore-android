package com.syntaxislab.copiloto.tv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.ClickableSurfaceDefaults
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Surface
import androidx.tv.material3.Text

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PitCrewDashboardScreen()
                }
            }
        }
    }
}

@Composable
fun PitCrewDashboardScreen() {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(800),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    var broadcastAlertActive by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = if (broadcastAlertActive) 
                        listOf(Color(0xFF2A0000), Color(0xFF150000), Color(0xFF050000))
                    else 
                        listOf(Color(0xFF050505), Color(0xFF121212), Color(0xFF020202))
                )
            )
            .padding(40.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            // --- TOP COMMAND BAR ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(14.dp)
                            .clip(CircleShape)
                            .background(if (broadcastAlertActive) Color.Red else Color.Green.copy(alpha = pulseAlpha))
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = if (broadcastAlertActive) "⚠️ ALERTA GENERAL ACTIVA EN PISTA" else "CO-PILOTO // BASE CAMP & PITS COMMAND",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        color = if (broadcastAlertActive) Color.Red else Color(0xFF00FFFF)
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Botón de Broadcast de Emergencia desde Pits
                    Surface(
                        modifier = Modifier.padding(end = 16.dp),
                        shape = ClickableSurfaceDefaults.shape(shape = RoundedCornerShape(8.dp)),
                        colors = ClickableSurfaceDefaults.colors(
                            containerColor = if (broadcastAlertActive) Color.Red else Color(0xFF330033),
                            focusedContainerColor = Color.Red
                        ),
                        onClick = { broadcastAlertActive = !broadcastAlertActive }
                    ) {
                        Text(
                            text = if (broadcastAlertActive) "CANCELAR ALERTA PITS" else "⚠️ BROADCAST EMERGENCIA",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }

                    Text(
                        text = "3 PILOTOS",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFF00FF)
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // --- RIDERS TELEMETRY CARDS GRID ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterHorizontally)
            ) {
                RiderTelemetryCard(
                    riderName = "Líder // NiTo",
                    bikeModel = "BMW R1250GS",
                    speed = "132",
                    unit = "km/h",
                    distanceToLeader = "0 m (Líder)",
                    status = "EN CURSA",
                    statusColor = Color.Green,
                    isSos = false
                )
                RiderTelemetryCard(
                    riderName = "Escuadrón // Alex",
                    bikeModel = "Ducati Multistrada",
                    speed = "0",
                    unit = "km/h",
                    distanceToLeader = "+450 m",
                    status = "EN PITS",
                    statusColor = Color.Yellow,
                    isSos = false
                )
                RiderTelemetryCard(
                    riderName = "Escuadrón // Carlos",
                    bikeModel = "KTM 1290 Super Adventure",
                    speed = "118",
                    unit = "km/h",
                    distanceToLeader = "+1.2 km",
                    status = "¡ALERTA SOS!",
                    statusColor = Color.Red,
                    isSos = true,
                    pulseAlpha = pulseAlpha
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // --- BOTTOM STATUS FOOTER ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF151515))
                    .padding(horizontal = 24.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "SISTEMA DE ENLACE BLUETOOTH & NUBE ACTIVO",
                    fontSize = 12.sp,
                    color = Color.LightGray,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = "FRECUENCIA DE ACTUALIZACIÓN: 1s",
                    fontSize = 12.sp,
                    color = Color(0xFF00FFFF),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun RiderTelemetryCard(
    riderName: String,
    bikeModel: String,
    speed: String,
    unit: String,
    distanceToLeader: String,
    status: String,
    statusColor: Color,
    isSos: Boolean,
    pulseAlpha: Float = 1f
) {
    Surface(
        modifier = Modifier
            .width(360.dp)
            .height(240.dp),
        shape = ClickableSurfaceDefaults.shape(
            shape = RoundedCornerShape(16.dp)
        ),
        colors = ClickableSurfaceDefaults.colors(
            containerColor = if (isSos) Color(0xFF3A0000) else Color(0xFF161616),
            focusedContainerColor = if (isSos) Color(0xFF5A0000) else Color(0xFF262626)
        ),
        scale = ClickableSurfaceDefaults.scale(focusedScale = 1.05f),
        glow = ClickableSurfaceDefaults.glow(
            focusedGlow = androidx.tv.material3.Glow(
                elevation = 12.dp,
                elevationColor = if (isSos) Color.Red else Color(0xFF00FFFF)
            )
        ),
        onClick = {}
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header Card
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(
                        text = riderName,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = bikeModel,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }

                // Status Badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(statusColor.copy(alpha = if (isSos) pulseAlpha else 0.2f))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = status,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSos) Color.White else statusColor
                    )
                }
            }

            // Speed & Distance
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = speed,
                        fontSize = 52.sp,
                        fontWeight = FontWeight.Black,
                        color = if (isSos) Color.Red else Color(0xFFFF00FF) // Neon Fuchsia
                    )
                    Text(
                        text = unit,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray,
                        modifier = Modifier.padding(bottom = 10.dp)
                    )
                }

                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = "Distancia",
                        fontSize = 11.sp,
                        color = Color.Gray
                    )
                    Text(
                        text = distanceToLeader,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}
