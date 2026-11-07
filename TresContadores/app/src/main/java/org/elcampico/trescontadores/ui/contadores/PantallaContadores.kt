package org.elcampico.trescontadores.ui.contadores

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

// 0 · Pieza común: dibuja una tarjeta. No guarda nada.
@Composable
fun TarjetaContador(
    titulo: String,
    veces: Int,
    onSumar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = titulo, fontWeight = FontWeight.Bold)
                Text(text = "$veces", fontSize = 32.sp)
            }
            Button(onClick = onSumar) { Text("+1") }
        }
    }
}

// 1 · remember: el valor vive en la composición
@Composable
fun ContadorRemember(modifier: Modifier = Modifier) {
    var veces by remember { mutableStateOf(0) }
    TarjetaContador(
        titulo = "remember",
        veces = veces,
        onSumar = { veces++ },
        modifier = modifier
    )
}

// 2 · rememberSaveable: además, se copia en el Bundle
@Composable
fun ContadorSaveable(modifier: Modifier = Modifier) {
    var veces by rememberSaveable { mutableStateOf(0) }
    TarjetaContador(
        titulo = "rememberSaveable",
        veces = veces,
        onSumar = { veces++ },
        modifier = modifier
    )
}

// 3 · ViewModel: el valor vive fuera de Compose
@Composable
fun ContadorConViewModel(
    modifier: Modifier = Modifier,
    vm: ContadorViewModel = viewModel()
) {
    TarjetaContador(
        titulo = "ViewModel",
        veces = vm.veces,
        onSumar = vm::sumar,
        modifier = modifier
    )
}

// La pantalla: un interruptor y los tres contadores
@Composable
fun PantallaContadores(modifier: Modifier = Modifier) {
    var visibles by rememberSaveable { mutableStateOf(true) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Tres contadores",
            style = MaterialTheme.typography.headlineSmall
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(
                checked = visibles,
                onCheckedChange = { visibles = it }
            )
            Spacer(Modifier.width(8.dp))
            Text(if (visibles) "Contadores visibles" else "Ocultos")
        }
        if (visibles) {             // al ocultarlos, salen de la composición
            ContadorRemember()
            ContadorSaveable()
            ContadorConViewModel()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TarjetaContadorPreview() {
    TarjetaContador(titulo = "remember", veces = 3, onSumar = {})
}

