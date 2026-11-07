package org.elcampico.trescontadores.ui.contadores

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue


class ContadorViewModel : ViewModel() {

    var veces by mutableStateOf(0)
        private set                 // la pantalla lo lee, no lo cambia

    fun sumar() {
        veces++
    }
}

