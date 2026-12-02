---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, hilos]
---
# 14 · Crear hilos: start() y run()
← [[00 Índice]] · Anterior: [[13 Todo junto abrir una web]] · Siguiente: [[15 Arquitectura MVP]]

> [!tip] La idea
> **Si no hay `start()`, no hay hilo.**
>
> 🧠 `run()` es la receta; `start()` es contratar a otro cocinero para que la haga. Si llamas a `run()`, la cocinas tú.

## Quédate con esto
- Un hilo es una línea de ejecución dentro de un proceso; `main` corre en el hilo predeterminado
- Dos vías: heredar de `Thread` o implementar `Runnable` (**recomendado**)
- El trabajo va en `run()` con `@Override`
- `start()` crea el hilo; `run()` directo se ejecuta en el actual
- El hilo muere cuando termina `run()`; crearlo **cuesta** recursos

## Teoría
Un **hilo** permite que un programa haga varias tareas a la vez. Todo programa Java tiene un hilo predeterminado que ejecuta `main`.

### Dos formas de crearlo
Java **no tiene herencia múltiple**.
1. **Heredar de `Thread`:** la clase ya no puede heredar de ninguna otra.
2. **Implementar `Runnable`** (recomendado): deja libre la herencia. Obliga a implementar `run()` y el objeto se pasa al constructor de un `Thread`.

### start() frente a run()
- `run()` directo: el código se ejecuta, pero de forma secuencial en el hilo actual.
- `start()`: se crea un hilo nuevo, y es él quien invoca `run()`.

### Rendimiento y ciclo de vida
Crear hilos tiene un coste (*overhead*) de procesador y memoria. No merece la pena para tareas minúsculas, porque se tarda más en crear el hilo que en hacer la tarea. Sí para tareas de cierta duración o procesos continuos (bucles de fondo). El hilo termina solo cuando acaba `run()`.

## Esquemas
### Las dos vías
| extends Thread | implements Runnable |
|---|---|
| Gasta la única herencia | Herencia libre |
| Menos flexible | Se pasa a `new Thread(...)` |
|  | Recomendado |

### Qué pasa al llamar
| Llamada | ¿Hilo nuevo? | Quién ejecuta run() |
|---|---|---|
| `objeto.run()` | No | El hilo actual |
| `objeto.start()` | Sí | El hilo nuevo |

## Código
### Saludo.java (ejemplo añadido)
```java
public class Saludo implements Runnable {
    @Override
    public void run() {
        System.out.println("Hilo: " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        Thread hilo = new Thread(new Saludo());
        hilo.run();    // se ejecuta en main: no hay hilo nuevo
        hilo.start();  // ahora si: hilo nuevo
    }
}
```

1. La clase implementa `Runnable`.
2. `run()` contiene el trabajo del hilo; imprime en qué hilo se ejecuta.
3. Línea en blanco y comienzo de `main`.
4. El objeto se pasa al constructor de `Thread`.
5. Sin hilo nuevo: imprime `Hilo: main`.
6. Hilo nuevo: imprime `Hilo: Thread-0`.

## Trampas
> [!warning] Donde se cae
> - Llamar a `run()` creyendo que se ha creado un hilo
> - Crear miles de hilos para operaciones diminutas

## Preguntas de examen
> [!question]- 1. ¿Por qué se recomienda Runnable frente a Thread?
> Java no tiene herencia múltiple: Runnable deja la herencia libre.

> [!question]- 2. ¿Qué diferencia hay entre run() y start()?
> start() crea un hilo nuevo que ejecuta run(); run() directo no crea ninguno.

> [!question]- 3. ¿Cuándo termina un hilo?
> Cuando termina de ejecutarse su método run().

> [!question]- 4. ¿Cuándo no conviene crear un hilo?
> En tareas minúsculas: cuesta más crearlo que ejecutarlas.
