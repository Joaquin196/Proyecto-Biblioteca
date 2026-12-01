package org.elcampico.socio_vm.ui.alta

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.elcampico.socio_vm.data.model.Socio

@Composable
fun TarjetaSocio(socio: Socio, onBorrar: ()->Unit){
    Card(Modifier.fillMaxWidth()){
        Row(
            modifier = Modifier.padding(all = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            Column(Modifier.weight(1f)){
                Text(socio.nombre, fontWeight = FontWeight.Bold)
                Text(socio.correo)
                Text(socio.telefono)
                Text(socio.tipo.etiqueta)
            }
            TextButton(onClick=onBorrar){
                Text("Borrar")
            }
        }
    }
}