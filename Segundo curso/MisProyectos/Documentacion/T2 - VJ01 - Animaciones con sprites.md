# Tema 2: Animaciones con hojas de sprites (Java Swing + MVP)

Programa que reproduce **diez animaciones a la vez** a partir de cuatro **hojas de sprites** (una imagen PNG con todos los frames colocados en una rejilla). Cada animación tiene **su propio hilo** y avanza de frame a su ritmo; la vista las repinta unas 60 veces por segundo en una rejilla de 5 × 2 celdas. Dos botones, **Iniciar** y **Parar**, arrancan y congelan todas las animaciones.

Está estructurado con el patrón **Modelo–Vista–Presentador (MVP)**. La idea que sigue todo el proyecto: **el modelo solo maneja números; las imágenes solo existen en la vista.** Qué hojas hay y cómo se recortan se describe en un `Catalogo` que se rellena en `Main` y se inyecta al modelo y a la vista.

Práctica del Tema 2 de *Introducción a los videojuegos* (2º DAM). La misma base de código (catálogo, hojas de sprites, vista con doble buffer) se reutiliza en el [videojuego de naves](T2%20-%20VJ02%20-%20Videojuego%20de%20naves.md).

---

## Índice

1. [Requisitos y ejecución](#requisitos-y-ejecución)
2. [Uso](#uso)
3. [Estructura del proyecto](#estructura-del-proyecto)
4. [Las hojas de sprites](#las-hojas-de-sprites)
5. [Arquitectura MVP](#arquitectura-mvp)
6. [Flujo de arranque](#flujo-de-arranque)
7. [Cómo se pinta un frame](#cómo-se-pinta-un-frame)
8. [Flujo de los botones](#flujo-de-los-botones)
9. [Hilos y sincronización](#hilos-y-sincronización)
10. [Referencia de clases](#referencia-de-clases)
11. [Parámetros](#parámetros)
12. [Limitaciones y posibles mejoras](#limitaciones-y-posibles-mejoras)

---

## Requisitos y ejecución

- **JDK 17** o superior: usa `record` y `switch` con flechas. Está probado con JDK 21; el proyecto de IntelliJ está configurado con `openjdk-26`.
- Solo usa la librería estándar (`javax.swing`, `java.awt`, `javax.imageio`).

Desde IntelliJ IDEA: **File → Open**, elegir la carpeta `vj01-sprite-animations` y ejecutar la configuración **Animaciones**. Si pide un SDK, se elige en **File → Project Structure → Project → SDK**.

Desde la terminal, **dentro de la carpeta del proyecto**:

```bash
cd vj01-sprite-animations
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out Main
```

Las imágenes se cargan con rutas relativas (`res/...`), así que el programa tiene que ejecutarse **desde la carpeta del proyecto**. La configuración de IntelliJ ya usa esa carpeta como directorio de trabajo. Si se ejecuta desde otro sitio, `SpriteSheet` no encuentra el PNG y el programa termina con una excepción.

Se abre una ventana titulada **"Animaciones Sprites"**. Al cerrarla termina el programa.

---

## Uso

Las animaciones **arrancan solas** al abrir la ventana.

```
┌──────────┬──────────┬──────────┬──────────┬──────────┐
│  Pato    │  Pato    │  Pato    │ Explosión│ Explosión│
│  80 ms   │  120 ms  │  200 ms  │  100 ms  │  150 ms  │
├──────────┼──────────┼──────────┼──────────┼──────────┤
│  Fuego   │  Fuego   │  Fuego   │  Mujer   │  Mujer   │
│  50 ms   │  80 ms   │  120 ms  │  150 ms  │  250 ms  │
└──────────┴──────────┴──────────┴──────────┴──────────┘
                 [ Iniciar ]  [ Parar ]
```

Cada celda es una animación. Las tres del pato usan la **misma hoja** con distinta velocidad: cada una lleva su propio frame actual, así que van desfasadas.

| Control | Qué hace |
|---------|----------|
| **Iniciar** | Arranca el hilo de cada animación. Si ya están en marcha no hace nada. |
| **Parar** | Para los diez hilos. Cada animación se queda congelada en el frame en el que iba. Al pulsar Iniciar sigue desde ahí. |

La ventana se puede agrandar: el lienzo crece y los frames se estiran para llenar su celda.

---

## Estructura del proyecto

```
vj01-sprite-animations/
├── Animaciones.iml             Módulo de IntelliJ
├── .idea/                      Proyecto de IntelliJ y configuración de ejecución «Animaciones»
├── res/                        Hojas de sprites en PNG
└── src/
    ├── Main.java               Crea el Catalogo, el Modelo, la View y el Presenter y los conecta
    ├── assets/                 Descripción de las hojas: solo datos, ninguna imagen
    │   ├── Catalogo.java       Mapa id → HojaInfo; lo rellena Main
    │   └── HojaInfo.java       record (ruta, columnas, filas, pasos)
    ├── model/                  Solo estado y números
    │   ├── IModel.java         Interfaz del modelo
    │   ├── Modelo.java         Lista de animaciones; saca los pasos de cada hoja del Catalogo
    │   └── SpriteAnimation.java  Una animación: id de su hoja, pasos, frame actual y su hilo
    ├── presenter/
    │   ├── IPresenter.java     Interfaz del presentador
    │   ├── Presenter.java      Crea las 10 animaciones y le pasa a la vista un DTO por animación
    │   └── AnimacionDTO.java   record (idHoja, frame): lo que viaja a la vista
    └── view/                   Todo lo visual
        ├── IView.java          Interfaz de la vista
        ├── View.java           Ventana, hilo de repintado y botones (ActionListener)
        ├── SpriteSheet.java    Carga un PNG y recorta todos sus frames una vez
        ├── ViewPanel.java      Canvas con doble buffer: pinta la rejilla de 5 × 2
        └── ControlPanel.java   Botones Iniciar y Parar
```

---

## Las hojas de sprites

Una hoja de sprites es una sola imagen con todos los frames de una animación colocados en una rejilla de `columnas × filas`. Para sacar el frame `n` basta con saber en qué casilla está:

```
fila    = n / columnas      (división entera)
columna = n % columnas      (resto)
x = columna · anchoFrame
y = fila · altoFrame
```

Los frames se numeran de izquierda a derecha y de arriba abajo, empezando en 0. El número de **pasos** puede ser menor que el de casillas cuando la última fila no está completa (es lo que pasa con el fuego).

Las hojas que registra `Main`:

| Id | Archivo | Tamaño | Rejilla | Frame | Pasos |
|----|---------|--------|:-------:|-------|:-----:|
| `Explosion` | `res/explosion.png` | 384 × 48 | 8 × 1 | 48 × 48 | 8 |
| `Pato` | `res/pato.png` | 16 × 64 | 1 × 4 | 16 × 16 | 4 |
| `Fuego` | `res/Flame.png` | 1804 × 2380 | 4 × 4 | 451 × 595 | 14 (2 casillas vacías) |
| `Mujer` | `res/mujer.png` | 1584 × 273 | 12 × 1 | 132 × 273 | 12 |

En `res/` hay además `Bird.png` y `ColorSwirl.png`, que no se usan.

`SpriteSheet` hace todo el trabajo **una sola vez**, al crearse: carga la imagen, comprueba que se puede dividir en frames iguales y guarda cada frame recortado en un array. Después, `getFrame(n)` solo devuelve `subImages[n]`, sin crear ningún objeto. Así el hilo de repintado no recorta nada 60 veces por segundo.

Las comprobaciones del constructor:

| Comprobación | Si falla |
|--------------|----------|
| El archivo existe y se puede leer | `RuntimeException` con la `IOException` dentro |
| `ImageIO` entiende el formato (devuelve `null` con WebP, por ejemplo) | `IllegalArgumentException("Formato no soportado...")` |
| El ancho es divisible entre las columnas y el alto entre las filas | `IllegalArgumentException` con el tamaño y la rejilla |
| `1 ≤ pasos ≤ columnas · filas` | `IllegalArgumentException("Pasos inválidos...")` |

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
        +crearAnimacion(String id, int ms)
        +getAnimaciones() List~SpriteAnimation~
    }
    class IPresenter {
        <<interface>>
        +start()
        +getAnimaciones() List~AnimacionDTO~
        +play()
        +stop()
    }
    class IView {
        <<interface>>
        +setPresenter(IPresenter)
        +start()
    }

    IModel <|.. Modelo
    IPresenter <|.. Presenter
    IView <|.. View
    Runnable <|.. SpriteAnimation
    Runnable <|.. View
    ActionListener <|.. View
    Modelo o-- SpriteAnimation
    Modelo --> Catalogo
    View --> Catalogo
    Catalogo o-- HojaInfo
    Presenter --> IModel
    Presenter --> IView
    View --> IPresenter
    Presenter ..> AnimacionDTO
    View *-- SpriteSheet
    View *-- ViewPanel
    View *-- ControlPanel
    Canvas <|-- ViewPanel
    JPanel <|-- ControlPanel
```

| Capa | Responsabilidad |
|------|-----------------|
| **Modelo** (`model`) | Guarda las animaciones. De cada una solo sabe el **id** de su hoja, cuántos pasos tiene, en qué frame va y cada cuántos milisegundos avanza. Del `Catalogo` solo saca los pasos. No sabe nada de imágenes ni de Swing. |
| **Presentador** (`presenter`) | Crea las diez animaciones, arranca la vista y las pone en marcha. En cada repintado convierte cada `SpriteAnimation` en un `AnimacionDTO` (hoja y frame) para la vista. Recibe las órdenes de los botones. |
| **Vista** (`view`) | Carga y recorta las hojas del `Catalogo` (una `SpriteSheet` por id), monta la ventana y tiene su propio hilo de repintado. Con cada DTO busca la hoja por su id y saca el frame que toca. Escucha los botones y avisa al presentador. No sabe nada del modelo. |
| **Assets** (`assets`) | `Catalogo` y `HojaInfo` describen las hojas: dónde está cada PNG y cómo se recorta. Lo usan el modelo (pasos) y la vista (imagen). Solo datos. |

La vista y el modelo **nunca se comunican directamente**: todo pasa por el presentador y por interfaces. Lo que viaja de uno a otro son **números** (id de hoja y número de frame), nunca imágenes.

`Main` crea todas las piezas y se las inyecta: el mismo `Catalogo` va al modelo y a la vista, y los dos van al presentador. Ninguna clase crea sus propias dependencias.

---

## Flujo de arranque

```mermaid
sequenceDiagram
    participant Main
    participant C as Catalogo
    participant M as Modelo
    participant V as View
    participant P as Presenter

    Main->>C: registrar(id, ruta, columnas, filas, pasos) ×4
    Main->>M: new Modelo(catalogo)
    Main->>V: new View(catalogo)  (una SpriteSheet por id: carga y recorta)
    Main->>P: new Presenter(model, view)
    Main->>P: start()
    P->>V: setPresenter(this)  (conecta los botones)
    P->>M: crearAnimacion(id, ms) ×10
    P->>V: start()  (pack, setVisible y hilo "sprites-view")
    P->>M: getAnimaciones()
    P->>P: play(): start() de cada SpriteAnimation (10 hilos)
```

1. `Main` (dentro de `SwingUtilities.invokeLater`, en el hilo de Swing) rellena el `Catalogo` con las cuatro hojas.
2. Crea el `Modelo` y la `View` con ese catálogo. La `View` carga y recorta las cuatro hojas en su constructor: si alguna falla, el programa se para aquí, antes de abrir la ventana.
3. Crea el `Presenter` con el modelo y la vista y llama a `presenter.start()`.
4. `Presenter.start()`:
   - `view.setPresenter(this)`: la vista guarda el presentador y se registra como listener de los botones.
   - Crea las diez animaciones con `model.crearAnimacion(id, ms)`.
   - `view.start()`: muestra la ventana y arranca el hilo de repintado.
   - `play()`: arranca el hilo de cada animación.

Las animaciones se crean **antes** de `view.start()` porque el hilo de la vista empieza a recorrer la lista nada más arrancar (ver [Hilos y sincronización](#hilos-y-sincronización)).

---

## Cómo se pinta un frame

Cada 16 ms, el hilo `sprites-view` hace esto:

```mermaid
sequenceDiagram
    participant V as View (hilo sprites-view)
    participant P as Presenter
    participant M as Modelo
    participant VP as ViewPanel
    participant EDT

    V->>P: getAnimaciones()
    P->>M: getAnimaciones()
    M-->>P: List<SpriteAnimation>
    P-->>V: List<AnimacionDTO> (idHoja, frame)
    V->>V: hojas.get(idHoja).getFrame(frame) por cada DTO
    V->>VP: setImages(lista de BufferedImage)
    VP->>EDT: repaint()
    EDT->>VP: paint(g): doble buffer y rejilla 5 × 2
```

`ViewPanel.paint()` pinta en una imagen en memoria del tamaño del lienzo:

1. Fondo negro (borra el frame anterior; sin él, los sprites con transparencia dejarían rastro).
2. Divide el lienzo en 5 columnas y 2 filas.
3. Coloca la imagen `i` en la celda `fila = i / 5`, `columna = i % 5` (la misma fórmula que para recortar la hoja) y la escala al tamaño de la celda.
4. Vuelca la imagen en memoria a la pantalla de una vez.

Al dibujar primero en memoria y volcar después (**doble buffer**) no se ve el lienzo a medio pintar. Además, `update(Graphics)` llama directamente a `paint()`, para que AWT no borre el fondo antes de cada repintado: así se evita el parpadeo.

---

## Flujo de los botones

```mermaid
sequenceDiagram
    actor U as Usuario
    participant CP as ControlPanel
    participant V as View
    participant P as Presenter
    participant A as SpriteAnimation ×10

    U->>CP: pulsa Parar
    CP->>V: actionPerformed(e)  (actionCommand = BTN_PARAR)
    V->>P: stop()
    P->>A: stop()  (running = false)
    Note over A: el bucle de run() termina al despertar:<br/>el hilo muere y el frame se queda donde estaba
    U->>CP: pulsa Iniciar
    CP->>V: actionPerformed(e)  (actionCommand = BTN_INICIAR)
    V->>P: play()
    P->>A: start()  (si no está en marcha, hilo nuevo)
```

- `ControlPanel.setActionListener(listener)` pone a cada botón su `actionCommand` (`View.INICIAR` = `"BTN_INICIAR"`, `View.PARAR` = `"BTN_PARAR"`) y registra el mismo listener en los dos.
- El listener es la propia `View`, que en `actionPerformed` mira el `actionCommand` y llama al presentador.
- Parar no reinicia las animaciones: `frameActual` no se toca, así que al pulsar Iniciar siguen desde el mismo frame.

---

## Hilos y sincronización

El programa usa doce hilos:

| Hilo | Dónde se crea | Qué hace | Frecuencia |
|------|---------------|----------|------------|
| **Uno por animación** (10) | `SpriteAnimation.start()` | `frameActual = (frameActual + 1) % pasos` y `sleep(msFrames)` mientras `running` sea `true` | Cada uno a su ritmo: de 4 a 20 frames por segundo |
| **`sprites-view`** | `View.start()` | Pide los DTO al presentador, saca las imágenes de sus hojas y se las pasa al `ViewPanel`. Después, `sleep(16 ms)` | ≈ 60 vueltas/s |
| **EDT** (Swing) | Swing | Ejecuta `Main`, los botones (`actionPerformed`) y `ViewPanel.paint()` | Cuando hay eventos |

`sprites-view` es **daemon**. Los hilos de las animaciones no lo son, pero la ventana usa `EXIT_ON_CLOSE`, que termina la JVM con todos sus hilos al cerrarla.

Cómo se evita que un hilo lea datos a medio escribir:

- **`volatile` en `SpriteAnimation.frameActual`**
  - Lo escribe el hilo de la animación y lo lee `sprites-view` (a través del presentador).
  - El nuevo valor se calcula y se asigna **en una sola instrucción**: `frameActual` nunca vale `pasos`, ni un instante, así que `getFrame()` nunca recibe un número fuera de rango.
- **`volatile` en `SpriteAnimation.running`**
  - Lo cambia `stop()` desde el EDT y lo lee el bucle de `run()` en el hilo de la animación. Sin `volatile`, el hilo podría no ver nunca el cambio y no pararse.
- **Una lista nueva en cada vuelta**
  - `Presenter.getAnimaciones()` crea una lista nueva de `AnimacionDTO`, y `View.run()` crea una lista nueva de imágenes. Nadie modifica una lista que otro hilo está leyendo.
  - `AnimacionDTO` es un `record`: no se puede cambiar una vez creado.
- **`volatile` en `ViewPanel.images`**
  - `setImages()` lo escribe `sprites-view` y `paint()` lo lee el EDT. `paint()` copia la referencia a una variable local al empezar: si llega una lista nueva a mitad, sigue pintando la que tenía.
- **La lista de animaciones del modelo no cambia en marcha**
  - Es un `ArrayList` normal, que `sprites-view` recorre 60 veces por segundo. Si se añadiera una animación mientras tanto, saltaría `ConcurrentModificationException`.
  - Por eso todas se crean en `Presenter.start()` **antes** de `view.start()`, y después la lista ya no se toca.
- **Las imágenes no las toca nadie más**
  - Las `SpriteSheet` se crean en el constructor de la `View`, antes de arrancar ningún hilo, y después solo se leen.

---

## Referencia de clases

### `Main`
Punto de entrada. Dentro de `SwingUtilities.invokeLater`: crea el `Catalogo` y registra las cuatro hojas, crea `Modelo(catalogo)`, `View(catalogo)` y `Presenter(model, view)`, y llama a `presenter.start()`.

### Paquete `assets`

#### `HojaInfo`
`record HojaInfo(String ruta, int columnas, int filas, int pasos)`: dónde está el PNG y cómo se recorta. No es la imagen.

#### `Catalogo`
| Método | Descripción |
|--------|-------------|
| `void registrar(String id, String ruta, int columnas, int filas, int pasos)` | Añade una hoja. Lanza `IllegalArgumentException` si el id ya existe (un `put` la sobrescribiría sin avisar). |
| `HojaInfo get(String id)` | Datos de la hoja. Lanza `IllegalArgumentException` si el id no existe. |
| `ArrayList<String> getAssetIds()` | Copia de todos los ids. La vista los recorre para cargar las hojas. |

### Paquete `model`

#### `IModel`
| Método | Descripción |
|--------|-------------|
| `void crearAnimacion(String id, int ms)` | Crea una animación que usa la hoja `id`, con `ms` milisegundos entre frames. |
| `List<SpriteAnimation> getAnimaciones()` | Todas las animaciones, en orden de creación. |

#### `Modelo` (implementa `IModel`)
- Recibe el `Catalogo` en el constructor.
- `crearAnimacion(id, ms)` saca del catálogo los pasos de la hoja y crea `new SpriteAnimation(id, pasos, ms)`. Si el id no existe, el propio catálogo lanza la excepción.
- `getAnimaciones()` devuelve la lista (no una copia): no se deben crear animaciones después de arrancar la vista.

#### `SpriteAnimation` (implementa `Runnable`)
| Miembro | Descripción |
|---------|-------------|
| `idHoja` | Id de la hoja en el `Catalogo`. Con él la vista sabe qué hoja usar. |
| `pasos` | Frames de la hoja: tras el último se vuelve al 0. |
| `msFrames` | Milisegundos entre un frame y el siguiente. |
| `frameActual` (`volatile`) | Frame que toca ahora. Empieza en 0. |
| `running` (`volatile`) | `true` mientras el hilo está en marcha. |
| `start()` | Si no está en marcha, pone `running = true` y lanza un hilo nuevo. |
| `stop()` | `running = false`: el bucle termina al despertar y el hilo muere. |
| `run()` | Mientras `running`: avanza un frame y duerme `msFrames`. Si se interrumpe, se para. |
| `getFrameActual()`, `getIdHoja()` | Getters que usa el presentador. |

### Paquete `presenter`

#### `IPresenter`
| Método | Descripción |
|--------|-------------|
| `void start()` | Crea las animaciones, muestra la ventana y las pone en marcha. |
| `List<AnimacionDTO> getAnimaciones()` | Hoja y frame de cada animación, en orden. La vista lo pide en cada repintado. |
| `void play()` / `void stop()` | Órdenes de los botones Iniciar y Parar. |

#### `Presenter` (implementa `IPresenter`)
- Recibe el modelo y la vista en el constructor: no los crea.
- `start()`: `view.setPresenter(this)` → diez `model.crearAnimacion(...)` → `view.start()` → `play()`.
- `getAnimaciones()`: recorre las `SpriteAnimation` del modelo y devuelve una lista nueva de `AnimacionDTO(idHoja, frameActual)`. Las animaciones no salen del presentador.
- `play()` / `stop()`: llaman a `start()` / `stop()` de cada animación.

#### `AnimacionDTO`
`record AnimacionDTO(String idHoja, int frame)`: lo que la vista necesita para pintar una animación.

### Paquete `view`

#### `IView`
| Método | Descripción |
|--------|-------------|
| `void setPresenter(IPresenter)` | Inyecta el presentador. |
| `void start()` | Muestra la ventana y arranca el hilo de repintado. |

#### `View` (implementa `IView`, `Runnable`, `ActionListener`)
- El constructor recibe el `Catalogo` y crea una `SpriteSheet` por cada id (mapa `hojas`: id → hoja ya recortada).
- Crea un `JFrame` ("Animaciones Sprites", `EXIT_ON_CLOSE`) con un `GridBagLayout`:

  | Componente | `gridy` | Se estira |
  |------------|:-------:|-----------|
  | `ViewPanel` (1000 × 500 al empezar) | 0 | En las dos direcciones (`weighty = 1`) |
  | `ControlPanel` | 1 | Solo a lo ancho (`weighty = 0`) |

- Constantes `INICIAR` y `PARAR` con los `actionCommand` de los botones.
- `setPresenter()` guarda el presentador y llama a `controlPanel.setActionListener(this)`.
- `start()`: `pack()`, `setVisible(true)` y lanza el hilo daemon `sprites-view`.
- `run()`: en cada vuelta convierte los DTO en imágenes (`hojas.get(idHoja).getFrame(frame)`), se las pasa al lienzo y duerme `FRAME_MS = 16` ms.
- `actionPerformed()`: `BTN_PARAR` → `presenter.stop()`, `BTN_INICIAR` → `presenter.play()`.

#### `SpriteSheet`
- `SpriteSheet(ruta, columnas, filas, pasos)`: carga la imagen, la valida (ver [Las hojas de sprites](#las-hojas-de-sprites)), calcula el tamaño de cada frame y recorta los `pasos` frames en `subImages`.
- `BufferedImage getFrame(int n)`: devuelve el frame `n` ya recortado. Lanza `IndexOutOfBoundsException` si `n` no está entre 0 y `pasos − 1`.
- `int getPasos()`.

#### `ViewPanel` (extiende `Canvas`)
- `setImages(List<BufferedImage>)` guarda la lista (campo `volatile`) y llama a `repaint()`.
- `paint(Graphics)` no hace nada si aún no hay imágenes o el lienzo mide 0. Si no, pinta con doble buffer la rejilla de `COLUMNAS = 5` × `FILAS = 2`.
- `update(Graphics)` llama directamente a `paint()` para evitar el parpadeo.

#### `ControlPanel` (extiende `JPanel`)
- `GridBagLayout` con los botones **Iniciar** (columna 0) y **Parar** (columna 1), con 5 píxeles de margen.
- `setActionListener(listener)` pone el `actionCommand` a cada botón y registra el listener en los dos.

---

## Parámetros

Todos están fijos en el código:

| Parámetro | Dónde | Valor | Efecto al cambiarlo |
|-----------|-------|-------|---------------------|
| Hojas registradas | `Main` | 4 (`registrar(id, ruta, columnas, filas, pasos)`) | Añadir una hoja: ponerla en `res/` y registrarla. |
| Animaciones | `Presenter.start()` | 10 (`crearAnimacion(id, ms)`) | Más o menos celdas ocupadas. Caben 10 en la rejilla. |
| `ms` de cada animación | `Presenter.start()` | 50 – 250 ms | Menos milisegundos = animación más rápida. |
| `COLUMNAS`, `FILAS` | `ViewPanel` | 5 × 2 | Tamaño de la rejilla. |
| Tamaño inicial del lienzo | `View` | 1000 × 500 | Celdas más grandes o más pequeñas al abrir. |
| `FRAME_MS` | `View` | 16 ms | Menos repintados por segundo. No cambia la velocidad de las animaciones, que va por su cuenta. |

---

## Limitaciones y posibles mejoras

- **Parar e Iniciar muy deprisa puede duplicar un hilo.** `stop()` solo pone `running = false`; el hilo antiguo no se entera hasta que termina su `sleep`. Si antes de eso se pulsa Iniciar, `start()` ve `running == false`, lo pone a `true` y lanza un hilo nuevo; cuando el antiguo despierta, también ve `true` y sigue. Esa animación queda con **dos hilos** y avanza el doble de rápido: comprobado con una animación de 100 ms, que tras Parar + Iniciar seguidos pasó de 20 a 40 frames en 2 segundos. Para evitarlo, `SpriteAnimation` puede guardar su `Thread` y, en `stop()`, llamar a `interrupt()` y esperar con `join()` a que termine; o `start()` puede no crear un hilo nuevo si el anterior sigue vivo (`isAlive()`).
- **Los frames se deforman.** `ViewPanel` estira cada frame hasta llenar su celda sin mantener la proporción: el pato (16 × 16) se ve muy pixelado y la mujer (132 × 273) se ve ensanchada. Se puede calcular la escala más pequeña de las dos (`min(anchoCelda / ancho, altoCelda / alto)`) y centrar la imagen en la celda.
- **No se pueden crear animaciones en marcha.** La lista del modelo es un `ArrayList`. Para permitirlo bastaría con una `CopyOnWriteArrayList`, como la de los torpedos del videojuego.
- **`Main` usa una lambda** en `SwingUtilities.invokeLater`. Si se prefiere evitarlas, se puede cambiar por una clase que implemente `Runnable`.
- `Bird.png` y `ColorSwirl.png` están en `res/` pero no se registran. Para usarlas hay que saber su rejilla (columnas, filas y pasos).
