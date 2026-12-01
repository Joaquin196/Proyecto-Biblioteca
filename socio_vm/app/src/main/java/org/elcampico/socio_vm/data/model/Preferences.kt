package org.elcampico.socio_vm.data

import android.R.attr.name
import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.elcampico.socio_vm.data.model.TipoSocio

//1. Creamos el almacén
private val Context.dataStore by preferencesDataStore(name = "preferencias")
private val CLAVE_FILTRO = stringPreferencesKey("filtro")

fun leerFiltro(contexto: Context): Flow<TipoSocio?> =
    contexto.dataStore.data.map { prefs ->
        prefs[CLAVE_FILTRO]?.let { TipoSocio.valueOf(it)}
    }

suspend fun guardarFiltro(contexto: Context, tipo: TipoSocio?) {
    contexto.dataStore.edit { prefs ->
        if (tipo == null) prefs.remove(CLAVE_FILTRO)
        else prefs[CLAVE_FILTRO] = tipo.name
    }
}

