# Animación de fuego (Fire Animation)

Efecto de **fuego procedural** (el clásico *fire effect* de la demoscene) en Java Swing con arquitectura **MVP**. Una matriz de temperaturas se actualiza en su propio hilo y otro hilo la convierte en imagen con una paleta de colores y la pinta con doble buffer.

Práctica de la Unidad 1 (Ejercicio 1) de 2º DAM.

## Qué se puede hacer

- **Iniciar, pausar y parar** el fuego con los botones o con el teclado: **Espacio** inicia, pausa o continúa, y **Esc** lo para.
- Cambiar en marcha las **chispas**, los **puntos fríos**, el **enfriamiento** y la **velocidad** con los deslizadores.
- Elegir entre tres **paletas** (clásica, azul y verde). El color de la interfaz cambia con ellas.
- **Modo pintar**: se para la simulación y se encienden celdas con el ratón (clic o arrastrar).

## Ejecutarlo

Necesita **JDK 25** o superior: `Main.java` usa un *main* de instancia (JEP 512).

- **IntelliJ IDEA**: File → Open, elegir esta carpeta y ejecutar `Main.java`.
- **Terminal**, desde esta carpeta:
  ```bash
  javac -encoding UTF-8 -d out $(find src -name '*.java')
  java -cp out Main
  ```

## Estructura

| Paquete | Qué contiene |
|---|---|
| `config` | `Estado` (en marcha, en pausa, parado) y `Config` (parámetros del fuego y sus límites) |
| `model` | `Model` (estado, pasos y bucle de simulación en su hilo) y `Fire` (matriz de temperaturas y algoritmo) |
| `presenter` | `Presenter`: une modelo y vista y valida la configuración |
| `view` | `View` (ventana, teclado, ratón e hilo de refresco), `panel/` (controles y datos), `estilo/` (tema oscuro y controles dibujados a medida) y `fuego/` (lienzo, render y paletas) |

## Documentación

La documentación completa (algoritmo, paletas, hilos y referencia de clases) está en [`Documentacion/U1 - E01 - Fire Animation-basic.md`](../Documentacion/U1%20-%20E01%20-%20Fire%20Animation-basic.md).

Se puede probar en el navegador en [alexddios.github.io/proyectos/fuego](https://alexddios.github.io/proyectos/fuego).
