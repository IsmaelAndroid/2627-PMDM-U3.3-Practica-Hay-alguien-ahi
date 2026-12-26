package es.dam.red

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.fail
import org.junit.Test
import java.io.IOException

// ───────────────────────────────────────────────────────────────────
//  🟢 5 · PRUEBA UNITARIA
//  QUÉ FALLA: la prueba no comprueba nada; solo dice que falta.
//  LA REGLA:  toda prueba tiene tres partes: prepara, actúa y comprueba.
//             Se ejecuta en el ordenador, sin emulador ni internet.
//
//  ✅ SOLUCIÓN · cambia la línea de fail por esta:
//
//    assertEquals(Estado.Error("sin red"), estado)
//
//  Para ejecutarla, pulsa el triángulo verde que hay junto a la clase.
//  Necesita que tengas hecho el 4.
// ───────────────────────────────────────────────────────────────────
class Nivel1VerdeTest {

    @Test
    fun sinRedDaError() {
        // Prepara y actúa: una llamada que falla, como si no hubiera red
        val estado = runBlocking { verdePedir { throw IOException("sin red") } }

        // Comprueba
        fail("Falta comprobar el resultado")
    }
}
