# Suma de matrices con hilos

Suma dos matrices de 3 × 3 lanzando **un hilo por cada fila** del resultado. El hilo principal espera a todos con `join()` y después escribe las matrices en la consola. Es un ejercicio corto para practicar la creación de hilos, la espera con `join()` y el reparto de trabajo sin sincronización (cada hilo escribe en su propia fila).

Test de la Unidad 1 de *Programación de Servicios y Procesos* (2º DAM).

## Ejecutarlo

Necesita **JDK 25** o superior: `Main.java` usa un *main* de instancia (JEP 512).

- **IntelliJ IDEA**: File → Open, elegir esta carpeta y ejecutar `Main.java`.
- **Terminal**, desde esta carpeta:
  ```bash
  javac -d out src/*.java
  java -cp out Main
  ```

Salida del resultado:

```
Matriz C:
2 4 6
8 10 12
14 16 18
```

## Estructura

| Archivo | Qué hace |
|---|---|
| `Main.java` | Punto de entrada |
| `SumaMatrices.java` | Guarda las matrices, lanza los hilos, los espera y muestra el resultado |
| `SumaFila.java` | El trabajo de un hilo: sumar una fila |
| `Matriz.java` | Escribe una matriz en la consola |

## Documentación

La documentación completa (UML, hilos y recorrido por clases) está en [`Documentacion/U1 - TST - Suma de matrices con hilos.md`](../Documentacion/U1%20-%20TST%20-%20Suma%20de%20matrices%20con%20hilos.md).

Se puede probar en el navegador en [alexddios.github.io/proyectos/suma-matrices](https://alexddios.github.io/proyectos/suma-matrices).
