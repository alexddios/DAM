# Animaciones con hojas de sprites

Diez animaciones a la vez a partir de cuatro hojas de sprites, en Java Swing con arquitectura **MVP**. Cada animación tiene su propio hilo y avanza de frame a su ritmo; la vista repinta unas 60 veces por segundo en una rejilla de 5 × 2. Los botones **Iniciar** y **Parar** arrancan y congelan todas.

Práctica del Tema 2 de *Introducción a los videojuegos* (2º DAM).

La idea principal: **el modelo solo maneja números; las imágenes solo existen en la vista.**

## Ejecutarlo

Necesita **JDK 17** o superior (el proyecto de IntelliJ está configurado con `openjdk-26`).

- **IntelliJ IDEA**: File → Open, elegir esta carpeta y ejecutar la configuración **Animaciones**.
- **Terminal**, desde esta carpeta:
  ```bash
  javac -encoding UTF-8 -d out $(find src -name '*.java')
  java -cp out Main
  ```

Las imágenes se cargan con rutas relativas (`res/...`), así que hay que ejecutarlo **desde esta carpeta**.

## Estructura

| Paquete | Qué contiene |
|---|---|
| `assets` | `Catalogo` (id → datos de cada hoja) y `HojaInfo` (ruta, columnas, filas y pasos). Solo datos |
| `model` | `Modelo` y `SpriteAnimation`: cada animación guarda el id de su hoja, sus pasos y su frame actual, y tiene un hilo que avanza de frame |
| `presenter` | `Presenter`: crea las animaciones y le pasa a la vista un `AnimacionDTO` (hoja y frame) por animación |
| `view` | `View` (ventana, hilo de repintado y botones), `SpriteSheet` (carga y recorta cada hoja), `ViewPanel` (lienzo con doble buffer) y `ControlPanel` |
| `res` | Las hojas de sprites en PNG |

## Documentación

La documentación completa (arquitectura, diagramas, hilos, referencia de clases y posibles mejoras) está en [`Documentacion/T2 - VJ01 - Animaciones con sprites.md`](../Documentacion/T2%20-%20VJ01%20-%20Animaciones%20con%20sprites.md).

Se puede probar en el navegador en [alexddios.github.io/proyectos/animaciones](https://alexddios.github.io/proyectos/animaciones).
