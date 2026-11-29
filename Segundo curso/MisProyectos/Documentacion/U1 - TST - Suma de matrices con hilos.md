# Unidad 1: Test - Suma de matrices con hilos (Java)

Esta práctica suma dos matrices lanzando **un hilo por cada fila** del resultado. El hilo principal espera a todos con `join()` y después escribe las matrices en la consola. Es un ejercicio corto para practicar la creación de hilos, la espera con `join()` y el reparto de trabajo sin sincronización.

En este documento se explica lo necesario para entender el ejercicio y después se recorre el programa clase por clase:

- Qué hace el programa
- Arquitectura
- Suma de matrices UML
- Suma de matrices
- Hilos aplicados
- Funcionamiento
- Recorrido por clases

## Qué hace el programa

- Define dos matrices de 3 × 3, **A** y **B** (con los mismos valores, del 1 al 9).
- Escribe A y B en la consola.
- Calcula **C = A + B** con **3 hilos**, uno por fila.
- El hilo `main` espera a que terminen los 3 y escribe C.

## Arquitectura

El programa no tiene interfaz gráfica: escribe en la consola. Son cuatro archivos en el paquete por defecto:

```
tst-matrix-threads/
└── src/
    ├── Main.java          → punto de entrada
    ├── SumaMatrices.java  → guarda las matrices, lanza los hilos y muestra el resultado
    ├── SumaFila.java      → el trabajo de un hilo: sumar una fila
    └── Matriz.java        → escribe una matriz en la consola
```

Cada clase tiene una tarea: `SumaMatrices` **organiza**, `SumaFila` **calcula** y `Matriz` **imprime**.

## Suma de matrices UML

```mermaid
---
config:
  class:
    hideEmptyMembersBox: true
---
classDiagram
    direction BT
    class Main
    class Runnable { <<interface>> }
    class SumaMatrices {
        -int[][] matrizA
        -int[][] matrizB
        -int[][] matrizC
        +sumar() int[][]
        +ejecutar()
    }
    class SumaFila {
        -int fila
        +run()
    }
    class Matriz {
        +imprimir(int[][])$
    }

    SumaMatrices ..> SumaFila
    SumaFila ..|> Runnable
    Main ..> SumaMatrices
    SumaMatrices ..> Matriz
```

|Flecha|Significado|Ejemplo|
|---|---|---|
|`<\|..`|**Implementa** una interfaz|`SumaFila` implementa `Runnable`|
|`..>`|**Usa**, pero no la guarda|`SumaMatrices` crea los `SumaFila`|

## Suma de matrices

Dos matrices se pueden sumar si tienen **las mismas filas y columnas**. Cada celda del resultado es la suma de las celdas en la misma posición:

```
c[i][j] = a[i][j] + b[i][j]
```

```
      A             B               C
| 1  2  3 |   | 1  2  3 |   |  2   4   6 |
| 4  5  6 | + | 4  5  6 | = |  8  10  12 |
| 7  8  9 |   | 7  8  9 |   | 14  16  18 |
```

Cada fila del resultado **no depende de las demás**: se pueden calcular todas a la vez y en cualquier orden. Por eso el problema se reparte bien entre hilos.

## Hilos aplicados

| Hilo | Cuántos | Qué hace |
|---|---|---|
| **main** | 1 | Imprime A y B, lanza un hilo por fila, espera a todos e imprime C. |
| **Hilo de fila** (`SumaFila.run`) | Tantos como filas (3) | Suma todas las celdas de su fila y las escribe en C. |

No se les pone nombre, así que Java los llama `Thread-0`, `Thread-1` y `Thread-2`.

### `Runnable` y `Thread`

- `SumaFila` **implementa `Runnable`**: define el trabajo, pero no es un hilo.
- `SumaMatrices` mete cada trabajo en un `new Thread(...)` y lo arranca con **`start()`**.
- Llamar a `run()` directamente ejecutaría el código en el hilo `main`, sin crear uno nuevo.

### `join()`: esperar a otro hilo

- **`t.join()`** bloquea al hilo que lo llama hasta que `t` termina.
- Además garantiza la **visibilidad**: todo lo que escribió `t` antes de terminar se ve después del `join()` (Java lo llama relación *happens-before*). Por eso `main` ve los valores de C sin `volatile` ni `synchronized`.

### ¿Por qué no hace falta sincronizar?

- **A y B** solo se leen. Leer a la vez desde varios hilos no da problemas.
- **C** se escribe, pero **cada hilo escribe en una fila distinta**. Nunca hay dos hilos tocando la misma posición, así que no hay condición de carrera.

### Primero todos los `start()`, después todos los `join()`

`sumar()` usa dos bucles separados. Si hiciera `start()` y `join()` en el mismo bucle, `main` esperaría a cada hilo antes de crear el siguiente: las filas se sumarían **una detrás de otra** y no habría nada en paralelo.

## Funcionamiento

### Los hilos en el tiempo

```
main:      imprime A y B → lanza hilo 0, 1 y 2 → join(0) join(1) join(2) ··· → imprime C
hilo i:                     suma la fila i → escribe c[i][...] → termina
```

El orden en que terminan los hilos puede cambiar en cada ejecución, pero la salida es **siempre la misma**: los hilos no escriben en la consola y C solo se imprime cuando han terminado todos.

### Salida

```
Matriz A: 
1 2 3 
4 5 6 
7 8 9 

Matriz B: 
1 2 3 
4 5 6 
7 8 9 

Matriz C: 
2 4 6 
8 10 12 
14 16 18 
```

## Recorrido por clases

Las clases se explican **de abajo hacia arriba**: cada una solo usa las que ya se han visto.

```
Matriz → SumaFila → SumaMatrices → Main
```

---

### Matriz

Una clase de utilidad con un único método para **escribir una matriz** en la consola.

```java
public class Matriz {

    public static void imprimir(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }
}
```

- **`static`**: se llama con `Matriz.imprimir(...)`, sin crear ningún objeto. La clase no guarda datos.
- **`m.length`** es el número de filas y **`m[i].length`** el número de columnas de la fila `i`.
- **`print`** escribe cada número en la misma línea; **`println()`** salta a la siguiente al acabar la fila.

---

### SumaFila

El trabajo de **un hilo**: sumar **una fila** completa.

```java
public class SumaFila implements Runnable{
    private int [][] matrizA;
    private int [][] matrizB;
    private int [][] matrizC;
    private int fila;

    public SumaFila(int[][] matrizA, int[][] matrizB, int[][] matrizC, int fila) {
        this.matrizA = matrizA;
        this.matrizB = matrizB;
        this.matrizC = matrizC;
        this.fila = fila;
    }

    @Override
    public void run() {
        for (int j = 0; j < matrizA[0].length; j++) {
            matrizC[fila][j] = matrizA[fila][j]+matrizB[fila][j];
        }
    }
}
```

- **Atributos**: las tres matrices y **la fila que le toca**. Las matrices no se copian: todos los hilos reciben una referencia a las mismas.
- **`run()`**: recorre las columnas de su fila, suma las celdas de A y B y guarda el resultado en C.
- **`matrizA[0].length`**: el número de columnas se toma de la primera fila, porque todas miden lo mismo.

---

### SumaMatrices

Guarda las matrices, **lanza los hilos**, espera a que terminen y muestra el resultado.

```java
public class SumaMatrices {
    private int[][] matrizA;
    private int[][] matrizB;
    private int[][] matrizC;

    public SumaMatrices() {
        this(new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        }, new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        });
    }

    public SumaMatrices(int[][] matrizA, int[][] matrizB) {
        this.matrizA = matrizA;
        this.matrizB = matrizB;
        this.matrizC = new int[matrizA.length][matrizA[0].length];
    }

    public int[][] sumar() throws InterruptedException {
        Thread[] hilos = new Thread[matrizA.length];

        for (int i = 0; i < hilos.length; i++) {
            hilos[i] = new Thread(new SumaFila(matrizA, matrizB, matrizC, i));
            hilos[i].start();
        }

        for (int i = 0; i < hilos.length; i++) {
            hilos[i].join();
        }

        return matrizC;
    }

    public void ejecutar() throws InterruptedException {
        System.out.println("Matriz A: ");
        Matriz.imprimir(matrizA);
        System.out.println();
        System.out.println("Matriz B: ");
        Matriz.imprimir(matrizB);

        sumar();

        System.out.println();
        System.out.println("Matriz C: ");
        Matriz.imprimir(matrizC);
    }
}
```

#### Constructores

- **Sin parámetros**: usa las dos matrices de ejemplo. Con **`this(...)`** llama al otro constructor, para no repetir código.
- **Con parámetros**: guarda A y B y crea C, llena de ceros, con el mismo tamaño que A.

#### `sumar()`

1. Crea un array con **un hueco por fila** para guardar los hilos.
2. **Primer bucle**: crea cada hilo con su `SumaFila` y lo arranca.
3. **Segundo bucle**: espera a todos con `join()`.
4. Devuelve C, ya completa.

`throws InterruptedException`: `join()` puede ser interrumpido, y el método deja que lo gestione quien lo llama.

#### `ejecutar()`

Imprime A y B, llama a `sumar()` e imprime C. No usa el valor devuelto porque ya tiene `matrizC` como atributo.

#### Tamaños de las matrices

El programa **no comprueba** que A y B tengan el mismo tamaño. Con las matrices de ejemplo no importa, pero con otras:

- Si **B tiene menos filas o columnas** que A, el hilo afectado lanza `ArrayIndexOutOfBoundsException` y termina. Los demás siguen, y C se imprime incompleta.
- Si **B es más grande**, lo que sobra se ignora.
- Si **A no tiene filas**, el constructor falla al leer `matrizA[0]`.

---

### Main

El punto de entrada.

```java
void main() throws InterruptedException {
    new SumaMatrices().ejecutar();
}
```

- Es un **`main` de instancia** sin declarar la clase (JEP 512), disponible desde **JDK 25**.
- Crea un `SumaMatrices` con las matrices de ejemplo y lo ejecuta.

#### Compilar y ejecutar

Desde IntelliJ IDEA basta con ejecutar `Main.java`. Desde la raíz del proyecto, con JDK 25 o superior:

```bash
javac -d out src/*.java
java -cp out Main
```
