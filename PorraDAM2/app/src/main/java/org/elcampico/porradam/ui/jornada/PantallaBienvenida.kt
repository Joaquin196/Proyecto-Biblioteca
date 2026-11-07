package org.elcampico.porradam.ui.jornada

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.elcampico.porradam.R

@Composable
fun PantallaBienvenida(
    onEntrarClick: (alias: String, codigo: String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Estados para guardar lo que escribe el usuario en los campos
    var alias by rememberSaveable { mutableStateOf("") }
    var codigoGrupo by rememberSaveable { mutableStateOf("") }

    // Definición del degradado (Scrim) para oscurecer la foto por capas y que se lea el texto
    val scrimBrush = Brush.verticalGradient(
        colors = listOf(
            Color.Black.copy(alpha = 0.3f),
            Color.Black.copy(alpha = 0.7f)
        )
    )

    // 1. Box raíz que ocupa toda la pantalla (capas)
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // Capa 1: Imagen de fondo a pantalla completa
        Image(
            painter = painterResource(id = R.drawable.fondo_pantalla_hd), // Cambia por tu recurso de imagen
            contentDescription = null,
            contentScale = androidx.compose.ui.layout.ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )

        // Capa 2: Degradado oscuro (Scrim) superpuesto
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(scrimBrush)
        )

        // Capa 3: Contenido principal (Títulos arriba y Tarjeta blanca abajo)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start
        ) {
            // Espaciador superior para empujar el título hacia la zona central superior
            Spacer(modifier = Modifier.height(40.dp))

            // Textos principales de la cabecera
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Porra",
                        color = Color.White,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "DAM",
                        color = Color(0xFF63D99B), // Verde característico del tema
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = "Pronostica los partidos de cada jornada\ny compite con tu clase.\n¿Quién acertará más?",
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 15.sp,
                    lineHeight = 22.sp
                )
            }

            // Tarjeta inferior flotante con esquinas muy redondeadas (Blanca)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Campo 1: Tu Alias
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "TU ALIAS",
                            color = Color.DarkGray,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                        OutlinedTextField(
                            value = alias,
                            onValueChange = { alias = it },
                            placeholder = { Text("Escribe tu nombre o alias", color = Color.Gray) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = null,
                                    tint = Color.Gray
                                )
                            },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedBorderColor = Color.LightGray,
                                focusedBorderColor = Color.Black
                            )
                        )
                    }

                    // Campo 2: Código del Grupo
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "CÓDIGO DEL GRUPO",
                            color = Color.DarkGray,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                        OutlinedTextField(
                            value = codigoGrupo,
                            onValueChange = { codigoGrupo = it },
                            placeholder = { Text("p. ej. 1A - DAM - 2026", color = Color.Gray) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Group,
                                    contentDescription = null,
                                    tint = Color.Gray
                                )
                            },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedBorderColor = Color.LightGray,
                                focusedBorderColor = Color.Black
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // Botón inferior negro con flecha de acceso
                    Button(
                        onClick = { onEntrarClick(alias, codigoGrupo) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        shape = RoundedCornerShape(26.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                    ) {
                        Text(
                            text = "Entrar en la porra →",
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
private fun PantallaBienvenidaPreview() {
    PantallaBienvenida(onEntrarClick = { _, _ -> })
}

