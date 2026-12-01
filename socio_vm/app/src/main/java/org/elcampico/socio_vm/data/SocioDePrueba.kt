package org.elcampico.socio_vm.data

import org.elcampico.socio_vm.data.model.Socio
import org.elcampico.socio_vm.data.model.TipoSocio

object SocioDePrueba {
    val lista = listOf(
        Socio("Ana", "ana@correo.es", "98898", TipoSocio.ESTUDIANTE),
        Socio("Luis", "luis@correo.es", "93252", TipoSocio.FAMILIA),
        Socio("Marta", "marta@correo.es", "23587", TipoSocio.PROFESORADO)
    )
}