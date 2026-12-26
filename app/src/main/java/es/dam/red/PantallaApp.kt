package es.dam.red

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import retrofit2.create

/*
 * La pantalla: pide los datos al servidor de verdad y pinta el estado.
 * NO hace falta tocar este fichero, pero míralo: aquí se usa tu código.
 */
@Composable
fun PantallaApp(nivel: Nivel) {
    var estado by remember { mutableStateOf<Estado>(Estado.Inicial) }
    var cierre by remember { mutableStateOf("") }
    val alcance = rememberCoroutineScope()

    fun pedir(llamada: suspend () -> List<Fila>) = alcance.launch {
        cierre = ""
        estado = Estado.Cargando
        try {
            estado = nivel.pedir { conLimite(llamada) } // tu concepto 4
        } catch (e: Exception) {
            // En una app normal esto la cerraría. Aquí se avisa para que puedas seguir
            cierre = "💥 La app se habría cerrado: ${resumir(e.message)}"
            estado = Estado.Inicial
        }
    }

    OutlinedCard(Modifier.fillMaxWidth(), colors = CardDefaults.outlinedCardColors(containerColor = Color.White)) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(nivel.app, style = MaterialTheme.typography.titleLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { pedir { nivel.descargar(nivel.retrofit) } }) { Text("Cargar") }
                OutlinedButton(onClick = {
                    pedir { nivel.retrofit.create<ApiRota>().pedir(); emptyList() }
                }) { Text("Provocar error") }
            }
            if (cierre.isNotEmpty()) Text(cierre, color = MaterialTheme.colorScheme.error)
            // Sin else: si falta un estado, no compila
            when (val e = estado) {
                Estado.Inicial -> if (cierre.isEmpty()) Text("Pulsa Cargar")
                Estado.Cargando -> CircularProgressIndicator()
                is Estado.Error -> Text("ERROR: ${resumir(e.mensaje)}", color = MaterialTheme.colorScheme.error)
                is Estado.Datos -> {
                    Text("Recibidos: ${e.lista.size}", style = MaterialTheme.typography.titleMedium)
                    e.lista.take(5).forEach { Text("${it.id} · ${it.texto.ifEmpty { "(vacío)" }}", maxLines = 1) }
                }
            }
        }
    }
}

/** Solo la primera línea: algunos mensajes traen el JSON entero. */
private fun resumir(mensaje: String?) = mensaje.orEmpty().lineSequence().first().trim().take(120)
