package es.dam.red

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import retrofit2.http.GET

/* ═══════════════════════════════════════════════════════════════════
 *  🟡 NIVEL AMARILLO · Sigue los pasos                   (15 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Las mismas 5 cosas con una lista de artículos. La 5 está en
 *  Nivel2AmarilloTest.kt (carpeta app/src/test).
 *  Ahora no tienes la solución, sino LOS PASOS para llegar a ella.
 *  Si te atascas, mira cómo quedó el mismo número en el nivel verde.
 */

// ───────────────────────────────────────────────────────────────────
//  🟡 1 · DTO
//  Esto es lo que manda el servidor (recortado):
//    { "userId": 1, "id": 1, "title": "sunt aut facere" }
//  PASOS:
//    1. Busca en el JSON cómo se llama el campo del título.
//    2. Escríbelo en @SerialName en lugar de titulo, entre comillas.
// ───────────────────────────────────────────────────────────────────
@Serializable
data class Articulo(
    val id: Int,
    @SerialName("titulo")
    val titulo: String = "",
)

// ───────────────────────────────────────────────────────────────────
//  🟡 2 · RUTA
//  PASOS:
//    1. La dirección completa es jsonplaceholder.typicode.com/posts
//    2. En @GET, cambia noexiste por lo que va detrás de la barra.
// ───────────────────────────────────────────────────────────────────
interface ArticulosApi {
    @GET("noexiste")
    suspend fun todos(): List<Articulo>
}

// ───────────────────────────────────────────────────────────────────
//  🟡 3 · CAMPOS DE MÁS
//  PASOS:
//    1. Dentro de las llaves de Json, escribe ignoreUnknownKeys
//    2. Ponlo a true con un =
// ───────────────────────────────────────────────────────────────────
val amarilloJson = Json { }

// ───────────────────────────────────────────────────────────────────
//  🟡 4 · ESTADOS: DATOS O ERROR
//  PASOS:
//    1. Detrás de return, escribe try { y mete dentro Estado.Datos(llamada())
//    2. Cierra la llave y escribe catch (e: Exception) { }
//    3. Entre esas llaves, escribe Estado.Error( ) y, dentro del
//       paréntesis, el mensaje: e.message ?: "error desconocido"
// ───────────────────────────────────────────────────────────────────
suspend fun amarilloPedir(llamada: suspend () -> List<Fila>): Estado {
    return Estado.Datos(llamada())
}
