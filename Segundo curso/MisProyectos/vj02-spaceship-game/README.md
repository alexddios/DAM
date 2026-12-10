# Videojuego de naves (en desarrollo)

Juego de naves en Java Swing con arquitectura **MVP**: la nave gira, empuja y sigue por inercia, dispara torpedos con vida limitada, y otras naves vuelan solas por la pantalla. Cada objeto tiene su propio hilo y se mueve con física **MRUA** según el tiempo real que pasa entre pasos.

Práctica de *Introducción a los videojuegos* (2º DAM). **No está terminado**: faltan las colisiones, la puntuación y el final de partida.

## Controles

| Tecla | Acción |
|---|---|
| ← / A, → / D | Girar |
| ↑ / W | Motor: sale fuego por la cola (al soltar, la nave sigue por inercia) |
| Espacio | Disparar (máximo 4 por segundo) |

## Ejecutarlo

Necesita **JDK 17** o superior (el proyecto de IntelliJ está configurado con `openjdk-26`).

- **IntelliJ IDEA**: File → Open, elegir esta carpeta y ejecutar la configuración **Videojuego**.
- **Terminal**, desde esta carpeta:
  ```bash
  javac -encoding UTF-8 -d out $(find src -name '*.java')
  java -cp out Main
  ```

Las imágenes se cargan con rutas relativas (`res/...`), así que hay que ejecutarlo **desde esta carpeta**. La ventana se abre maximizada.

## Estructura

| Paquete | Qué contiene |
|---|---|
| `assets` | `Catalogo` y `HojaInfo`: qué imágenes hay. Solo datos |
| `model` | `DinamicObject` (clase abstracta con el hilo y la física) y sus subclases `Nave`, `Torpedo` y `Meteorito`; `DatosDinamicObject` (estado físico inmutable) y `Modelo` |
| `presenter` | `Presenter` (traduce las teclas en órdenes y calcula los disparos), `Constantes` y `DinamicObjectDTO` |
| `view` | `View` (ventana, hilo de repintado y teclado), `ViewPanel` (lienzo con doble buffer que pinta cada objeto girado), `SpriteSheet` y `Sprite` |
| `res` | Las imágenes en PNG |

## Documentación

La documentación completa (estado del desarrollo, física, disparos, hilos, referencia de clases y limitaciones conocidas) está en [`Documentacion/T2 - VJ02 - Videojuego de naves.md`](../Documentacion/T2%20-%20VJ02%20-%20Videojuego%20de%20naves.md).

Se puede jugar en el navegador en [alexddios.github.io/proyectos/videojuego](https://alexddios.github.io/proyectos/videojuego).
