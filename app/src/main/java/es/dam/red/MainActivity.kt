package es.dam.red

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import retrofit2.create

/*
 * Las tres pestañas de la práctica. NO hace falta tocar este fichero.
 * Tu trabajo está en Nivel1Verde.kt, Nivel2Amarillo.kt y Nivel3Rojo.kt, y en sus pruebas.
 */
private val niveles = listOf(
    Nivel(
        "🟢 Verde", "Usuarios", "users", "name", verdeJson,
        traducir = { json, texto -> json.decodeFromString<List<Usuario>>(texto).map { Fila(it.id, it.nombre) } },
        descargar = { it.create<UsuariosApi>().todos().map { u -> Fila(u.id, u.nombre) } },
        pedir = ::verdePedir,
    ),
    Nivel(
        "🟡 Amarillo", "Artículos", "posts", "title", amarilloJson,
        traducir = { json, texto -> json.decodeFromString<List<Articulo>>(texto).map { Fila(it.id, it.titulo) } },
        descargar = { it.create<ArticulosApi>().todos().map { a -> Fila(a.id, a.titulo) } },
        pedir = ::amarilloPedir,
    ),
    Nivel(
        "🔴 Rojo", "Comentarios", "comments", "email", rojoJson,
        traducir = { json, texto -> json.decodeFromString<List<Comentario>>(texto).map { Fila(it.id, it.correo) } },
        descargar = { it.create<ComentariosApi>().todos().map { c -> Fila(c.id, c.correo) } },
        pedir = ::rojoPedir,
    ),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { MaterialTheme { AppRed() } }
    }
}

@Composable
fun AppRed() {
    var elegido by rememberSaveable { mutableIntStateOf(0) }
    Surface(Modifier.fillMaxSize()) {
        Column(Modifier.safeDrawingPadding()) {
            PrimaryTabRow(selectedTabIndex = elegido) {
                niveles.forEachIndexed { i, nivel ->
                    Tab(selected = elegido == i, onClick = { elegido = i }, text = { Text(nivel.nombre) })
                }
            }
            key(elegido) {
                Column(
                    Modifier.verticalScroll(rememberScrollState()).padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Comprobador(niveles[elegido])
                    PantallaApp(niveles[elegido])
                }
            }
        }
    }
}
