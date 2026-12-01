package org.elcampico.socio_vm.ui.alta

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.elcampico.socio_vm.data.model.Socio
import org.elcampico.socio_vm.data.SocioDePrueba
import org.elcampico.socio_vm.data.guardarFiltro
import org.elcampico.socio_vm.data.leerFiltro
import org.elcampico.socio_vm.data.model.TipoSocio
import java.util.UUID

class AltaSocioViewModel : ViewModel() {

    var socio by mutableStateOf(Socio())
        private set

    val enviados = mutableStateListOf<Socio>()

    /* Si quieres cargar los socios desde el object de sociosDePrueba */
    init {
        // enviados.addAll(SocioDePrueba.lista)
        viewModelScope.launch {
            filtro = leerFiltro(get).first()
        }
    }

    private var cargado = false

    var filtro by mutableStateOf<TipoSocio?>(null)
        private set

    val visibles: List<Socio>
        get() = if (filtro == null) enviados
            else enviados.filter { it.tipo == filtro }

    fun filtrar(tipo: TipoSocio?) {
        filtro = tipo
        viewModelScope.launch {
            guardarFiltro(getApplication(), tipo)
        }
    }


    fun cargar(lista: List<Socio>){
        if (cargado) return
        enviados.addAll(lista)
        cargado = true
    }

    val sePuedeEnviar: Boolean
        get() = socio.nombre.isNotBlank() && "@" in socio.correo

    fun cambiar(nuevo: Socio){
        socio = nuevo
    }
    fun enviar(){
        val nuevo = socio.copy(id=UUID.randomUUID().toString())
        enviados.add(socio)
        socio = Socio()
    }
    fun limpiar(){
        socio = Socio()
    }
    fun borrar(enviado: Socio){
        // enviados.remove(enviado)
        enviados.removeAll{ it.id==enviado.id }
    }
}