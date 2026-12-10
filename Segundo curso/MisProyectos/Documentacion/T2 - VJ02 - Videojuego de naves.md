# Tema 2: Videojuego de naves (Java Swing + MVP) — en desarrollo

Juego de naves en dos dimensiones: el jugador **gira** y **empuja** su nave con el teclado, la nave sigue moviéndose por **inercia** cuando se suelta el motor y puede **disparar torpedos**. Por la pantalla vuelan otras naves solas (los «meteoritos»). Todo lo que se mueve da la vuelta al llegar a un borde y aparece por el contrario.

Cada objeto del juego tiene **su propio hilo** y se mueve con física **MRUA**: cada paso mide el tiempo real que ha pasado (`dt`), así que las velocidades van en píxeles por segundo y no dependen de lo rápido que gire el hilo. Está estructurado con el patrón **Modelo–Vista–Presentador (MVP)**, con la misma idea que las [animaciones con sprites](T2%20-%20VJ01%20-%20Animaciones%20con%20sprites.md), de las que reutiliza el catálogo y la carga de imágenes: **el modelo solo maneja números; las imágenes solo existen en la vista.**

> **El juego no está terminado.** Este documento describe el estado del 10 de diciembre de 2026 (rama `disparos` del repositorio DAM). Lo que falta está en [Estado del desarrollo](#estado-del-desarrollo).

---

## Índice

1. [Estado del desarrollo](#estado-del-desarrollo)
2. [Requisitos y ejecución](#requisitos-y-ejecución)
3. [Controles](#controles)
4. [Estructura del proyecto](#estructura-del-proyecto)
5. [Arquitectura MVP](#arquitectura-mvp)
6. [Los objetos del juego](#los-objetos-del-juego)
7. [Flujo de arranque](#flujo-de-arranque)
8. [La física](#la-física)
9. [Los disparos](#los-disparos)
10. [El teclado](#el-teclado)
11. [Cómo se pinta](#cómo-se-pinta)
12. [Hilos y sincronización](#hilos-y-sincronización)
13. [Referencia de clases](#referencia-de-clases)
14. [Parámetros](#parámetros)
15. [Limitaciones conocidas](#limitaciones-conocidas)

---

## Estado del desarrollo

| Hecho | Pendiente |
|-------|-----------|
| Giro, empuje e inercia con MRUA | Colisiones entre la nave, los torpedos y los meteoritos |
| Mundo del tamaño de la pantalla; los objetos dan la vuelta por los bordes | Puntuación y vidas |
| Constantes de la nave en una clase aparte (`Constantes`) | Final de partida y reinicio |
| Torpedos con vida limitada y cadencia mínima entre disparos | Sonido y más tipos de enemigos |
| Clase abstracta `DinamicObject` con `Nave`, `Torpedo` y `Meteorito` | Usar la imagen del planeta (ya está en el catálogo) |
| Fuego en la cola de la nave mientras acelera | |

**En curso:** decidir qué hace un torpedo al llegar al borde. Ahora da la vuelta como todo lo demás, porque el salto al lado contrario está en `integrar()`, que es de la clase base. La idea es añadir un método gancho en `DinamicObject`, con el mismo patrón que `getEmpuje()`, `getGiro()` y `haExpirado()`, para que `Torpedo` pueda desaparecer en lugar de dar la vuelta.

Historial de la rama, del más antiguo al más reciente:

| Commit | Cambio |
|--------|--------|
| `433a1fb` | Separa Animaciones y Videojuego, y añade naves que vuelan solas |
| `37ed522` | Mundo del tamaño de la pantalla y naves que vuelven por el otro lado |
| `438894e` | Constantes de la nave en una clase aparte |
| `c30d2c2` | Disparos de torpedos con vida limitada y sin botones |
| `7f20cdc` | Cadencia mínima entre disparos |
| `8f8fbd2` | `DinamicObject` abstracta con `Nave`, `Torpedo` y `Meteorito` |

---

## Requisitos y ejecución

- **JDK 17** o superior: usa `record` y `switch` con flechas. Está probado con JDK 21; el proyecto de IntelliJ está configurado con `openjdk-26`.
- Solo usa la librería estándar (`javax.swing`, `java.awt`, `javax.imageio`).

Desde IntelliJ IDEA: **File → Open**, elegir la carpeta `vj02-spaceship-game` y ejecutar la configuración **Videojuego**. Si pide un SDK, se elige en **File → Project Structure → Project → SDK**.

Desde la terminal, **dentro de la carpeta del proyecto**:

```bash
cd vj02-spaceship-game
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out Main
```

Las imágenes se cargan con rutas relativas (`res/...`), así que el programa tiene que ejecutarse **desde la carpeta del proyecto**. La configuración de IntelliJ ya usa esa carpeta como directorio de trabajo.

Se abre una ventana **maximizada** titulada **"Videojuego"**. Al cerrarla termina el programa.

---

## Controles

| Tecla | Qué hace |
|-------|----------|
| **←** o **A** | Gira la nave a la izquierda mientras se mantiene pulsada (180 °/s). |
| **→** o **D** | Gira la nave a la derecha mientras se mantiene pulsada. |
| **↑** o **W** | Enciende el motor: la nave acelera hacia donde mira (200 px/s²). Mientras está encendido sale fuego por la cola. Al soltar, el motor se apaga pero la nave **no frena**: sigue con la velocidad que llevaba. |
| **Espacio** | Dispara un torpedo hacia donde mira la nave. Como máximo 4 por segundo. Si se mantiene pulsada, la repetición de teclas del sistema dispara en ráfaga. |

Si se pulsan las dos flechas de giro a la vez, manda la última. Al soltarla, la nave vuelve a girar hacia la que sigue pulsada (ver [El teclado](#el-teclado)).

La nave del jugador empieza **arriba a la izquierda**, parada y mirando hacia abajo. Las otras tres naves empiezan en posiciones fijas, cada una con su velocidad, y no giran.

---

## Estructura del proyecto

```
vj02-spaceship-game/
├── Videojuego.iml              Módulo de IntelliJ
├── .idea/                      Proyecto de IntelliJ y configuración de ejecución «Videojuego»
├── res/                        Imágenes en PNG (una por objeto)
└── src/
    ├── Main.java               Crea el Catalogo, mide la pantalla y crea Modelo, View y Presenter
    ├── assets/                 Descripción de las imágenes: solo datos (igual que en Animaciones)
    │   ├── Catalogo.java       Mapa id → HojaInfo
    │   └── HojaInfo.java       record (ruta, columnas, filas, pasos)
    ├── model/                  Solo estado y números
    │   ├── IModel.java         Interfaz del modelo
    │   ├── Modelo.java         La nave, la lista de meteoritos y la de torpedos
    │   ├── DinamicObject.java  Clase abstracta: hilo propio y física (MRUA, giro, bordes)
    │   ├── Nave.java           La nave del jugador: empuje y giro que manda el teclado
    │   ├── Torpedo.java        Vive unos segundos y desaparece
    │   ├── Meteorito.java      Vuela solo por inercia
    │   └── DatosDinamicObject.java  record con el estado físico en un instante
    ├── presenter/
    │   ├── IPresenter.java     Interfaz del presentador
    │   ├── Presenter.java      Crea los objetos, traduce las teclas en órdenes y calcula los disparos
    │   ├── Constantes.java     Valores de la nave y del torpedo, en un solo sitio
    │   └── DinamicObjectDTO.java  record (idImagen, x, y, angle, size): lo que viaja a la vista
    └── view/                   Todo lo visual
        ├── IView.java          Interfaz de la vista
        ├── View.java           Ventana, hilo de repintado y teclado (KeyListener)
        ├── SpriteSheet.java    Carga un PNG y lo recorta (igual que en Animaciones)
        ├── Sprite.java         record: imagen ya cargada + dónde y cómo pintarla
        ├── Llama.java          Fuego del motor: frames dibujados al arrancar, sin archivo
        └── ViewPanel.java      Canvas con doble buffer: pinta cada Sprite girado
```

Las imágenes que registra `Main` (todas de un solo frame: rejilla 1 × 1):

| Id | Archivo | Tamaño original | Se pinta a | Lo usa |
|----|---------|-----------------|------------|--------|
| `Nave` | `res/Spaceship.png` | 193 × 193 | 50 × 50 | La nave del jugador |
| `Nave 1` | `res/spaceship-03.png` | 99 × 99 | 50 × 50 | Meteorito 1 |
| `Nave 2` | `res/spaceship-07.png` | 169 × 200 | 50 × 50 | Meteorito 2 |
| `Nave 3` | `res/spaceship-12.png` | 336 × 181 | 50 × 50 | Meteorito 3 |
| `Torpedo` | `res/Torpedo.png` | 100 × 100 | 20 × 20 | Los torpedos |
| `Planeta` | `res/Planet.png` | 200 × 200 | — | Todavía nadie |

---

## Arquitectura MVP

```mermaid
---
config:
  class:
    hideEmptyMembersBox: true
---
classDiagram
    direction BT
    class IModel {
        <<interface>>
        +crearNave(vx, vy, angle, size)
        +getNave() Nave
        +crearMeteorito(id, x, y, vx, vy)
        +getMeteoritos() List~DinamicObject~
        +crearTorpedo(id, x, y, vx, vy, angle, size, vida)
        +getTorpedos() List~DinamicObject~
    }
    class IPresenter {
        <<interface>>
        +start()
        +getNave() DinamicObjectDTO
        +getMeteoritos() List~DinamicObjectDTO~
        +getTorpedos() List~DinamicObjectDTO~
        +girarIzquierda()
        +girarDerecha()
        +dejarGirar()
        +encenderMotor()
        +apagarMotor()
        +disparar()
    }
    class IView {
        <<interface>>
        +setPresenter(IPresenter)
        +start()
    }
    class DinamicObject {
        <<abstract>>
        #getEmpuje() double
        #getGiro() double
        +haExpirado() boolean
    }

    IModel <|.. Modelo
    IPresenter <|.. Presenter
    IView <|.. View
    Runnable <|.. DinamicObject
    DinamicObject <|-- Nave
    DinamicObject <|-- Torpedo
    DinamicObject <|-- Meteorito
    DinamicObject --> DatosDinamicObject
    Modelo o-- DinamicObject
    Presenter --> IModel
    Presenter --> IView
    Presenter ..> Constantes
    Presenter ..> DinamicObjectDTO
    View --> IPresenter
    Runnable <|.. View
    KeyListener <|.. View
    View --> Catalogo
    Catalogo o-- HojaInfo
    View *-- SpriteSheet
    View *-- ViewPanel
    ViewPanel ..> Sprite
    Canvas <|-- ViewPanel
```

| Capa | Responsabilidad |
|------|-----------------|
| **Modelo** (`model`) | Guarda la nave, los meteoritos y los torpedos. De cada uno sabe su posición, velocidad, aceleración, ángulo, tamaño y el **id** de su imagen. Cada objeto se mueve solo, en su hilo. No sabe nada de imágenes, de teclas ni de Swing. |
| **Presentador** (`presenter`) | Crea los objetos y los pone en marcha. Traduce las teclas en órdenes para la nave (girar, empujar) y calcula de dónde sale cada torpedo y con qué velocidad. En cada repintado convierte cada objeto en un `DinamicObjectDTO` para la vista. |
| **Vista** (`view`) | Carga las imágenes del `Catalogo`, monta la ventana, escucha el teclado y tiene su propio hilo de repintado. Con cada DTO busca la imagen por su id y la pinta girada y escalada. No sabe nada del modelo. |
| **Assets** (`assets`) | `Catalogo` y `HojaInfo` describen las imágenes. Aquí solo los usa la vista: el modelo no necesita los pasos porque nada está animado. |

`Main` crea todas las piezas y se las inyecta. El **tamaño del mundo** se calcula una sola vez en `Main` (el de la pantalla) y se pasa al modelo y a la vista, para que el borde donde los objetos dan la vuelta coincida con el borde del lienzo.

---

## Los objetos del juego

Todo lo que se mueve es un `DinamicObject`, una clase **abstracta** con el hilo y la física. Las subclases solo cambian lo que las hace distintas, sobrescribiendo **métodos gancho** que la base llama en cada paso y que por defecto no hacen nada:

| Método gancho | Por defecto (base) | `Nave` | `Torpedo` | `Meteorito` |
|---------------|--------------------|--------|-----------|-------------|
| `getEmpuje()` | 0: sin motor | El empuje que pide el jugador | — | — |
| `getGiro()` | 0: no gira | El giro que pide el jugador | — | — |
| `haExpirado()` | `false`: vive siempre | — | `true` al pasar su vida (2,5 s) | — |

`Meteorito` no sobrescribe nada: vuela por inercia con la velocidad con la que se crea. `Torpedo` tampoco tiene motor ni giro: sale con una velocidad y la mantiene hasta que muere.

El estado físico de cada objeto es un `DatosDinamicObject`, un `record` **inmutable**:

```java
record DatosDinamicObject(long timeStamp,
                          double posX, double posY,
                          double speedX, double speedY,
                          double accX, double accY,
                          double angle)
```

Cada paso no modifica los datos: crea un `DatosDinamicObject` nuevo y lo guarda en un campo `volatile`. Así, quien lea los datos desde otro hilo siempre ve un estado completo, nunca uno a medio actualizar. Es la misma idea que `PhysicsValuesDTO` en MVCGameEngine.

---

## Flujo de arranque

```mermaid
sequenceDiagram
    participant Main
    participant M as Modelo
    participant V as View
    participant P as Presenter

    Main->>Main: registrar 6 imágenes en el Catalogo
    Main->>Main: ancho = pantalla, alto = pantalla − 58
    Main->>M: new Modelo(ancho, alto)
    Main->>V: new View(catalogo, ancho, alto)  (carga las imágenes)
    Main->>P: new Presenter(model, view)
    Main->>P: start()
    P->>V: setPresenter(this)  (KeyListener en el lienzo)
    P->>M: crearNave(0, 0, 90°, 50)
    P->>M: crearMeteorito(...) ×3
    P->>V: start()  (ventana maximizada, foco y hilo "videojuego-view")
    P->>P: play(): start() de la nave y de los meteoritos
```

1. `Main` (dentro de `SwingUtilities.invokeLater`) registra las seis imágenes y mide la pantalla. Al alto le resta `MARGEN = 58` píxeles: los que ocupan la barra de título y la barra de tareas.
2. Crea el `Modelo` con el tamaño del mundo y la `View` con el catálogo y el mismo tamaño, y después el `Presenter`.
3. `Presenter.start()`:
   - `view.setPresenter(this)`: la vista guarda el presentador y registra su `KeyListener` en el lienzo.
   - Crea la nave del jugador y los tres meteoritos.
   - `view.start()`: muestra la ventana maximizada, le da el foco al lienzo (para recibir las teclas) y arranca el hilo de repintado.
   - `play()`: arranca el hilo de la nave y el de cada meteorito.

Los torpedos no se crean aquí: nacen al disparar y arrancan solos.

---

## La física

Cada `DinamicObject` repite en su hilo, cada 16 ms, `datos = integrar(datos)`. `integrar()` calcula un paso con **MRUA** (movimiento rectilíneo uniformemente acelerado), como `BasicPhysicsEngine` de MVCGameEngine:

```
dt     = segundos desde el paso anterior (como mucho 0,5)

accX   = empuje · cos(ángulo)
accY   = empuje · sin(ángulo)

vx1    = vx0 + accX · dt
vy1    = vy0 + accY · dt

x1     = x0 + (vx0 + vx1) / 2 · dt        (velocidad media del paso)
y1     = y0 + (vy0 + vy1) / 2 · dt

ángulo1 = ángulo0 + giro · dt
```

- **`dt` real.** Se mide con `System.nanoTime()`. Si el hilo se retrasa, el paso siguiente es más largo y el objeto recorre más distancia: la velocidad en pantalla no depende de lo rápido que gire el hilo. Si pasan más de 0,5 s (por ejemplo, porque el sistema se ha parado un momento), se recorta a 0,5 para que el objeto no dé un salto enorme.
- **Ángulos.** En grados: 0 mira a la derecha y crecen en el sentido de las agujas del reloj, porque en la pantalla la `y` crece hacia abajo. Por eso 90 mira hacia abajo.
- **Inercia.** Sin empuje, `acc = 0` y la velocidad no cambia: el objeto sigue en línea recta. No hay rozamiento ni velocidad máxima.
- **Velocidad media.** Usar `(v0 + v1) / 2` en lugar de `v0` hace el cálculo exacto cuando la aceleración es constante durante el paso.
- **Bordes.** Si la nueva `x` se sale por la derecha pasa a 0, y si se sale por la izquierda pasa al ancho del mundo (igual con la `y`). Se mira la esquina de arriba a la izquierda del objeto.
- **Empuje y giro se leen una sola vez por paso.** `getEmpuje()` y `getGiro()` se guardan en variables locales al empezar el paso, porque la `Nave` los cambia desde otro hilo: así `accX` y `accY` usan siempre el mismo valor.
- **Reanudar.** `start()` pone el `timeStamp` a la hora actual, para que el primer paso tras una pausa no cuente todo el tiempo que estuvo parado.

---

## Los disparos

Al pulsar Espacio, `Presenter.disparar()`:

1. **Cadencia.** Si no han pasado 0,25 s (`CADENCIA_DISPARO`) desde el último disparo, no hace nada. El último disparo empieza «hace 10 segundos», para que el primero salga siempre.
2. **Velocidad.** La del disparo (300 px/s) en la dirección de la nave, **más la velocidad de la nave**. Si la nave va rápido hacia delante, el torpedo va todavía más rápido.

   ```
   vx = 300 · cos(ángulo) + vxNave
   vy = 300 · sin(ángulo) + vyNave
   ```

3. **Punto de salida.** A 50 píxeles (`DISTANCIA_DISPARO`) del centro de la nave, hacia donde apunta, para que no aparezca encima de ella. Como los objetos se colocan por su esquina de arriba a la izquierda, se resta la mitad del tamaño del torpedo:

   ```
   centro = (xNave + 25, yNave + 25)
   salida = centro + 50 · (cos(ángulo), sin(ángulo))
   torpedo en (salida.x − 10, salida.y − 10), de 20 × 20
   ```

4. Llama a `model.crearTorpedo(...)`, que crea el `Torpedo`, **lo arranca y después lo añade** a la lista. En ese orden, cuando entra en la lista ya está vivo y `getTorpedos()` no lo quita por error.

Cada torpedo vive 2,5 s (`VIDA_TORPEDO`). Su `haExpirado()` compara el tiempo desde que se creó con su vida; `run()` lo comprueba después de cada paso y, cuando devuelve `true`, sale del bucle y el hilo termina. `Modelo.getTorpedos()` quita de la lista los que ya no están vivos cada vez que la vista la pide.

Con estos valores puede haber como mucho unos 10 torpedos a la vez (2,5 s de vida ÷ 0,25 s de cadencia).

---

## El teclado

La `View` implementa `KeyListener` y lo registra en el lienzo, que es quien tiene el foco. Se usan `keyPressed` y `keyReleased`; `keyTyped` no sirve, porque las flechas no generan «tecla escrita».

| Evento | Qué llama |
|--------|-----------|
| Pulsar ← / A | `izquierdaPulsada = true` y `presenter.girarIzquierda()` (giro −180 °/s) |
| Pulsar → / D | `derechaPulsada = true` y `presenter.girarDerecha()` (giro +180 °/s) |
| Soltar ← / A | Si → sigue pulsada, `girarDerecha()`; si no, `dejarGirar()` |
| Soltar → / D | Si ← sigue pulsada, `girarIzquierda()`; si no, `dejarGirar()` |
| Pulsar ↑ / W | `presenter.encenderMotor()` (empuje 200 px/s²) |
| Soltar ↑ / W | `presenter.apagarMotor()` (empuje 0) |
| Pulsar Espacio | `presenter.disparar()` |

Los dos `boolean` (`izquierdaPulsada`, `derechaPulsada`) hacen falta para el caso de mantener las dos flechas: sin ellos, al soltar una la nave dejaría de girar aunque la otra siguiera pulsada.

El presentador no guarda el giro ni el empuje: se los pasa a la nave con `girar(gradosPorSegundo)` y `empujar(empuje)`, que solo guardan la orden en un campo `volatile`. El hilo de la nave la aplica en su siguiente paso.

---

## Cómo se pinta

Cada 16 ms, el hilo `videojuego-view`:

1. Pide al presentador los DTO de los torpedos, de los meteoritos y de la nave, **en ese orden**: lo último que se pinta queda encima, así que la nave siempre se ve por encima de todo.
2. Con cada DTO crea un `Sprite`: busca la imagen por su id (`hojas.get(idImagen).getFrame(0)`) y le añade la posición, el ángulo y el tamaño.
3. Le pasa la lista de `Sprite` al `ViewPanel`, que pide un repintado.

`ViewPanel.paint()` pinta con **doble buffer**, igual que en las animaciones: fondo negro, todos los sprites en una imagen en memoria y volcado a la pantalla de una vez. Para cada sprite:

```java
AffineTransform original = g2.getTransform();          // guarda cómo estaba el pincel
g2.rotate(Math.toRadians(angulo), x + size / 2.0, y + size / 2.0);   // gira alrededor del centro
g2.drawImage(imagen, x, y, size, size, null);          // pinta escalado a size × size
g2.setTransform(original);                             // lo deja como estaba
```

Se gira **el pincel**, no la imagen: todo lo que se dibuje después sale girado, por eso hay que guardar la transformación antes y restaurarla después de cada sprite.

---

## Hilos y sincronización

| Hilo | Dónde se crea | Qué hace | Cuántos |
|------|---------------|----------|---------|
| **`dinamic-object`** | `DinamicObject.start()` | `datos = integrar(datos)`, comprueba `haExpirado()` y duerme 16 ms | 1 por objeto: la nave, 3 meteoritos y hasta unos 10 torpedos |
| **`videojuego-view`** | `View.start()` | Pide los DTO, crea los `Sprite` y se los pasa al lienzo. Duerme 16 ms | 1 |
| **EDT** (Swing) | Swing | Ejecuta `Main`, el teclado (`keyPressed`, `keyReleased`) y `ViewPanel.paint()` | 1 |

`videojuego-view` es **daemon**. Los hilos de los objetos no lo son, pero la ventana usa `EXIT_ON_CLOSE`, que termina la JVM con todos sus hilos al cerrarla.

Cómo se evita que un hilo lea datos a medio escribir:

- **`DatosDinamicObject` inmutable + referencia `volatile`**
  - Solo el hilo del objeto escribe `datos`, y siempre con un objeto nuevo y completo. Los demás hilos leen la referencia y ven un estado entero, nunca posiciones de un paso y velocidades de otro.
- **`volatile` en `Nave.giro` y `Nave.empuje`**
  - Los escribe el EDT (al pulsar una tecla) y los lee el hilo de la nave. Van aparte de `datos` para que solo un hilo escriba `datos`: si el EDT también lo escribiera, una orden se podría perder al pisarla el siguiente paso.
- **`volatile` en `DinamicObject.running`**
  - Lo cambian `stop()` o el propio hilo al expirar, y lo leen `run()` y `estaVivo()` desde otros hilos.
- **`CopyOnWriteArrayList` para los torpedos**
  - Se añaden desde el EDT (al disparar) mientras `videojuego-view` recorre la lista 60 veces por segundo. Con un `ArrayList` saltaría `ConcurrentModificationException`.
  - En una `CopyOnWriteArrayList`, el `for` recorre una copia: por eso `getTorpedos()` puede quitar los muertos mientras la recorre.
- **Los meteoritos no cambian en marcha**
  - Su lista es un `ArrayList` normal, pero se crean todos en `Presenter.start()` antes de arrancar la vista, y después no se añade ninguno.
- **`volatile` en `ViewPanel.sprites`**
  - `setSprites()` lo escribe `videojuego-view` y `paint()` lo lee el EDT, que copia la referencia a una variable local al empezar.
- **`Presenter.ultimoDisparo` sin `volatile`**
  - Solo lo usa el EDT (desde `disparar()`), así que no lo comparte con ningún otro hilo.

---

## Referencia de clases

### `Main`
Punto de entrada. Dentro de `SwingUtilities.invokeLater`: registra las seis imágenes en el `Catalogo`, calcula el tamaño del mundo (pantalla menos `MARGEN = 58` de alto), crea `Modelo(ancho, alto)`, `View(catalogo, ancho, alto)` y `Presenter(model, view)`, y llama a `presenter.start()`.

### Paquete `assets`
`Catalogo` y `HojaInfo` son idénticos a los de las [animaciones con sprites](T2%20-%20VJ01%20-%20Animaciones%20con%20sprites.md#paquete-assets).

### Paquete `model`

#### `IModel`
| Método | Descripción |
|--------|-------------|
| `void crearNave(vx, vy, angle, size)` | Crea la nave del jugador en (0, 0). Empieza sin empuje y sin girar. |
| `Nave getNave()` | La nave del jugador (`null` si aún no se ha creado). |
| `void crearMeteorito(id, x, y, vx, vy)` | Crea un objeto que vuela solo y lo añade a la lista. |
| `List<DinamicObject> getMeteoritos()` | Los meteoritos, en orden de creación. |
| `void crearTorpedo(id, x, y, vx, vy, angle, size, vida)` | Crea un torpedo, lo arranca y lo añade a la lista. |
| `List<DinamicObject> getTorpedos()` | Los torpedos en vuelo (antes quita los que han muerto). |

#### `Modelo` (implementa `IModel`)
- Recibe el tamaño del mundo en el constructor y se lo pasa a cada objeto que crea.
- `crearNave()` crea una `Nave` con la imagen `"Nave"` en (0, 0).
- `crearMeteorito()` crea un `Meteorito` con ángulo 90 y tamaño 50 (fijos aquí).
- `torpedos` es una `CopyOnWriteArrayList`; `meteoritos`, un `ArrayList`.

#### `DinamicObject` (abstracta, implementa `Runnable`)
| Miembro | Descripción |
|---------|-------------|
| `MS` = 16 | Milisegundos entre pasos (≈ 60 por segundo). |
| `DT_MAX` = 0,5 | Máximo `dt` de un paso, en segundos. |
| `NANOS_POR_SEGUNDO` | 1 000 000 000. `protected`: lo usa `Torpedo`. |
| `idImagen`, `size` | Id de su imagen en el catálogo y lado del cuadrado que ocupa. |
| `datos` (`volatile`) | Su estado físico (`DatosDinamicObject`). |
| `running` (`volatile`) | `true` mientras su hilo está en marcha. |
| `anchoMundo`, `altoMundo` | Dónde da la vuelta. `private`. |
| `start()` | Si no está en marcha, reinicia el reloj y lanza el hilo `dinamic-object`. |
| `stop()` | `running = false`. El objeto se queda donde está. |
| `run()` | Mientras `running`: `integrar()`, comprobar `haExpirado()` y dormir `MS`. |
| `integrar(d)` (privado) | Un paso de física (ver [La física](#la-física)). Devuelve datos nuevos. |
| `getX()`, `getY()`, `getAngle()`, `getSpeedX()`, `getSpeedY()`, `getSize()`, `getIdImagen()` | Getters. |
| `estaVivo()` | `true` mientras su hilo está en marcha. |
| `getEmpuje()`, `getGiro()` (`protected`) | Ganchos: 0 por defecto. |
| `haExpirado()` | Gancho: `false` por defecto. |

#### `Nave` (extiende `DinamicObject`)
- `girar(gradosPorSegundo)` y `empujar(empuje)` guardan la orden en los campos `volatile` `giro` y `empuje`. Se llaman desde el EDT.
- Sobrescribe `getEmpuje()` y `getGiro()` para devolverlos.

#### `Torpedo` (extiende `DinamicObject`)
- Guarda su `vida` en segundos (0 = no expira) y la hora a la que se creó (`inicio`).
- Sobrescribe `haExpirado()`: `true` cuando han pasado `vida` segundos desde `inicio`.

#### `Meteorito` (extiende `DinamicObject`)
Solo tiene constructor: usa los valores por defecto de la base.

#### `DatosDinamicObject`
`record` con `timeStamp`, `posX`, `posY`, `speedX`, `speedY`, `accX`, `accY` y `angle`. Ver [Los objetos del juego](#los-objetos-del-juego).

### Paquete `presenter`

#### `IPresenter`
| Método | Descripción |
|--------|-------------|
| `void start()` | Crea los objetos, muestra la ventana y los pone en marcha. |
| `DinamicObjectDTO getNave()` | Imagen, posición, ángulo y tamaño de la nave. |
| `List<DinamicObjectDTO> getMeteoritos()`, `getTorpedos()` | Lo mismo para cada meteorito y cada torpedo. |
| `girarIzquierda()`, `girarDerecha()`, `dejarGirar()` | Órdenes de giro (←, →, al soltar). |
| `encenderMotor()`, `apagarMotor()` | Órdenes del motor (↑ pulsada y soltada). |
| `boolean motorEncendido()` | Si el motor está encendido; la vista lo pide en cada repintado para pintar el fuego de la cola. |
| `void disparar()` | Tecla Espacio. |

#### `Presenter` (implementa `IPresenter`)
- Recibe el modelo y la vista en el constructor: no los crea.
- `start()`: `view.setPresenter(this)` → `crearNave(...)` → tres `crearMeteorito(...)` → `view.start()` → `play()`.
- `play()` (privado): arranca la nave y los meteoritos.
- Las órdenes de giro y motor llaman a `girar()` y `empujar()` de la nave con los valores de `Constantes`.
- `motorEncendido()` pregunta a la nave (`Nave.motorEncendido()`, que es `empuje > 0`).

### Fuego de la cola

El modelo solo sabe si el motor está encendido; cómo se ve es cosa de la vista. `Llama` dibuja al arrancar 6 frames de 64 × 64 con `Graphics2D` (tres gotas tumbadas: naranja, amarilla y casi blanca) con la base en el borde derecho, y cada frame tiene la llama de un largo distinto. En cada vuelta de su hilo, si `presenter.motorEncendido()` es `true`, `View` añade un `Sprite` con la llama **antes** que el de la nave, para que la nave tape su base:

- tamaño: el de la nave;
- centro: a 0,7 tamaños de nave por detrás del centro de la nave, en sentido contrario al ángulo (`centro − 0,7 · size · (cos, sin)`);
- ángulo: el de la nave, así `ViewPanel` la gira con ella y sale siempre por la cola;
- frame: cambia cada 3 vueltas del hilo (unos 50 ms), y al alternar largos parece que tiembla.
- `disparar()`: ver [Los disparos](#los-disparos).
- `getNave()`, `getMeteoritos()` y `getTorpedos()` convierten los objetos del modelo en `DinamicObjectDTO` (la posición se pasa a `int`).

#### `Constantes`
Clase `final` con constructor privado que reúne los valores de la nave y del torpedo (ver [Parámetros](#parámetros)).

#### `DinamicObjectDTO`
`record DinamicObjectDTO(String idImagen, int x, int y, double angle, int size)`: lo que la vista necesita para pintar un objeto.

### Paquete `view`

#### `IView`
| Método | Descripción |
|--------|-------------|
| `void setPresenter(IPresenter)` | Inyecta el presentador. |
| `void start()` | Muestra la ventana y arranca el hilo de repintado. |

#### `View` (implementa `IView`, `Runnable`, `KeyListener`)
- El constructor recibe el `Catalogo` y el tamaño del mundo, crea una `SpriteSheet` por id y un `JFrame` ("Videojuego", `EXIT_ON_CLOSE`) con el `ViewPanel` del tamaño del mundo.
- `setPresenter()` guarda el presentador y registra la vista como `KeyListener` del lienzo.
- `start()`: `pack()`, ventana maximizada, `setVisible(true)`, foco al lienzo y lanza el hilo daemon `videojuego-view`.
- `run()`: torpedos → meteoritos → nave, cada uno convertido en `Sprite` con `crearSprite(dto)`; se los pasa al lienzo y duerme `FRAME_MS = 16` ms.
- `keyPressed()` y `keyReleased()`: ver [El teclado](#el-teclado).

#### `SpriteSheet`
Idéntica a la de las [animaciones con sprites](T2%20-%20VJ01%20-%20Animaciones%20con%20sprites.md#spritesheet). Aquí todas las imágenes tienen un solo frame, así que siempre se pide `getFrame(0)`.

#### `Sprite`
`record Sprite(BufferedImage imagen, int dinamicObjectX, int dinamicObjectY, double dinamicObjectAngulo, int dinamicObjectSize)`. Es de la vista porque lleva la imagen ya cargada.

#### `ViewPanel` (extiende `Canvas`)
- `setSprites(List<Sprite>)` guarda la lista (campo `volatile`) y llama a `repaint()`.
- `paint(Graphics)`: doble buffer, fondo negro y cada sprite girado alrededor de su centro (ver [Cómo se pinta](#cómo-se-pinta)).
- `update(Graphics)` llama directamente a `paint()` para evitar el parpadeo.

---

## Parámetros

En `Constantes` (se cambian desde un solo sitio):

| Constante | Valor | Qué es |
|-----------|-------|--------|
| `VX`, `VY` | 0, 0 | Velocidad inicial de la nave, en px/s. |
| `ANGULO` | 90 | Ángulo inicial de la nave, en grados (mirando hacia abajo). |
| `THRUST` | 200 | Empuje del motor, en px/s². |
| `GIRO` | 180 | Velocidad de giro, en °/s (una vuelta entera en 2 s). |
| `SIZE` | 50 | Lado de la nave en pantalla, en px. |
| `SIZE_TORPEDO` | 20 | Lado del torpedo en pantalla, en px. |
| `VELOCIDAD_DISPARO` | 300 | Velocidad del torpedo respecto a la nave, en px/s. |
| `DISTANCIA_DISPARO` | 50 (`SIZE`) | Distancia del centro de la nave a la que nace el torpedo, en px. |
| `VIDA_TORPEDO` | 2,5 | Segundos que vive un torpedo. |
| `CADENCIA_DISPARO` | 0,25 | Segundos mínimos entre dos disparos. |

Fijos en otras clases:

| Parámetro | Dónde | Valor |
|-----------|-------|-------|
| `MARGEN` | `Main` | 58 px que se restan al alto de la pantalla |
| `MS` | `DinamicObject` | 16 ms entre pasos de física |
| `DT_MAX` | `DinamicObject` | 0,5 s |
| `FRAME_MS` | `View` | 16 ms entre repintados |
| Ángulo y tamaño de los meteoritos | `Modelo.crearMeteorito()` | 90° y 50 px |
| Posición y velocidad de los meteoritos | `Presenter.start()` | (777, 255) a (80, 90) px/s · (897, 345) a (14, 25) · (493, 347) a (26, 67) |

---

## Limitaciones conocidas

Además de lo pendiente en [Estado del desarrollo](#estado-del-desarrollo):

- **Los torpedos dan la vuelta por los bordes**, igual que la nave. Es lo que se está cambiando ahora.
- **Los bordes miran la esquina, no el centro.** Un objeto que sale por la derecha desaparece de golpe cuando su esquina de arriba a la izquierda cruza el borde, y reaparece entero por la izquierda. Comparando el centro (o esperando a que salga del todo) el paso de un lado a otro se vería más natural.
- **Los getters leen `datos` varias veces.** `Presenter.getNave()` llama a `getX()`, `getY()` y `getAngle()` por separado, y cada uno lee el campo `volatile` otra vez: si el hilo de la nave da un paso entre medias, la `x` y la `y` pueden ser de pasos distintos. La diferencia es de un paso (16 ms) y no se nota, pero se evita leyendo `datos` una sola vez (por ejemplo, con un `getDatos()` que devuelva el `record` entero) y sacando todo de ahí. Lo mismo pasa en `disparar()`.
- **No hay velocidad máxima ni rozamiento.** Manteniendo ↑, la nave acelera sin límite (a los 5 s ya va a 1000 px/s).
- **Cuidado al añadir una pausa.** `start()` y `stop()` siguen el mismo esquema que en las animaciones, donde está comprobado que llamar a `stop()` y enseguida a `start()` deja **dos hilos** moviendo el mismo objeto (va el doble de rápido). Ahora no pasa porque nada llama a `stop()`, pero si se añade una tecla de pausa habrá que guardar el `Thread` y esperar a que termine (`interrupt()` + `join()`) o comprobar `isAlive()` antes de crear otro.
- **Un hilo por objeto.** Con unos pocos objetos funciona bien, pero cada torpedo crea un hilo nuevo. Si llega a haber muchos objetos (por ejemplo, decenas de enemigos), sería mejor un único hilo de física que mueva todos los objetos en cada paso.
- **El margen de la pantalla está medido a mano** (58 px) para un escritorio concreto. En otro sistema la barra de tareas puede medir distinto y el mundo no coincidirá con el lienzo. Se puede usar el tamaño real del lienzo después de mostrar la ventana.
- **`Main` usa una lambda** en `SwingUtilities.invokeLater`. Si se prefiere evitarlas, se puede cambiar por una clase que implemente `Runnable`.
