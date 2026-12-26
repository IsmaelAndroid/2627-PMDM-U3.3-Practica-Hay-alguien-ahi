package es.dam.red

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.fail
import org.junit.Test
import java.io.IOException

// ───────────────────────────────────────────────────────────────────
//  🔴 5 · PRUEBA UNITARIA
//  Comprueba que, si no hay red, sale un Estado.Error con "sin red".
//  💡 PISTA: prepara y actúa: llama a rojoPedir con una llamada que
//           lanza IOException("sin red"), dentro de runBlocking { }
//  💡 PISTA: comprueba: primero lo que esperas y después lo que sale.
//  💡 PISTA: son dos líneas.
// ───────────────────────────────────────────────────────────────────
class Nivel3RojoTest {

    @Test
    fun sinRedDaError() {
        fail("Falta escribir la prueba") // ✍️ borra esta línea
    }
}
