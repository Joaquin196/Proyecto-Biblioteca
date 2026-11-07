package org.elcampico.porradam.ui.resultados

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.elcampico.porradam.data.JornadaDePrueba

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun PantallaResultados(
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color(0xFFF4F6F8),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Porra DAM",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Menú"
                        )
                    }
                },
                actions = {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFFD1E7DD),
                        modifier = Modifier.padding(end = 16.dp)
                    ) {
                        Text(
                            text = "38 pts",
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            color = Color(0xFF0F5132),
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            // Barra de navegación inferior idéntica al diseño
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shadowElevation = 8.dp
            ) {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Opción Jornada
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            IconButton(onClick = { }) {
                                Icon(Icons.Default.CalendarToday, contentDescription = "Jornada", tint = Color.Gray)
                            }
                            Text("Jornada", fontSize = 11.sp, color = Color.Gray)
                        }
                        // Opción Resultados (Activa en verde)
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            IconButton(onClick = { }) {
                                Icon(Icons.Default.SportsSoccer, contentDescription = "Resultados", tint = Color(0xFF0F5132))
                            }
                            Text("Resultados", fontSize = 11.sp, color = Color(0xFF0F5132), fontWeight = FontWeight.Bold)
                        }
                        // Opción Clasificación
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            IconButton(onClick = { }) {
                                Icon(Icons.Default.EmojiEvents, contentDescription = "Clasificación", tint = Color.Gray)
                            }
                            Text("Clasificación", fontSize = 11.sp, color = Color.Gray)
                        }
                        // Opción Perfil
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            IconButton(onClick = { }) {
                                Icon(Icons.Default.Person, contentDescription = "Perfil", tint = Color.Gray)
                            }
                            Text("Perfil", fontSize = 11.sp, color = Color.Gray)
                        }
                    }
                    // Línea indicadora inferior típica de Android
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .width(108.dp)
                                .height(4.dp)
                                .background(Color.DarkGray, shape = RoundedCornerShape(2.dp))
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(4.dp))

            // Cabecera con título y selector de jornada desplegable
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "Resultados",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = "Resultados oficiales y puntos obtenidos",
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                }

                // Desplegable "Jornada 1"
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, Color.LightGray)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Jornada 1",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                            tint = Color.Gray
                        )
                    }
                }
            }

            // Lista de partidos con resultados simulados
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 8.dp)
            ) {
                // Lista de partidos de prueba mapeados con datos simulados de goles oficiales y porra
                items(JornadaDePrueba.partidos) { partido ->
                    // Comparamos el id de forma segura manejando cadenas de texto
                    val (golesOficialLocal, golesOficialVisitante, golesPorraLocal, golesPorraVisitante, puntos) = when (partido.id.toString()) {
                        "1" -> listOf(2, 1, 2, 1, 8)
                        "2" -> listOf(3, 0, 2, 0, 4)
                        "3" -> listOf(1, 1, 1, 0, 2)
                        "4" -> listOf(2, 1, 1, 1, 0)
                        else -> listOf(1, 0, 1, 0, 8)
                    }

                    ResultadoCard(
                        partido = partido,
                        golesLocalOficial = golesOficialLocal,
                        golesVisitanteOficial = golesOficialVisitante,
                        golesLocalPorra = golesPorraLocal,
                        golesVisitantePorra = golesPorraVisitante,
                        puntosObtenidos = puntos
                    )
                }

                // Tarjeta inferior de Total Jornada
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(text = "⭐", fontSize = 22.sp)
                                Text(
                                    text = "Total jornada",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFFD1E7DD)
                            ) {
                                Text(
                                    text = "+22 pts",
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                    color = Color(0xFF0F5132),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

