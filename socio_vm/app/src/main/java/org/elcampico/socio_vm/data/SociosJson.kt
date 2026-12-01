package org.elcampico.socio_vm.data

import android.content.Context
import org.elcampico.socio_vm.data.model.Socio
import org.elcampico.socio_vm.data.model.TipoSocio
import org.json.JSONArray

fun leerSocios(contexto: Context): List<Socio> {
    val texto = contexto.assets.open("socios.json")
        .bufferedReader()
        .use { it.readText() }
    val array = JSONArray(texto)

    return List(array.length()) { i ->
        val objeto = array.getJSONObject(i)
        Socio(
            nombre = objeto.getString("nombre"),
            correo = objeto.getString("correo"),
            telefono = objeto.getString("telefono"),
            tipo = TipoSocio.valueOf(objeto.getString("tipo"))
        )
    }
}