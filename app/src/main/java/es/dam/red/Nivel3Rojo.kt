package es.dam.red

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import retrofit2.http.GET

/* ═══════════════════════════════════════════════════════════════════
 *  🔴 NIVEL ROJO · Escríbelo tú                          (20 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Las mismas 5 cosas con una lista de comentarios. La 5 está en
 *  Nivel3RojoTest.kt (carpeta app/src/test). Ahora solo tienes PISTAS.
 *
 *  ✍️ Escribe el código a mano, letra a letra: sin copiar y pegar.
 *  Donde pone «borra esta línea», bórrala entera y escribe la tuya.
 */

// ───────────────────────────────────────────────────────────────────
//  🔴 1 · DTO
//  Esto es lo que manda el servidor (recortado):
//    { "postId": 1, "id": 1, "email": "Eliseo@gardner.biz" }
//  💡 PISTA: queremos el correo. ¿Cómo lo llama el servidor?
// ───────────────────────────────────────────────────────────────────
@Serializable
data class Comentario(
    val id: Int,
    @SerialName("correo") // ✍️ borra esta línea
    val correo: String = "",
)

// ───────────────────────────────────────────────────────────────────
//  🔴 2 · RUTA
//  La dirección completa es jsonplaceholder.typicode.com/comments
//  💡 PISTA: SERVIDOR ya tiene la primera parte.
// ───────────────────────────────────────────────────────────────────
interface ComentariosApi {
    @GET("noexiste") // ✍️ borra esta línea
    suspend fun todos(): List<Comentario>
}

// ───────────────────────────────────────────────────────────────────
//  🔴 3 · CAMPOS DE MÁS
//  💡 PISTA: hay que ignorar («ignore») las claves («keys») desconocidas
//           («unknown»).
// ───────────────────────────────────────────────────────────────────
val rojoJson = Json { } // ✍️ borra esta línea

// ───────────────────────────────────────────────────────────────────
//  🔴 4 · ESTADOS: DATOS O ERROR
//  💡 PISTA: intenta hacer la llamada y captura lo que falle.
//  💡 PISTA: si va bien, Estado.Datos; si falla, Estado.Error.
//  💡 PISTA: el mensaje del error puede ser null: usa ?:
// ───────────────────────────────────────────────────────────────────
suspend fun rojoPedir(llamada: suspend () -> List<Fila>): Estado {
    return Estado.Datos(llamada()) // ✍️ borra esta línea
}
