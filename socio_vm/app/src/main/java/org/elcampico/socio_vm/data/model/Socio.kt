package org.elcampico.socio_vm.data.model

enum class TipoSocio(val etiqueta: String) {
    ESTUDIANTE("Estudiante"),
    PROFESORADO("Profesorado"),
    FAMILIA("Familia")
}

data class Socio(
    val nombre: String = "",
    val correo: String = "",
    val telefono: String = "",
    val tipo: TipoSocio = TipoSocio.ESTUDIANTE
)