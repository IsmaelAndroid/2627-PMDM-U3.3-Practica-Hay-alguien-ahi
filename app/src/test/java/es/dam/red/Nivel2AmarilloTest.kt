package es.dam.red

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.fail
import org.junit.Test
import java.io.IOException

// ───────────────────────────────────────────────────────────────────
//  🟡 5 · PRUEBA UNITARIA
//  PASOS:
//    1. Borra la línea de fail y escribe assertEquals( )
//    2. Primero va lo que esperas: Estado.Error("sin red")
//    3. Detrás de una coma, lo que ha salido: estado
//    4. Pulsa el triángulo verde que hay junto a la clase.
// ───────────────────────────────────────────────────────────────────
class Nivel2AmarilloTest {

    @Test
    fun sinRedDaError() {
        // Prepara y actúa: una llamada que falla, como si no hubiera red
        val estado = runBlocking { amarilloPedir { throw IOException("sin red") } }

        // Comprueba
        fail("Falta comprobar el resultado")
    }
}
