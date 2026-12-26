package es.dam.red

import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withTimeout
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.ResponseBody
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET
import java.io.IOException

/*
 * Piezas comunes a los tres niveles. NO hace falta tocar este fichero.
 */

/** El servidor de prácticas. Siempre por HTTPS, y la dirección termina en / */
const val SERVIDOR = "https://jsonplaceholder.typicode.com/"

/** Una línea de la lista, para pintarla. */
data class Fila(val id: Int, val texto: String)

/** Los estados de la pantalla. No hay más que estos cuatro. */
sealed interface Estado {
    data object Inicial : Estado
    data object Cargando : Estado
    data class Datos(val lista: List<Fila>) : Estado
    data class Error(val mensaje: String) : Estado
}

/** El cliente: junta la dirección, el conector HTTP y el traductor de JSON. */
fun crearRetrofit(json: Json, http: OkHttpClient = OkHttpClient()): Retrofit = Retrofit.Builder()
    .baseUrl(SERVIDOR)
    .client(http)
    .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
    .build()

/** Espera 8 segundos como mucho. Si no hay respuesta, lanza un error: la rueda no puede girar para siempre. */
suspend fun <T> conLimite(llamada: suspend () -> T): T = try {
    withTimeout(8_000) { llamada() }
} catch (e: TimeoutCancellationException) {
    throw IOException("el servidor no contesta. ¿Tienes internet?")
}

/** Una petición a una ruta que no existe, para ver un error de verdad. */
interface ApiRota {
    @GET("noexiste")
    suspend fun pedir(): ResponseBody
}

/** Un nivel de la práctica: una app pequeña y lo que escribes tú. */
class Nivel(
    val nombre: String,
    val app: String,
    val ruta: String,
    val campo: String,
    val json: Json,
    val traducir: (Json, String) -> List<Fila>,
    val descargar: suspend (Retrofit) -> List<Fila>,
    val pedir: suspend (llamada: suspend () -> List<Fila>) -> Estado,
) {
    /** Un solo cliente para toda la app. */
    val retrofit: Retrofit by lazy { crearRetrofit(json) }
}
