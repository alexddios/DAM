# Productor-consumidor

Simulador del problema clásico del **productor-consumidor** en Java Swing con arquitectura **MVP**: varios hilos producen unidades de uno o varios recursos compartidos y otros las consumen. Desde la ventana se configura todo, se inicia, pausa y detiene la simulación, y se ve en tiempo real el stock de cada recurso y lo que hace cada hilo.

Práctica de la Unidad 1 (Ejercicio 2) de *Programación de Servicios y Procesos* (2º DAM). El enunciado está en [`ENUNCIADO.md`](ENUNCIADO.md).

## Qué se practica

- **Condición de carrera** y cómo evitarla con `synchronized`: se puede desactivar la sincronización para ver cómo el stock deja de cuadrar.
- Dos formas de esperar cuando no hay stock o no hay hueco: comprobando cada 50 ms con `sleep` o bloqueándose con `wait` / `notifyAll`.
- Control de stock con mínimo y máximo, recursos fijos o variables por hilo y objetivos por hilo.
- Terminar hilos con `interrupt()` y `join()`, hilos **daemon** y el **EDT** de Swing.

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
| `config` | `Config`, los enums `Estado`, `EstadoHilo` y `WaitMode`, y las «fotos» `ResourceInfo` e `HiloInfo` que viajan a la vista |
| `model` | `Resource` (el recurso compartido), `Producer`, `Consumer`, `Watcher` (avisa cuando todos terminan) y `Model` |
| `presenter` | `Presenter` |
| `view` | `View` (ventana e hilo de refresco), `ControlPanel`, `DetailPanel` y `PaintTask` |

## Documentación

La documentación completa (conceptos, UML, hilos, recorrido por clases y pruebas) está en [`Documentacion/U1 - E02 - Productor-Consumidor.md`](../Documentacion/U1%20-%20E02%20-%20Productor-Consumidor.md).

Se puede probar en el navegador en [alexddios.github.io/proyectos/productor-consumidor](https://alexddios.github.io/proyectos/productor-consumidor).
