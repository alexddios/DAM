---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, hilos]
---
# 18 · Productor-consumidor
← [[00 Índice]] · Anterior: [[17 Hilos e interfaz gráfica]]

> [!tip] La idea
> Unos hilos **producen**, otros **consumen** y un gestor pone orden.
>
> 🧠 Una barra de cocina con sitio para cinco platos: el cocinero espera si está llena y el camarero si está vacía.

## Quédate con esto
- Actores: Productor, Consumidor, Recurso y **Gestor** (`Manager`)
- `add()` y `remove()` van `synchronized`
- Consumidor espera si no hay recursos; productor, si está lleno
- Se evitan las **condiciones de carrera**
- Para esperar se usan `wait()` y `notifyAll()` (ampliación)

## Teoría
Problema clásico de concurrencia: coordinar hilos que generan datos con hilos que los consumen, compartiendo un recurso limitado.

| Actor | Qué es |
|---|---|
| Productor (P) | Hilo que genera un recurso y lo inserta |
| Consumidor (C) | Hilo que extrae un recurso y lo procesa |
| Recurso (R) | La unidad de datos o tarea compartida |
| Gestor (M) | Monitor central con métodos para añadir y retirar |

El `Manager` aplica exclusión mutua (`synchronized`) en `add()` y `remove()`:
- Bloquea al consumidor si intenta `remove()` sin recursos.
- Bloquea al productor si intenta `add()` con el almacén lleno.

> [!note] Ampliación (no está en tus notas)
> `synchronized` solo deja entrar a un hilo a la vez. Para que un hilo **espere** a que haya sitio o recursos hace falta además `wait()` y `notifyAll()`.

### En la aplicación MVP
En el diagrama de tus notas, el `Model` agrupa `Producer`, `Consumer` y `Resource`; la `View` agrupa `DataPanel`, `ControlPanel` y `Viewer` (que contiene `SMP`). `Model`, `View`, `Producer` y `Consumer` tienen `run()`.

## Esquemas
### Circulación del recurso
```mermaid
flowchart LR
  n0["Productor<br/><small>add()</small>"]
  n1["Manager<br/><small>synchronized</small>"]
  n2["Consumidor<br/><small>remove()</small>"]
  n0 --> n1 --> n2
```

### La aplicación
- `Presenter`
  - `Model`
    - `Producer`, `Consumer`, `Resource`
  - `View`
    - `DataPanel`, `ControlPanel`, `Viewer` (con `SMP`)

## Código
### Manager.java (ejemplo añadido)
```java
import java.util.ArrayList;

public class Manager {
    private final ArrayList<Integer> recursos = new ArrayList<Integer>();
    private final int capacidad = 5;

    public synchronized void add(int recurso) throws InterruptedException {
        while (recursos.size() == capacidad) {
            wait();          // almacen lleno: el productor espera
        }
        recursos.add(recurso);
        notifyAll();         // avisa a los que esperan
    }

    public synchronized int remove() throws InterruptedException {
        while (recursos.isEmpty()) {
            wait();          // almacen vacio: el consumidor espera
        }
        int recurso = recursos.remove(0);
        notifyAll();
        return recurso;
    }
}
```

1. El almacén es una lista.
2. Capacidad máxima de 5.
3. `add` espera mientras está lleno; al añadir avisa.
4. `remove` espera mientras está vacío; saca el primero y avisa.

## Trampas
> [!warning] Donde se cae
> - Pensar que `synchronized` basta para que un hilo espere
> - Usar `if` en lugar de `while` al esperar con `wait()`

## Preguntas de examen
> [!question]- 1. Nombra los cuatro actores.
> Productor, consumidor, recurso y gestor.

> [!question]- 2. ¿Qué evita synchronized en add() y remove()?
> Las condiciones de carrera sobre el recurso compartido.

> [!question]- 3. ¿Cuándo se bloquea cada uno?
> El consumidor si no hay recursos; el productor si el almacén está lleno.

> [!question]- 4. ¿Qué hace notifyAll()?
> Despierta a los hilos que esperan en ese monitor para que vuelvan a comprobar la condición.
