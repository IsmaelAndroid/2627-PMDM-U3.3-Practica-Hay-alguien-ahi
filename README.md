# PMDM · 2.º DAM · Unidad 3.3 · Práctica: ¿hay alguien ahí?

**IES Rafael Alberti · Programación Multimedia y Dispositivos Móviles · RA2**

Aquí hay tres apps pequeñas que piden datos a un servidor y no reciben nada. Vas a arreglar **las mismas 5 cosas en 3 niveles**, cada vez con menos ayuda. Dura **1 hora**.

📘 **Sigue la guía: [`GUIA.pdf`](GUIA.pdf).** Teoría: <https://revilofe.github.io/section5/u03/>

| Nivel | Ficheros | Qué te da el comentario | Tiempo |
|---|---|---|---|
| 🟢 Verde | `Nivel1Verde.kt` y `Nivel1VerdeTest.kt` | La solución: copia, pega y mira qué cambia | 10 min |
| 🟡 Amarillo | `Nivel2Amarillo.kt` y `Nivel2AmarilloTest.kt` | Los pasos para hacerlo | 15 min |
| 🔴 Rojo | `Nivel3Rojo.kt` y `Nivel3RojoTest.kt` | Solo pistas: el código lo escribes tú a mano | 20 min |

- El código (conceptos 1 a 4) está en `app/src/main/java/es/dam/red/`.
- Las pruebas (concepto 5) están en `app/src/test/java/es/dam/red/`.

No hay que tocar nada más.

## Los 5 conceptos

1. **DTO**: la clase que copia el JSON, con los nombres exactos del servidor.
2. **Ruta**: qué página se pide con `@GET`.
3. **Campos de más**: la app ignora los campos que no conoce.
4. **Estados**: si algo falla, se enseña un error y la app no se cierra.
5. **Prueba unitaria**: prepara, actúa y comprueba, sin emulador.

El **Comprobador**, arriba en cada pestaña, mira los cuatro primeros. El quinto se ejecuta en Android Studio.

## Empezar

1. En esta página: **Code → Download ZIP**, y descomprímelo en una carpeta con la ruta corta (por ejemplo, `C:\PMDM`).
2. En Android Studio: **File → Open** y elige la carpeta descomprimida.
3. Espera a que termine de cargar y pulsa **Ejecutar**.

> La primera vez descarga librerías y puede tardar varios minutos. Ábrelo antes de empezar a contar la hora. El emulador necesita internet.

## Entrega

Un **PDF** en la tarea de Moodle, con la plantilla de siempre: [`ENTREGA.md`](ENTREGA.md). Nombre: `PMDM-U3.3-Apellido1-Nombre.pdf`.

Solo se valora **que la entregues**. Si algún punto no te sale, entrégala igual.
