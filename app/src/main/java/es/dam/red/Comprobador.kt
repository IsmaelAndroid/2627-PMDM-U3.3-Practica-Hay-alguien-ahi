package es.dam.red

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import java.io.IOException

/*
 * Prueba tu código con un servidor de mentira: funciona aunque no haya internet.
 * NO hace falta tocar este fichero.
 */

private data class Resultado(val nombre: String, val bien: Boolean, val detalle: String)

private suspend fun revisar(nivel: Nivel): List<Resultado> {
    val respuesta = """[{"id": 7, "${nivel.campo}": "Prueba", "otroCampo": "algo"}]"""
    val tolerante = Json { ignoreUnknownKeys = true }

    // 1: ¿el DTO recoge el campo del JSON?
    val traducido = runCatching { nivel.traducir(tolerante, respuesta) }.getOrNull()

    // 2: ¿a qué ruta llama? El servidor de mentira apunta la ruta y contesta con una lista vacía
    var ruta = ""
    val falso = OkHttpClient.Builder().addInterceptor { cadena ->
        ruta = cadena.request().url.encodedPath.removePrefix("/")
        Response.Builder().request(cadena.request()).protocol(Protocol.HTTP_1_1).code(200).message("OK")
            .body("[]".toResponseBody("application/json".toMediaType())).build()
    }.build()
    runCatching { nivel.descargar(crearRetrofit(tolerante, falso)) }

    // 3: ¿tu traductor aguanta un campo que no conoce?
    val aguanta = runCatching { nivel.traducir(nivel.json, respuesta) }.isSuccess

    // 4: ¿qué estado sale si todo va bien y si no hay red?
    val lista = listOf(Fila(1, "Prueba"))
    val bien = runCatching { nivel.pedir { lista } }.getOrNull()
    val mal = runCatching { nivel.pedir { throw IOException("sin red") } }

    return listOf(
        Resultado("1 · DTO", traducido == listOf(Fila(7, "Prueba")), "el texto llega vacío: en el JSON, el campo se llama ${nivel.campo}"),
        Resultado("2 · Ruta", ruta == nivel.ruta, "pide $ruta y tiene que pedir ${nivel.ruta}"),
        Resultado("3 · Campos de más", aguanta, "si el JSON trae un campo que no conoces, falla"),
        Resultado("4 · Estados", bien == Estado.Datos(lista) && mal.getOrNull() == Estado.Error("sin red"),
            if (mal.isFailure) "si no hay red, la app se cierra" else "tiene que dar Datos o Error, con su mensaje"),
    )
}

@Composable
fun Comprobador(nivel: Nivel) {
    val resultados by produceState<List<Resultado>?>(null) {
        value = withContext(Dispatchers.IO) { revisar(nivel) }
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            val lista = resultados
            if (lista == null) {
                Text("Comprobador: probando…", style = MaterialTheme.typography.titleMedium)
            } else {
                Text("Comprobador: ${lista.count { it.bien }} de 4", style = MaterialTheme.typography.titleMedium)
                lista.forEach {
                    Text((if (it.bien) "✅ " else "❌ ") + it.nombre)
                    if (!it.bien) Text(it.detalle, Modifier.padding(start = 26.dp), style = MaterialTheme.typography.bodySmall)
                }
                Text("🧪 5 · Prueba unitaria: se ejecuta en Android Studio")
            }
        }
    }
}
