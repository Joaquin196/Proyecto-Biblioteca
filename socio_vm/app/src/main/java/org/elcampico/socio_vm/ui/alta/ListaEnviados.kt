package org.elcampico.socio_vm.ui.alta

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import org.elcampico.socio_vm.data.model.Socio

@Composable
fun ListaEnviados(socios:List<Socio>, onBorrar:(Socio)->Unit){
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)){
        socios.forEach { socio ->
            TarjetaSocio(socio=socio, onBorrar={onBorrar(socio)})
        }
    }
}