package org.elcampico.biblioteca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import org.elcampico.biblioteca.ui.login.PantallaRegistro
import org.elcampico.biblioteca.ui.theme.BibliotecaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BibliotecaTheme {
                PantallaRegistro(
                    onCrear = { nombre, correo, clave ->
                        // Aquí puedes manejar la acción cuando pulse el botón de crear cuenta
                    },
                    onIrALogin = {
                        // Aquí puedes manejar la navegación para volver al login si lo necesitas
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}