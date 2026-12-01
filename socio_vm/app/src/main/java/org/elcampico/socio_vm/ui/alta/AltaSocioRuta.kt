package org.elcampico.socio_vm.ui.alta

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.elcampico.socio_vm.data.leerSocios


@Composable
fun AltaSocioRuta(vm: AltaSocioViewModel= viewModel()){
    val contexto = LocalContext.current
    LaunchedEffect(Unit) {
        vm.cargar(leerSocios(contexto))
    }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ){
        PantallaAltaSocio(
            socio=vm.socio,
            sePuedeEnviar = vm.sePuedeEnviar,
            onCambio = vm::cambiar,
            onEnviar = vm::enviar,
            onLimpiar = vm::limpiar
        )
        ListaEnviados(
            socios = vm.enviados,
            onBorrar = vm::borrar
        )
    }
}