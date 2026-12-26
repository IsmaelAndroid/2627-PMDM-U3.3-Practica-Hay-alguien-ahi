package es.dam.red

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import retrofit2.http.GET

/* ═══════════════════════════════════════════════════════════════════
 *  🟢 NIVEL VERDE · Copia, pega y mira qué cambia        (10 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Una app que pide usuarios a un servidor y no recibe nada. Hay que
 *  arreglar 5 cosas: las 4 primeras están aquí y la 5, en
 *  Nivel1VerdeTest.kt (carpeta app/src/test).
 *
 *    1. Lee qué falla y ejecuta la app para verlo.
 *    2. Copia el código de la SOLUCIÓN (sin las barras //).
 *    3. Pégalo donde te dice, ejecuta y mira el Comprobador.
 */

// ───────────────────────────────────────────────────────────────────
//  🟢 1 · DTO (la clase que copia el JSON)
//  Esto es lo que manda el servidor (recortado):
//    { "id": 1, "name": "Leanne Graham", "username": "Bret" }
//  QUÉ FALLA: buscamos el campo «nombre», y en el JSON se llama «name».
//  LA REGLA:  @SerialName lleva el nombre exacto que usa el servidor.
//
//  ✅ SOLUCIÓN · cambia la línea de @SerialName por esta:
//
//    @SerialName("name")
// ───────────────────────────────────────────────────────────────────
@Serializable
data class Usuario(
    val id: Int,
    @SerialName("nombre")
    val nombre: String = "",
)

// ───────────────────────────────────────────────────────────────────
//  🟢 2 · RUTA
//  QUÉ FALLA: pide una página que no existe. El servidor contesta 404.
//  LA REGLA:  la dirección es SERVIDOR + la ruta de @GET. La ruta no
//             empieza por / porque SERVIDOR ya termina en /
//
//  ✅ SOLUCIÓN · cambia la línea de @GET por esta:
//
//    @GET("users")
// ───────────────────────────────────────────────────────────────────
interface UsuariosApi {
    @GET("noexiste")
    suspend fun todos(): List<Usuario>
}

// ───────────────────────────────────────────────────────────────────
//  🟢 3 · CAMPOS DE MÁS
//  QUÉ FALLA: el JSON trae más campos que nuestra clase, y falla con
//             «unknown key» (campo desconocido).
//  LA REGLA:  se le dice que ignore lo que no conoce. Así la app sigue
//             funcionando si el servidor añade un campo nuevo.
//
//  ✅ SOLUCIÓN · cambia la línea por esta:
//
//    val verdeJson = Json { ignoreUnknownKeys = true }
// ───────────────────────────────────────────────────────────────────
val verdeJson = Json { }

// ───────────────────────────────────────────────────────────────────
//  🟢 4 · ESTADOS: DATOS O ERROR
//  QUÉ FALLA: si no hay red o la página no existe, la app se cierra.
//  LA REGLA:  un error de red es un estado más de la pantalla: se captura
//             y se enseña.
//
//  ✅ SOLUCIÓN · cambia la línea del return por estas:
//
//    return try {
//        Estado.Datos(llamada())
//    } catch (e: Exception) {
//        Estado.Error(e.message ?: "error desconocido")
//    }
// ───────────────────────────────────────────────────────────────────
suspend fun verdePedir(llamada: suspend () -> List<Fila>): Estado {
    return Estado.Datos(llamada())
}
