package org.elcampico.socio_vm.ui.alta

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import org.elcampico.socio_vm.data.model.Socio
import org.elcampico.socio_vm.data.model.TipoSocio


@Composable
fun PantallaAltaSocio(
    socio: Socio,
    sePuedeEnviar: Boolean,
    onCambio: (Socio) ->Unit,
    onEnviar: ()->Unit,
    onLimpiar: ()->Unit,
){
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp))
    {
        OutlinedTextField(
            value= socio.nombre,
            onValueChange = {onCambio(socio.copy(nombre = it))},
            label = {Text("Nombre")}
        )
        OutlinedTextField(
            value= socio.correo,
            onValueChange = {onCambio(socio.copy(correo = it))},
            label = {Text("Correo")}
        )
        OutlinedTextField(
            value= socio.telefono,
            onValueChange = {onCambio(socio.copy(telefono = it))},
            label = {Text("Teléfono")}
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
            TipoSocio.entries.forEach { tipo->
                FilterChip(
                    selected = socio.tipo == tipo,
                    onClick = {onCambio(socio.copy(tipo=tipo))},
                    label = { Text(tipo.etiqueta)}
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
            Button(onClick = onEnviar, enabled = sePuedeEnviar){
                Text("Enviar")
            }
            OutlinedButton(onClick = onLimpiar){
                Text("Limpiar")
            }
        }
    }


}