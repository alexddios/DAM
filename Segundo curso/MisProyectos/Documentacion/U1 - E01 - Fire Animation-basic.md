# Unidad 1: Ejercicio 1 - Fire Animation básica (Java Swing + MVP)

Programa que simula y dibuja en tiempo real un efecto de **fuego procedural** (el clásico "fire effect" de la demoscene) con una matriz de 320 × 200 celdas. Está estructurado siguiendo el patrón **Modelo–Vista–Presentador (MVP)** y usa **dos hilos** propios: uno que calcula el fuego y otro que lo pinta.

La ventana tiene el fuego a la derecha y, a la izquierda, un **panel de control** para iniciar, pausar, parar y cambiar los parámetros y la velocidad del fuego, y un **panel de datos** con el estado, los pasos, los FPS y los valores actuales. La interfaz usa un **tema oscuro** con botones, deslizadores y selector dibujados a medida, y permite elegir entre tres **paletas** (clásica, azul y verde) o un color de la **rejilla**, que cambian el color del fuego y de la interfaz. Con el **modo pintar** se enciende el fuego con el ratón, y la barra espaciadora y Esc sirven de atajos.

---

## Índice

1. [Requisitos y ejecución](#requisitos-y-ejecución)
2. [Uso](#uso)
3. [Estructura del proyecto](#estructura-del-proyecto)
4. [Arquitectura MVP](#arquitectura-mvp)
5. [Flujo de arranque](#flujo-de-arranque)
6. [Estados de la animación](#estados-de-la-animación)
7. [Flujo de los controles](#flujo-de-los-controles)
8. [El algoritmo del fuego](#el-algoritmo-del-fuego)
9. [La paleta de colores](#la-paleta-de-colores)
10. [El aspecto de la interfaz](#el-aspecto-de-la-interfaz)
11. [Hilos y sincronización](#hilos-y-sincronización)
12. [Referencia de clases](#referencia-de-clases)
13. [Parámetros](#parámetros)

---

## Requisitos y ejecución

- **JDK 25** o superior. `Main.java` usa un *main de instancia* en una clase implícita (`void main() { ... }`, JEP 512), que no compila en versiones anteriores.
- Solo usa la librería estándar (`javax.swing`, `java.awt`).

Desde IntelliJ IDEA basta con ejecutar `Main.java`. Desde la terminal:

```bash
javac -encoding UTF-8 -d out src/Main.java src/config/*.java src/model/*.java src/presenter/*.java src/view/*.java src/view/*/*.java
java -cp out Main
```

Se abre una ventana titulada **"Fire Animation"**. Al cerrarla termina el programa.

---

## Uso

La animación arranca **parada**: el fuego está apagado hasta que se pulsa Iniciar.

```
┌──────────────────────────┬──────────────────────────────────────┐
│ Panel de Control         │                                      │
│ [▶ Iniciar][⏸ Pausar][⏹ Parar]                                  │
│ Chispas (%)   ──●──────  │                                      │
│ Puntos fríos  ──●──────  │               FUEGO                  │
│ Enfriamiento  ●────────  │              (Viewer)                │
│ Velocidad     ───●─────  │                                      │
│ Paleta     [ Clásica ▾ ] │                                      │
│ Colores   ● ● ● ● ● ● ● ●│                                      │
│           ● ● ● ● ● ● ● ●│                                      │
│ Modo pintar   [ ]        │                                      │
├──────────────────────────┤                                      │
│ Panel de Datos           │                                      │
│ Estado:        En marcha │                                      │
│ Pasos:         1234      │                                      │
│ FPS:           58        │                                      │
│ Chispas:       40%       │                                      │
│ Puntos fríos:  30%       │                                      │
│ Enfriamiento:  1         │                                      │
│ Velocidad:     30        │                                      │
└──────────────────────────┴──────────────────────────────────────┘
```

| Control | Qué hace |
|---------|----------|
| **▶ Iniciar** | Pone la simulación en marcha (o la reanuda si estaba en pausa). |
| **⏸ Pausar** | Congela el fuego tal como está. Si está parado no hace nada. |
| **⏹ Parar** | Detiene la simulación, apaga el fuego (todas las temperaturas a 0) y pone los pasos a 0. |
| **Deslizadores** | Cambian chispas (0–100 %), puntos fríos (0–100 %), enfriamiento (0–10) y velocidad (1–100 pasos por segundo). El cambio se aplica al momento, mientras se mueven. Al abrir la ventana muestran los valores del modelo. |
| **Paleta** | Elige el color del fuego (Clásica, Azul o Verde). El título de los paneles, los deslizadores y la lista cambian al mismo color. Funciona en cualquier estado. |
| **Colores** | Rejilla de 16 colores. Al pulsar uno, el fuego pasa a ir de ese color (oscurecido en la parte fría) a blanco, y la interfaz toma ese color de acento. |
| **Modo pintar** | Al marcarlo se para la simulación y se apaga el fuego; desde entonces, al pulsar o arrastrar el ratón sobre el fuego se encienden las celdas de debajo. Al desmarcarlo la simulación arranca y lo pintado empieza a arder. |

Atajos de teclado (funcionan en toda la ventana):

| Tecla | Qué hace |
|-------|----------|
| **Espacio** | Pausa si está en marcha; si no, la pone en marcha (sirve para empezar y para continuar). |
| **Esc** | Igual que ⏹ Parar. |

El panel de datos se refresca solo, a la vez que el fuego.

---

## Estructura del proyecto

```
src/
├── Main.java                   Punto de entrada: crea Modelo, Vista y Presentador y los inyecta
├── config/                     Tipos compartidos por las tres capas
│   ├── Estado.java             enum EN_MARCHA, EN_PAUSA, PARADO
│   └── Config.java             record (chispas, puntosFrios, enfriamiento, velocidad) + límites MIN/MAX
├── model/                      Solo estado y números
│   ├── IModel.java             Interfaz del modelo
│   ├── Model.java              Modelo: estado, pasos y bucle de simulación en su propio hilo
│   └── Fire.java               Matriz de temperaturas, parámetros y algoritmo del fuego
├── presenter/
│   ├── IPresenter.java         Interfaz del presentador
│   └── Presenter.java          Une Modelo y Vista y valida la configuración
└── view/                       Todo lo visual
    ├── IView.java              Interfaz de la vista
    ├── View.java               Ventana (JFrame), layout, controles y hilo de refresco
    ├── panel/                  Paneles de la ventana
    │   ├── ControlPanel.java   Botones, deslizadores, selector de paleta, rejilla de colores y modo pintar
    │   ├── Acciones.java       Constantes con los actionCommand de los controles
    │   ├── DataPanel.java      Etiquetas con estado, pasos, FPS y valores actuales
    │   └── DataTask.java       Tarea (Runnable) que actualiza el DataPanel desde el EDT
    ├── estilo/                 Aspecto de la interfaz
    │   ├── Tema.java           Colores de la interfaz
    │   ├── BotonRedondo.java   Botón con las esquinas redondeadas
    │   ├── SliderRedondo.java  Dibujo propio de la barra de los deslizadores
    │   └── ComboOscuro.java    Dibujo propio del selector de paleta
    └── fuego/                  Dibujo del fuego
        ├── Viewer.java         Canvas con doble buffer donde se pinta la imagen
        ├── Render.java         Convierte temperaturas en una imagen ARGB
        ├── Palette.java        Tabla temperatura → color (256 entradas)
        └── ColorTargetDTO.java Punto de control de la paleta (temperatura + ARGB)
```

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
        +start()
        +update()
        +getTemperatures() int[][]
        +iniciar()
        +pausar()
        +parar()
        +getEstado() Estado
        +getPasos() int
        +aplicarConfig(Config)
        +getConfig() Config
        +getWidth() int
        +getHeight() int
        +encender(int, int)
    }
    class IView {
        <<interface>>
        +setPresenter(IPresenter)
        +start()
        +mostrarError(String)
    }
    class IPresenter {
        <<interface>>
        +start()
        +iniciar()
        +pausar()
        +parar()
        +getTemperatures() int[][]
        +aplicarConfig(Config)
        +getEstado() Estado
        +getPasos() int
        +getConfig() Config
        +getWidth() int
        +getHeight() int
        +encender(int, int)
    }

    Presenter ..|> IPresenter
    Palette ..> ColorTargetDTO
    View ..|> ActionListener
    View ..|> ChangeListener
    View *-- ControlPanel
    JPanel <|-- ControlPanel
    JPanel <|-- DataPanel
    View ..> DataTask
    Presenter --> IModel
    View *-- Render
    IView <|.. View
    Viewer --* View
    IPresenter <-- View
    View *-- DataPanel
    DataTask --> DataPanel
    Fire --* Model
    DataTask ..|> Runnable
    Canvas <|-- Viewer
    JButton <|-- BotonRedondo
    BasicSliderUI <|-- SliderRedondo
    BasicComboBoxUI <|-- ComboOscuro
    ControlPanel ..> ComboOscuro
    ControlPanel ..> Palette
    ControlPanel ..> BotonRedondo
    ControlPanel ..> SliderRedondo
    Runnable <|.. View
    Model ..|> Runnable
    IModel <|.. Model
    Render --> Palette
    Presenter --> IView
```

| Capa | Responsabilidad |
|------|-----------------|
| **Modelo** (`model`) | Simula el fuego (`Fire`), guarda el estado (en marcha, en pausa o parado) y cuenta los pasos. Da **copias** de sus datos. Solo guarda números: no sabe nada de colores, imágenes ni Swing. |
| **Presentador** (`presenter`) | Arranca el modelo y la vista y hace de intermediario. Recibe las órdenes de la vista (iniciar, pausar, parar y cambiar la configuración), **valida** la configuración y se la pasa al modelo, o le pide a la vista que muestre un error. |
| **Vista** (`view`) | Monta la ventana con sus paneles, convierte las temperaturas en imagen (`Render` + `Palette`), la repinta periódicamente en el `Viewer` y refresca el `DataPanel`. Cuando se pulsa un botón o se mueve un deslizador avisa al presentador. No sabe nada del modelo. |
| **Config** (`config`) | `Estado` y `Config` son tipos de datos que usan las tres capas para hablar entre ellas. No tienen lógica. |

La vista y el modelo **nunca se comunican directamente**: todo pasa por el presentador y por interfaces, lo que permite cambiar una capa sin tocar las demás.

`Main` crea las piezas y se las inyecta: la lista de paletas se crea en `Main` y se pasa a la `View`, que crea su `Render` con la primera y rellena el selector con todas. Ninguna clase crea sus propias dependencias.

---

## Flujo de arranque

```mermaid
sequenceDiagram
    participant Main
    participant P as Presenter
    participant M as Model
    participant V as View

    Main->>M: new Model(width, height)  (crea Fire de 320 × 200, estado PARADO)
    Main->>V: new View(palettes)  (crea Viewer, ControlPanel, DataPanel, JFrame y Render)
    Main->>P: new Presenter(model, view)
    Main->>P: start()
    P->>V: setPresenter(this)
    V->>P: getConfig()
    P->>M: getConfig()
    V->>V: coloca los deslizadores y se registra como listener
    P->>M: start()  → lanza hilo "Model-Fire"
    P->>V: start()
    V->>P: getTemperatures()
    P->>M: getTemperatures()
    V->>V: tamaño del Viewer + pack() + setVisible(true)
    V->>V: lanza hilo "fire-view"
```

1. `Main` crea el modelo (con el ancho 320 y el alto 200), la vista (con la lista de paletas) y el presentador, y llama a `presenter.start()`.
2. `Presenter.start()` registra el presentador en la vista, arranca el hilo del modelo y luego la vista.
3. `View.setPresenter()` guarda el presentador y, en este orden:
   - llama a `controlPanel.setActionListener(this)`, para que la propia `View` escuche los botones, el selector de paleta, la rejilla de colores y la casilla del modo pintar;
   - llama a `controlPanel.setConfig(presenter.getConfig())`, para colocar los deslizadores en los valores del modelo;
   - llama a `controlPanel.setChangeListener(this)`, para escuchar los deslizadores. Va después de `setConfig` porque `setValue()` también avisa a los listeners: si fuera antes, se enviarían al modelo valores a medias;
   - se registra como `MouseListener` y `MouseMotionListener` del `Viewer`, para el modo pintar.
4. `View.start()` pide el tamaño del fuego con `presenter.getWidth()` y `presenter.getHeight()` (sin copiar la matriz) y se lo da al canvas como tamaño preferido, ajusta la ventana con `pack()`, la muestra y arranca su propio hilo de refresco.

El hilo del modelo arranca desde el principio, pero mientras el estado sea `PARADO` no calcula nada.

---

## Estados de la animación

```mermaid
stateDiagram-v2
    direction TB

    EN_MARCHA --> PARADO: Parar (fuego y pasos a 0)
    PARADO --> PARADO: Pausar (se ignora)
    EN_PAUSA --> EN_MARCHA: Iniciar
    PARADO --> EN_MARCHA: Iniciar
    EN_PAUSA --> PARADO: Parar (fuego y pasos a 0)
    [*] --> PARADO
    EN_MARCHA --> EN_PAUSA: Pausar
```

El hilo del modelo **no se detiene nunca**: en cada vuelta mira el estado y solo llama a `update()` (y suma un paso) si está `EN_MARCHA`. Así pausar y reanudar es solo cambiar un valor, sin crear ni parar hilos.

La barra espaciadora no añade estados: si está `EN_MARCHA` hace lo mismo que Pausar y, si no, lo mismo que Iniciar. Esc hace lo mismo que Parar. Marcar el modo pintar también pasa por Parar y desmarcarlo, por Iniciar.

---

## Flujo de los controles

### Botones

Cada control tiene un `actionCommand`, y todos están como constantes en la clase `Acciones`: `INICIAR`, `PAUSAR` y `PARAR` para los botones, `PALETA` para el selector, `COLOR` para los 16 botones de la rejilla, `PINTAR` para la casilla del modo pintar y `ALTERNAR` para la barra espaciadora. La `View` implementa `ActionListener` y en `actionPerformed` usa un `switch` sobre el comando para llamar al método correspondiente del presentador. No se usan lambdas.

### Selector de paleta

Al elegir una paleta, `actionPerformed` entra en el `case PALETA`:

1. Pide la paleta elegida con `controlPanel.getPalette()`.
2. Se la pasa al `Render` con `render.setPalette(...)`, así las siguientes imágenes salen con esos colores.
3. Pasa el color de acento de la paleta a los dos paneles con `setAcento(...)`.

Además pone `repintar = true`, para que el hilo de la vista vuelva a pintar el fuego aunque esté en pausa. Junto con la rejilla, es el único caso que **no llama al presentador**: el color es solo visual y el modelo no sabe nada de él.

### Rejilla de colores

Son 16 `BotonRedondo` en un `GridLayout` de 2 × 8, con los colores del círculo cromático (`Color.getHSBColor(i / 16f, 1, 1)`). Los 16 comparten el comando `COLOR`, así que `actionPerformed` saca el color del propio botón (`e.getSource()`) y crea una paleta nueva con `Palette.crear(color.darker(), color, Color.WHITE, color, "Personalizada")`. Después hace lo mismo que el selector: se la pasa al `Render`, cambia el acento de los paneles y pone `repintar = true`. El selector sigue mostrando la última paleta que se eligió en él.

### Teclado

`View` registra las dos teclas en el `JRootPane` de la ventana con `registerKeyboardAction(this, comando, tecla, WHEN_IN_FOCUSED_WINDOW)`, así que llegan a `actionPerformed` como un botón más:

- Esc envía `PARAR`.
- Espacio envía `ALTERNAR`, que llama a `alternarMarcha()`: si el estado es `EN_MARCHA`, `presenter.pausar()`; si no, `presenter.iniciar()`.

Los botones, el selector y la casilla tienen `setFocusable(false)`. Si no, el componente con el foco también reaccionaría a la barra espaciadora (un botón se pulsaría y la casilla se marcaría).

### Modo pintar y ratón

```mermaid
sequenceDiagram
    participant U as Usuario
    participant V as View
    participant VW as Viewer
    participant P as Presenter
    participant M as Model

    U->>V: marca «Modo pintar» (PINTAR)
    V->>P: parar()
    U->>V: pulsa o arrastra sobre el fuego
    V->>VW: celdaX(x), celdaY(y)
    VW-->>V: celda bajo el ratón
    V->>P: encender(celdaX, celdaY)
    P->>M: encender(celdaX, celdaY)
    M->>M: synchronized (fire) { fire.encender(x, y) }
    V->>V: repintar = true
```

- `View` hereda de `MouseAdapter`, así solo sobrescribe `mousePressed` y `mouseDragged`. Los dos llaman a `prender(e)`, que no hace nada si la casilla no está marcada.
- `Viewer.celdaX()` y `celdaY()` deshacen la escala y el margen con los que se pintó la imagen, para pasar de píxel de la ventana a celda de la matriz.
- `Fire.encender(x, y)` pone a 255 un cuadrado de 7 × 7 celdas centrado en (x, y), sin salirse de la matriz.
- Como la simulación está parada, lo pintado se queda quieto. Al desmarcar la casilla, `cambiarModo()` llama a `presenter.iniciar()` y el calor empieza a subir y a apagarse como el de las chispas.
- Mientras la casilla está marcada se puede seguir usando Iniciar o la barra espaciadora: la simulación arranca y se sigue pudiendo pintar encima del fuego en marcha.

### Deslizadores

La `View` implementa también `ChangeListener`. Al mover cualquier deslizador:

```mermaid
sequenceDiagram
    participant U as Usuario
    participant CP as ControlPanel
    participant V as View
    participant P as Presenter
    participant M as Model

    U->>CP: mueve un deslizador
    CP->>V: stateChanged(e)
    V->>CP: getConfig()
    CP-->>V: Config(chispas, puntosFrios, enfriamiento, velocidad)
    V->>P: aplicarConfig(config)
    P->>P: validar(config)
    alt valores fuera de rango
        P->>V: mostrarError(mensaje)
    else valores correctos
        P->>M: aplicarConfig(config)
        M->>M: synchronized (fire) { fire.setAtributos(config) }
        M->>M: velocidad = config.velocidad()
    end
```

`stateChanged` no necesita distinguir qué deslizador se ha movido: en los cuatro casos hace lo mismo, leer los cuatro valores y enviarlos juntos.

Los deslizadores ya no dejan elegir valores fuera de rango, pero el presentador **valida igualmente**: es la capa que decide qué es correcto, y así seguiría funcionando si la vista cambiara (por ejemplo, a campos de texto).

---

## El algoritmo del fuego

El fuego se representa como una matriz `temperatures[height][width]` de enteros entre **0** (frío) y **255** (máximo calor). En cada paso del modelo (`Model.update()`) se ejecutan tres fases:

### 1. Generación de chispas — `sparksGeneration()`
En la **última fila** (la base del fuego), cada celda tiene una probabilidad de `sparksPercentage` % (40 % por defecto) de ponerse a 255.

### 2. Generación de puntos fríos — `coolPointsGeneration()`
En esa misma fila, cada celda tiene una probabilidad de `coolPointsPercentage` % (30 % por defecto) de ponerse a 0. Al mezclar chispas y puntos fríos la base queda irregular, y por eso las llamas tienen formas distintas.

### 3. Propagación hacia arriba — `updateFlames()`
Para cada celda que no esté en la última fila, su nueva temperatura es la media de ella misma y de las tres celdas que tiene debajo, menos un enfriamiento aleatorio entre 0 y `cooling`:

```
            [ actual ]                fila y
[ left ]   [ center ]   [ right ]     fila y+1
```

```java
nueva = max(0, (actual + left + center + right) / 4 - random(0..cooling))
```

- En los bordes laterales se reutiliza la celda del borde (`Math.max(x-1, 0)` y `Math.min(x+1, width-1)`) para no salirse del array.
- Al restar un valor aleatorio, el calor se pierde poco a poco al subir, así que las llamas se apagan con la altura. Cuanto mayor es `cooling`, **más bajas** son las llamas.
- Como se toma la media de las celdas vecinas, el calor también se reparte hacia los lados y las llamas se ven suaves.

`restartTemperatures()` pone todas las celdas a 0. Lo usa `Model.parar()` para apagar el fuego.

Las **3 últimas filas** no se pintan (`Render` dibuja `temperatures.length - 3` filas). Ahí están las chispas y los puntos fríos recién puestos, que se ven como una línea de puntos negros; el fuego se sigue calculando con ellas.

---

## La paleta de colores

`Palette` (en la vista) precalcula un array de **256 colores ARGB**, uno por temperatura, interpolando linealmente entre varios **puntos de control** (`ColorTargetDTO`). Cada paleta tiene además un **nombre** (el texto del selector) y un **color de acento** para la interfaz. Los puntos de la paleta clásica son:

| Temperatura | Alpha | R | G | B | Color |
|------------:|------:|----:|----:|----:|-------|
| 0   | 0   | 0   | 0   | 0   | Transparente (se ve el fondo oscuro del `Viewer`) |
| 20  | 255 | 224 | 58  | 0   | Rojo anaranjado |
| 80  | 255 | 255 | 208 | 32  | Amarillo |
| 255 | 255 | 255 | 255 | 255 | Blanco |

Entre cada par de puntos consecutivos `from → to`, para cada temperatura `t`:

```
ratio = (t - from.temperatura) / (to.temperatura - from.temperatura)   // 0..1
canal = round(from.canal + (to.canal - from.canal) * ratio)
```

Así, en cada fotograma `Render` solo tiene que consultar `colors[temperatura]`, sin hacer cálculos de color.

### Las tres paletas

| Paleta | Método | Temperatura 20 (R, G, B) | Temperatura 80 (R, G, B) | Acento (R, G, B) |
|--------|--------|--------------------------|--------------------------|------------------|
| Clásica | `createPaletteClasica()` | 224, 58, 0 | 255, 208, 32 | 255, 122, 26 |
| Azul | `createPaletteAzul()` | 0, 40, 180 | 0, 170, 255 | 0, 170, 255 |
| Verde | `createPaletteVerde()` | 0, 90, 20 | 60, 220, 40 | 60, 220, 40 |

Las tres empiezan transparentes (temperatura 0) y terminan en blanco (255). La rejilla de colores crea paletas con la misma forma mediante `Palette.crear(bajo, medio, alto, acento, nombre)`: transparente en 0, `bajo` en 20, `medio` en 80 y `alto` en 255. Para añadir otra basta con escribir un método parecido y agregar la paleta a la lista de `Main`. El primer punto debe estar en la temperatura 0 y el último en la 255 para cubrir todo el array.

---

## El aspecto de la interfaz

Todo lo relacionado con el aspecto está en el paquete `view`; el modelo y el presentador no saben nada de colores.

### Colores — `Tema`

Los colores están reunidos como constantes en una sola clase, así que para cambiar el aspecto solo hay que tocar un archivo.

| Constante | Color | Dónde se usa |
|-----------|-------|--------------|
| `FONDO_FUEGO` | `#0B0B0D` | Fondo del `Viewer` |
| `FONDO` | `#16171B` | Fondo de la ventana |
| `PANEL` | `#212329` | Fondo de los dos paneles y de los deslizadores |
| `BOTON` | `#2D3038` | Fondo de los botones y del selector |
| `BORDE` | `#3A3D47` | Parte sin rellenar de la barra de los deslizadores |
| `TEXTO` | `#ECECEF` | Texto de los botones, valores y números de los deslizadores |
| `TEXTO_SUAVE` | `#9A9DA8` | Nombres de las filas |
| `ACENTO` | `#FF7A1A` | Acento de la paleta clásica |

### Botones — `BotonRedondo`

Hereda de `JButton` y sobrescribe `paintComponent`, el método que Swing llama cada vez que pinta el componente. Primero dibuja un rectángulo redondeado con el color de fondo del botón y después llama a `super.paintComponent(g)`, que pinta el texto encima. En el constructor se desactivan el relleno, el borde y el recuadro de foco por defecto, y se hace no enfocable (`setFocusable(false)`) para que la barra espaciadora no lo pulse. La rejilla de colores usa también `BotonRedondo`, con el color en el fondo y sin texto.

### Deslizadores — `SliderRedondo`

Un `JSlider` delega su dibujo en otra clase (su *UI*). `SliderRedondo` hereda de `BasicSliderUI`, sobrescribe `paintTrack` y se asigna con `slider.setUI(...)`. Dibuja dos franjas de 6 píxeles centradas en `trackRect` (la zona reservada a la barra):

1. La barra completa en `Tema.BORDE`.
2. Encima, en el color de acento que recibe en el constructor, el tramo desde el inicio hasta el centro del tirador.

El tirador y las marcas son los de `BasicSliderUI`.

### Selector — `ComboOscuro`

Hereda de `BasicComboBoxUI` y cambia tres cosas:

- `createArrowButton()` devuelve una flecha con los colores del tema.
- `paintCurrentValue` y `paintCurrentValueBackground` pintan siempre como si no tuviera el foco, para que no aparezca el resaltado claro (a cambio, no se ve cuándo tiene el foco del teclado).
- `setAcento(color)` cambia el color de la opción señalada en la lista.

### Cambio de acento

El acento empieza siendo el de la primera paleta y cambia con el selector. `ControlPanel.setAcento` lo aplica a su título, a los deslizadores (con una `SliderRedondo` nueva) y al selector; `DataPanel.setAcento`, a su título.

---

## Hilos y sincronización

El programa usa tres hilos:

| Hilo | Dónde se crea | Qué hace | Frecuencia |
|------|---------------|----------|------------|
| **`Model-Fire`** | `Model.start()` | Si está `EN_MARCHA`: `update()` y `pasos++`. Después, `sleep(1000 / velocidad)` ms | ≈ `velocidad` vueltas/s (30 al empezar) |
| **`fire-view`** | `View.start()` | Si los pasos han cambiado o `repintar` está activado, pinta el fuego en el `Viewer`. Siempre cuenta los FPS y manda un `DataTask` al EDT. Después, `sleep(16 ms)` | ≈ 60 vueltas/s |
| **EDT** (Swing) | Swing | Ejecuta los botones, el selector, la rejilla y los atajos (`actionPerformed`), los deslizadores (`stateChanged`), el ratón (`mousePressed`, `mouseDragged`), `Viewer.paint()` y los `DataTask` | Cuando hay eventos |

Los dos hilos propios son **daemon**, así que no impiden que la JVM termine al cerrar la ventana.

Cómo se evita que un hilo lea datos a medio escribir:

- **`synchronized (fire)` en `Model`**
  - `fire` es el cerrojo común. Lo toman `update()` (modifica las temperaturas), `getTemperatures()` (las copia), `parar()` (las pone a 0), `encender()` (pinta con el ratón), `aplicarConfig()` (cambia los parámetros) y `getConfig()` (los lee).
  - Así la vista nunca recibe un fuego a medio actualizar, y mover un deslizador no puede cambiar los parámetros a mitad de un paso.
  - En `run()`, mirar el estado, llamar a `update()` y sumar el paso van dentro del mismo bloque, y `parar()` cambia el estado, apaga el fuego y pone los pasos a 0 también dentro de él. Antes `parar()` cambiaba el estado fuera del cerrojo: si el hilo del modelo ya había visto `EN_MARCHA`, hacía un paso más justo después de apagar el fuego, y quedaban chispas encendidas en la base aunque estuviera parado. Ahora o el paso termina antes de parar, o ve `PARADO` y no se hace.
  - En `getConfig()` los valores del fuego se leen dentro del mismo bloque, así que el `Config` devuelto nunca mezcla valores viejos y nuevos. La velocidad es un `volatile` aparte y se lee en el mismo momento.
- **`volatile` en `Model.estado`, `Model.pasos` y `Model.velocidad`**
  - Los escribe un hilo (el EDT al pulsar un botón o mover la velocidad, o `Model-Fire` al sumar pasos) y los leen otros.
  - `volatile` asegura que cada hilo vea siempre el último valor.
- **La copia ("foto") de las temperaturas**
  - `getTemperatures()` copia la matriz **fila a fila** (`original[i].clone()`). Clonar solo la matriz copiaría el array de filas, pero las filas seguirían siendo las mismas que modifica el modelo.
  - La vista trabaja con su copia y el modelo sigue con la original sin molestarse.
- **La imagen del fuego se reutiliza**
  - `Render.getImage()` solo crea la `BufferedImage` la primera vez (o si cambia el tamaño) y en cada fotograma la vuelve a rellenar. Solo la rellena el hilo `fire-view`.
  - Así no se crea una imagen de 320 × 197 en cada fotograma. A cambio, el EDT puede estar pintándola en el `Viewer` mientras `fire-view` ya la rellena con el paso siguiente: en el peor caso un fotograma mezcla dos pasos. Es solo visual y no se nota a esta velocidad.
  - El `Viewer` también reutiliza su buffer y solo lo crea de nuevo si cambia el tamaño de la ventana.
- **`volatile` en `Render.palette`**
  - `setPalette()` la escribe el EDT al usar el selector o la rejilla y `getImage()` la lee el hilo `fire-view`.
- **`volatile` en `View.repintar`**
  - Lo pone a `true` el EDT (paleta, color, ratón, modo pintar) y lo baja el hilo `fire-view` justo antes de dibujar, para no perder un aviso que llegue mientras dibuja.
- **`volatile` en `Viewer.image`**
  - `setImage()` lo escribe el hilo `fire-view` y `paint()` lo lee el EDT.
- **`DataTask` + `SwingUtilities.invokeLater`**
  - Los componentes de Swing (como los `JLabel` del `DataPanel`) solo se deben tocar desde el EDT.
  - Por eso `fire-view` no llama a `dataPanel.actualizar(...)` directamente: crea un `DataTask` con los datos de ese momento y se lo pasa a `invokeLater`, que lo ejecuta en el EDT.
  - `DataTask` guarda los datos en atributos `final`, así que el EDT ve exactamente los valores que había cuando se creó la tarea.

`Viewer` pinta con **doble buffer** (dibuja en una imagen en memoria y la vuelca de una vez) y sobrescribe `update(Graphics)` para llamar directamente a `paint()`. Así AWT no borra el fondo antes de cada repintado y se evita el parpadeo.

### Cálculo de los FPS

Se cuentan en el hilo `fire-view`, con tres variables locales de `run()`:

| Variable | Qué guarda |
|----------|------------|
| `contadorFrames` | Frames pintados en el segundo **actual**. Sube 1 en cada vuelta. |
| `inicioSegundo` | Cuándo empezó el segundo actual (`System.currentTimeMillis()`). |
| `fps` | Frames del segundo **anterior**, ya terminado. Es lo que se enseña. Empieza en 0. |

Cuando han pasado 1000 ms o más desde `inicioSegundo`, `fps` toma el valor del contador, el contador vuelve a 0 e `inicioSegundo` pasa a ser la hora actual. Así el número del panel solo cambia una vez por segundo. Sale algo menos de 60, porque a los 16 ms de `sleep` se suma lo que tarda cada vuelta en pintar.

---

## Referencia de clases

### `Main`
Punto de entrada. Define el tamaño (`width` = 320, `height` = 200), crea `Model(width, height)`, la lista de paletas, `View(palettes)` y `Presenter(model, view)`, y llama a `presenter.start()`. No usa lambdas.

### Paquete `config`

#### `Estado`
`enum` con `EN_MARCHA`, `EN_PAUSA` y `PARADO`.

#### `Config`
`record Config(int chispas, int puntosFrios, int enfriamiento, int velocidad)`: los cuatro parámetros juntos. Tiene las constantes de los límites:

| Constantes | Rango |
|------------|-------|
| `CHISPAS_MIN`, `CHISPAS_MAX` | 0–100 |
| `PUNTO_FRIO_MIN`, `PUNTO_FRIO_MAX` | 0–100 |
| `ENFRIAMIENTO_MIN`, `ENFRIAMIENTO_MAX` | 0–10 |
| `VELOCIDAD_MIN`, `VELOCIDAD_MAX` | 1–100 (pasos por segundo) |

Las usan los deslizadores del `ControlPanel` y la validación del `Presenter`, así los límites están escritos en un solo sitio.

### Paquete `model`

#### `IModel`
| Método | Descripción |
|--------|-------------|
| `void start()` | Lanza el hilo de la simulación. |
| `void update()` | Avanza un paso la simulación. |
| `int[][] getTemperatures()` | Devuelve una copia de la matriz de temperaturas. |
| `void iniciar()` / `void pausar()` | Cambian el estado a `EN_MARCHA` / `EN_PAUSA`. |
| `void parar()` | Estado `PARADO`, temperaturas y pasos a 0. |
| `Estado getEstado()` | Estado actual. |
| `int getPasos()` | Pasos simulados desde el último Parar. |
| `void aplicarConfig(Config)` | Cambia los parámetros del fuego y la velocidad. |
| `Config getConfig()` | Parámetros actuales del fuego y velocidad. |
| `int getWidth()` / `int getHeight()` | Tamaño de la matriz, sin copiarla. |
| `void encender(int x, int y)` | Enciende las celdas alrededor de (x, y). |

#### `Model` (implementa `IModel`, `Runnable`)
- Recibe el ancho y el alto en el constructor, crea con ellos su `Fire` y empieza en estado `PARADO`.
- `start()` lanza el hilo daemon `Model-Fire`.
- `run()` es un bucle infinito: dentro de `synchronized (fire)`, si el estado es `EN_MARCHA` llama a `update()` y suma un paso; después, fuera del bloque, duerme `1000 / velocidad` ms (33 ms con la velocidad inicial de 30). Termina si el hilo se interrumpe.
- `update()` ejecuta chispas → puntos fríos → propagación, todo dentro de `synchronized (fire)`.
- `getTemperatures()` copia la matriz fila a fila dentro de `synchronized (fire)`.
- `parar()` cambia el estado, apaga el fuego y pone los pasos a 0 dentro de `synchronized (fire)`.
- `aplicarConfig()`, `getConfig()` y `encender()` usan también `synchronized (fire)`. `aplicarConfig()` guarda además la velocidad en su campo `volatile`.
- `getWidth()` y `getHeight()` devuelven el tamaño de `fire`, que no cambia.

#### `Fire`
Guarda la matriz de temperaturas y los parámetros, e implementa el algoritmo.

| Miembro | Descripción |
|---------|-------------|
| `sparksPercentage` (40) | Probabilidad (%) de chispa en cada celda de la base. |
| `coolPointsPercentage` (30) | Probabilidad (%) de punto frío en cada celda de la base. |
| `cooling` (1) | Enfriamiento aleatorio máximo por paso (se resta `0..cooling`). |
| `sparksGeneration()` | Pone chispas (255) en la última fila. |
| `coolPointsGeneration()` | Pone puntos fríos (0) en la última fila. |
| `updateFlames()` | Propaga el calor hacia arriba (ver algoritmo). |
| `restartTemperatures()` | Pone todas las temperaturas a 0. |
| `setAtributos(Config)` | Cambia los tres parámetros del fuego (la velocidad la guarda `Model`). |
| `encender(x, y)` | Pone a 255 las celdas de un cuadrado de 7 × 7 centrado en (x, y), sin salirse de la matriz. |
| `getSparksPercentage()`, `getCoolPointsPercentage()`, `getCooling()` | Getters de los parámetros. |
| `getTemperatures()`, `getWidth()`, `getHeight()` | Getters de la matriz. |

### Paquete `presenter`

#### `IPresenter`
| Método | Descripción |
|--------|-------------|
| `void start()` | Arranca la aplicación. |
| `void iniciar()` / `void pausar()` / `void parar()` | Órdenes de los botones. |
| `int[][] getTemperatures()` | Pasa las temperaturas del modelo a la vista. |
| `void aplicarConfig(Config)` | Valida y aplica la configuración. |
| `Estado getEstado()`, `int getPasos()`, `Config getConfig()` | Datos para el `DataPanel`. |
| `int getWidth()`, `int getHeight()` | Tamaño del fuego, para dimensionar el canvas. |
| `void encender(int x, int y)` | Pinta con el ratón en el modo pintar. |

#### `Presenter` (implementa `IPresenter`)
- `start()`: `view.setPresenter(this)` → `model.start()` → `view.start()`.
- `pausar()`: si el modelo está `PARADO` no hace nada; si no, `model.pausar()`.
- `aplicarConfig(config)`: llama a `validar(config)`. Si devuelve un mensaje, `view.mostrarError(mensaje)`; si devuelve `null`, `model.aplicarConfig(config)`.
- `validar(Config)` (privado): comprueba los cuatro valores contra las constantes de `Config` y devuelve el mensaje del primer error (por ejemplo, «La velocidad no puede ser menor que 1 o mayor que 100»), o `null` si todo es correcto.
- El resto de métodos delegan en el modelo.

### Paquete `view`

#### `IView`
| Método | Descripción |
|--------|-------------|
| `void setPresenter(IPresenter)` | Inyecta el presentador. |
| `void start()` | Muestra la ventana y arranca el refresco. |
| `void mostrarError(String)` | Muestra un mensaje de error (`JOptionPane`). |

#### `View` (extiende `MouseAdapter`; implementa `IView`, `Runnable`, `ActionListener`, `ChangeListener`)
- Recibe la lista de paletas en el constructor, crea su `Render` con la primera, aplica su acento a los paneles y pasa la lista al `ControlPanel`.
- Crea un `JFrame` ("Fire Animation", `EXIT_ON_CLOSE`) con un `GridBagLayout` de dos columnas:

  | Componente | `gridx` | `gridy` | `gridheight` | Se estira |
  |------------|:-------:|:-------:|:------------:|-----------|
  | `ControlPanel` | 0 | 0 | 1 | Solo a lo ancho, pegado arriba |
  | `DataPanel` | 0 | 1 | 1 | Ocupa lo que sobra abajo |
  | `Viewer` | 1 | 0 | 2 | En las dos direcciones, ocupa todo el alto |

- El panel contenedor usa el color de fondo `Tema.FONDO`.
- Usa los `actionCommand` de la clase `Acciones` (con `import static`).
- Registra Esc (`PARAR`) y Espacio (`ALTERNAR`) en el `JRootPane` con `registerKeyboardAction`.
- `setPresenter()` guarda el presentador, se registra como listener de los controles, coloca los deslizadores con `presenter.getConfig()`, se registra como listener de los deslizadores y escucha el ratón sobre el `Viewer`.
- `start()` dimensiona el canvas con `presenter.getWidth()` y `getHeight()`, muestra la ventana y lanza el hilo `fire-view`.
- `run()`, en cada vuelta: si los pasos han cambiado desde el último dibujo o `repintar` está activado, pinta el fuego en el `Viewer`; después cuenta los FPS, manda un `DataTask` con `invokeLater` y duerme `FRAME_MS = 16` ms. Así no se dibuja dos veces el mismo paso.
- `actionPerformed()` llama al presentador según el `actionCommand`; con `PALETA` cambia la paleta del `Render` y el acento de los paneles, con `COLOR` llama a `aplicarColor()`, con `ALTERNAR` a `alternarMarcha()` y con `PINTAR` a `cambiarModo()`.
- `aplicarColor(boton)` (privado) crea una paleta con el color del botón y la aplica como el selector.
- `alternarMarcha()` (privado) pausa si está `EN_MARCHA` y, si no, inicia.
- `cambiarModo()` (privado) para la simulación al marcar el modo pintar y la inicia al desmarcarlo.
- `mousePressed()` y `mouseDragged()` llaman a `prender(e)` (privado), que en el modo pintar pasa la celda bajo el ratón a `presenter.encender()` y pide repintar.
- `stateChanged()` llama a `presenter.aplicarConfig(controlPanel.getConfig())`.

#### `ControlPanel` (extiende `JPanel`)
- Borde con título "Panel de Control" y `GridBagLayout`. Un contador `fila` indica dónde va la siguiente fila.
- `addBotones()` añade un subpanel con ▶ Iniciar, ⏸ Pausar y ⏹ Parar, que son de tipo `BotonRedondo`.
- `addFila(texto, componente)` añade una fila con una etiqueta y un componente. Hay cuatro deslizadores (`JSlider` con los límites de `Config`): chispas, puntos fríos, enfriamiento y velocidad.
- Debajo del selector va la fila "Colores", con la rejilla de 16 `BotonRedondo` de 32 × 32, y la fila "Modo pintar", con un `JCheckBox`.
- `setActionListener(listener)` pone el `actionCommand` de `Acciones` a cada control y registra el listener en los tres botones, el selector, los 16 colores y la casilla.
- Recibe la lista de paletas en el constructor y rellena con ella un `JComboBox<Palette>` en la fila "Paleta".
- `getPalette()` devuelve la paleta elegida.
- `setAcento(color)` cambia el color del título, de los deslizadores y del selector.
- `setChangeListener(listener)` registra el listener en los cuatro deslizadores.
- `isModoPintar()` dice si la casilla está marcada.
- El selector y la casilla tienen `setFocusable(false)`, como los botones, para que la barra espaciadora no los active.
- `setConfig(config)` coloca los deslizadores en los valores del `Config`.
- `getConfig()` devuelve un `Config` con los valores de los deslizadores.
- `estilarBoton(boton)` y `estilarSlider(slider)` (privados) aplican los colores del tema a un botón y la `SliderRedondo` a un deslizador; `estilarCombo()` hace lo mismo con el selector.
- Los deslizadores de chispas y puntos fríos tienen un ancho preferido de 300 píxeles para que sus números no queden juntos; el `GridBagLayout` estira los de enfriamiento y velocidad al mismo ancho.

#### `DataPanel` (extiende `JPanel`)
- Borde con título "Panel de Datos". Igual que el `ControlPanel`, usa un contador `fila` y `addFila(texto, componente)`.
- Cada fila tiene el nombre fijo a la izquierda y un `JLabel` con el valor a la derecha (`estadoLabel`, `pasosLabel`, `fpsLabel`, `chispasLabel`, `puntosFriosLabel`, `enfriamientoLabel`, `velocidadLabel`). Chispas y puntos fríos se muestran con `%`.
- `actualizar(Estado, int pasos, int fps, Config)` cambia el texto de las etiquetas de valor. Solo se debe llamar desde el EDT.
- Usa los colores de `Tema` (nombres en `TEXTO_SUAVE` y valores en `TEXTO`) y `setAcento(color)` cambia el color del título.
- `nombreEstado(Estado)` (privado) traduce el estado a un texto legible: "En marcha", "En pausa" o "Parado".

#### `DataTask` (implementa `Runnable`)
- Recibe en el constructor el `DataPanel` y los datos (estado, pasos, FPS y `Config`) y los guarda en atributos `final`.
- `run()` llama a `dataPanel.actualizar(...)`. Se ejecuta en el EDT a través de `SwingUtilities.invokeLater`.

#### `Viewer` (extiende `Canvas`)
- `setImage(BufferedImage)` guarda la imagen (campo `volatile`) y llama a `repaint()`.
- `paint(Graphics)` no hace nada si aún no hay imagen o el canvas mide 0. Si no, pinta con doble buffer: fondo `Tema.FONDO_FUEGO`, fuego escalado y volcado del buffer a pantalla. El buffer se reutiliza mientras el canvas no cambie de tamaño.
- El fuego se escala **sin deformarlo**: `escala = max(anchoCanvas / anchoImagen, altoCanvas / altoImagen)`. Con `max` la imagen cubre todo el canvas y lo que sobra por un lado queda fuera, centrado (`margenIzq`, `margenSup`), así que no aparecen barras.
- `celdaX(pixelX)` y `celdaY(pixelY)` hacen la cuenta al revés, `(pixel - margen) / escala`, para saber qué celda hay bajo el ratón.
- `update(Graphics)` llama directamente a `paint()` para evitar el parpadeo.

#### `Tema`
Clase `final` con constructor privado: solo contiene las constantes `Color` de la interfaz (ver [El aspecto de la interfaz](#el-aspecto-de-la-interfaz)).

#### `BotonRedondo` (extiende `JButton`)
- El constructor recibe el texto, desactiva el relleno, el borde y el recuadro de foco por defecto, y lo hace no enfocable.
- `paintComponent(Graphics)` dibuja el fondo redondeado y después el texto.

#### `SliderRedondo` (extiende `BasicSliderUI`)
- El constructor recibe el `JSlider` que va a dibujar y el color del tramo relleno.
- `paintTrack(Graphics)` pinta la barra fina y el tramo relleno hasta el tirador.

#### `ComboOscuro` (extiende `BasicComboBoxUI`)
- Dibuja la flecha, el valor elegido y los colores de la lista del selector (ver [El aspecto de la interfaz](#el-aspecto-de-la-interfaz)).

#### `Render`
- Recibe la primera `Palette` en el constructor; `setPalette()` la cambia en marcha.
- `getImage(int[][] temperatures)` rellena una `BufferedImage` `TYPE_INT_ARGB` del ancho de la matriz y 3 filas menos de alto (sin la base) con `palette.color(temperatura)`. La imagen solo se crea la primera vez o si cambia el tamaño.

#### `Palette`
- `Palette(List<ColorTargetDTO> targets, Color acento, String nombre)` construye la tabla de 256 colores interpolando entre los puntos de control.
- `int color(int temperatura)` devuelve el color ARGB empaquetado en un `int`.
- `static Palette createPaletteClasica()`, `createPaletteAzul()` y `createPaletteVerde()` crean las tres paletas.
- `static Palette crear(bajo, medio, alto, acento, nombre)` crea una paleta con esos colores en las temperaturas 20, 80 y 255. La usa la rejilla de colores.
- `getAcento()` devuelve el color de interfaz de la paleta.
- `toString()` devuelve el nombre, que es lo que muestra el selector.
- `mix(v1, v2, ratio)` hace la interpolación lineal de un canal.

#### `Acciones`
Clase `final` con constructor privado y las constantes de los `actionCommand`: `INICIAR`, `PAUSAR`, `PARAR`, `PALETA`, `ALTERNAR`, `COLOR` y `PINTAR`. Las usan `ControlPanel`, al etiquetar los controles, y `View`, en el `switch` y en los atajos de teclado.

#### `ColorTargetDTO`
Objeto inmutable con `temperatura`, `alpha`, `red`, `green` y `blue`. Representa un punto de control de la paleta.

---

## Parámetros

Se cambian desde la ventana, moviendo los deslizadores (la paleta, con su selector):

| Parámetro | Atributo en `Fire` | Por defecto | Rango | Efecto al aumentarlo |
|-----------|--------------------|:-----------:|:-----:|----------------------|
| Chispas | `sparksPercentage` | 40 % | 0–100 | Fuego más intenso y denso. |
| Puntos fríos | `coolPointsPercentage` | 30 % | 0–100 | Base más irregular y fuego más débil. |
| Enfriamiento | `cooling` | 1 | 0–10 | Llamas más bajas (se enfrían antes). |
| Velocidad | `velocidad` (en `Model`) | 30 | 1–100 | Más pasos por segundo: el fuego se mueve más deprisa. |

Fijos en el código:

| Parámetro | Clase | Valor | Efecto al aumentarlo |
|-----------|-------|-------|----------------------|
| `width`, `height` | `Main` | 320 × 200 | Más resolución (y más coste de CPU). |
| `FRAME_MS` | `View` | 16 ms | Menos refrescos por segundo (menos FPS). |
| Puntos de control | `Palette.createPalette...()` y `Palette.crear()` | transparente → dos colores → blanco | Cambia los colores del fuego. |
| Radio del pincel | `Fire.encender()` | 3 (cuadrado de 7 × 7) | Pinta más grueso. |
| Filas ocultas | `Render.getImage()` | 3 | Recorta más base. |
| Colores | `Tema` | tema oscuro con acento naranja | Cambia el aspecto de la interfaz. |
