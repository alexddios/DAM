# Unidad 1: Ejercicio 3 - Servidor de puntuaciones (Java Sockets + MVP)

Esta práctica es un **ranking de puntuaciones en red**: un servidor guarda las 10 mejores y un cliente con ventana Swing las pide y envía otras nuevas. Se comunican con **sockets TCP** y un protocolo de texto. Hay dos versiones del servidor, una **secuencial** y otra **multihilo**, para ver la diferencia.

En este documento se explica lo necesario para entender el ejercicio y después se recorre el programa clase por clase:

- Qué hace el programa
- Arquitectura
- Servidor de puntuaciones UML
- Sockets y protocolo
- Hilos aplicados
- Funcionamiento
- Recorrido por clases
- Compilar y ejecutar
- Pruebas

## Qué hace el programa

- El servidor escucha en el **puerto 1234** y guarda las **10 mejores puntuaciones**, de mayor a menor.
- Las puntuaciones se conservan en el fichero **`scores.txt`**.
- El cliente se conecta al abrirse. El botón **Get Scores** muestra el ranking.
- Para enviar una puntuación se escriben el nombre y los puntos y se pulsa **Enter en el campo Puntuación**. Después la lista se refresca sola.
- El cliente valida los datos: nombre no vacío y sin `&`, y puntuación entera.
- Al cerrar la ventana se despide del servidor.

## Arquitectura

Son dos módulos independientes: cada uno se compila y se ejecuta por separado.

```
e03-basic-score-server/
├── scores.txt                      → puntuaciones guardadas
├── Servidor/src/
│   ├── server/
│   │   ├── ScoreServer.java        → servidor secuencial
│   │   ├── ThreadScoreServer.java  → servidor multihilo: acepta conexiones
│   │   └── ThreadScoreHandler.java → hilo que atiende a un cliente
│   ├── model/
│   │   ├── HighScores.java         → el ranking
│   │   └── ScoreInfo.java          → una entrada del ranking
│   └── util/
│       ├── FicheroEntrada.java     → leer líneas
│       └── FicheroSalida.java      → escribir líneas
└── Cliente/src/
    ├── Main.java                   → crea modelo, vista y presentador
    ├── model/                      → IModel, Model (sockets), ScoreInfo
    ├── presenter/                  → IPresenter, Presenter
    └── view/                       → IView, View, ControlPanel, DataPanel
```

El **cliente usa MVP**: la vista y el modelo nunca se hablan; todo pasa por el presentador y por las interfaces `IModel`, `IView` e `IPresenter`. `Main` crea el modelo y la vista y se los inyecta al presentador.

`ScoreInfo` está repetido en los dos módulos porque cada uno es independiente: lo único que comparten es el **protocolo**.

## Servidor de puntuaciones UML

### Cliente

```mermaid
---
config:
  class:
    hideEmptyMembersBox: true
---
classDiagram
    direction TB
    class IView { <<interface>> }
    class IModel { <<interface>> }
    class WindowListener { <<interface>> }
    class ScoreInfo { <<record>> }
    class ActionListener { <<interface>> }
    class Main
    class IPresenter { <<interface>> }

    Main ..> Presenter
    IPresenter <|.. Presenter
    Presenter --> IView
    WindowListener <|.. View
    Main ..> Model
    Presenter ..> ScoreInfo
    IModel <|.. Model
    View <.. Main
    ScoreInfo <.. Model
    DataPanel --* View
    ControlPanel --* View
    IView <|.. View
    Presenter --> IModel
    View --> IPresenter
    View ..|> ActionListener
```

### Servidor

```mermaid
---
config:
  class:
    hideEmptyMembersBox: true
---
classDiagram
    direction BT
    class ScoreInfo { <<record>> }
    class Runnable { <<interface>> }

    HighScores ..> FicheroEntrada
    HighScores *-- ScoreInfo
    HighScores ..> FicheroSalida
    ThreadScoreServer *-- HighScores
    ThreadScoreHandler --> HighScores
    Runnable <|.. ThreadScoreHandler
    ThreadScoreHandler <.. ThreadScoreServer
    ScoreServer *-- HighScores
```

|Flecha|Significado|Ejemplo|
|---|---|---|
|`<\|..`|**Implementa** una interfaz|`Model` implementa `IModel`|
|`*--`|**Contiene**: crea y guarda|`View` crea sus paneles|
|`-->`|**Guarda una referencia**|`ThreadScoreHandler` guarda el `HighScores` compartido|
|`..>`|**Usa**, pero no la guarda|`HighScores` usa los ficheros|

## Sockets y protocolo

Un **socket** es un extremo de una conexión de red.

- **`ServerSocket`** (servidor): ocupa un puerto y **`accept()`** se queda esperando hasta que llega un cliente. Devuelve un `Socket` para hablar con él.
- **`Socket`** (cliente): `new Socket(host, puerto)` se conecta al servidor.
- Sobre el socket se montan un **`BufferedReader`** para leer líneas y un **`PrintWriter`** con *autoflush* para enviarlas al momento.
- **`readLine()`** es **bloqueante**: espera hasta recibir una línea. Devuelve `null` si el otro lado cierra la conexión.

### Mensajes

Cada mensaje es **una línea de texto**, y `&` separa los datos.

| El cliente envía | El servidor |
|---|---|
| `get` | Responde `HIGH$$ ana & 50 & luis & 30 & ` |
| `score ana & 50 & ` | Añade la puntuación. No responde |
| `bye` | Cierra la conexión |
| Cualquier otra cosa | La ignora |

## Hilos aplicados

| Programa | Hilo | Qué hace |
|---|---|---|
| `ScoreServer` | main | Acepta un cliente y lo atiende hasta que se va. |
| `ThreadScoreServer` | main | Solo acepta conexiones y crea un hilo por cliente. |
| `ThreadScoreServer` | uno por cliente (`ThreadScoreHandler`) | Atiende los mensajes de su cliente. |
| Cliente | EDT (Swing) | Atiende los botones y **hace las llamadas de red**. |

### Secuencial frente a multihilo

| | `ScoreServer` | `ThreadScoreServer` |
|---|---|---|
| Clientes atendidos a la vez | 1 | Varios |
| Un segundo cliente | Espera sin respuesta hasta que se va el primero | Se atiende al momento |
| Datos compartidos | No hay concurrencia | `HighScores`, protegido con `synchronized` |

En el cliente las llamadas de red se hacen en el EDT. Con el servidor secuencial ocupado, el segundo cliente que pida la lista **se queda con la ventana congelada** hasta que el primero se cierre.

### `synchronized` en `HighScores`

Todos los hilos usan **el mismo objeto**. `addScore(ScoreInfo)`, `guardarScores()` y `toString()` son `synchronized`: solo un hilo a la vez puede estar en ellos, así que ninguno lee la lista mientras otro la modifica.

## Funcionamiento

### El viaje de una puntuación

```mermaid
sequenceDiagram
    participant V as View
    participant P as Presenter
    participant M as Model
    participant S as Servidor
    participant H as HighScores

    V->>P: enviar()
    P->>V: leerNombre() y leerPuntuacion()
    P->>P: valida los datos
    P->>M: enviarPuntuacion(score)
    M->>S: score ana & 50 &
    S->>H: addScore(texto)
    P->>M: pedirPuntuaciones()
    M->>S: get
    S->>H: toString()
    S-->>M: HIGH$$ ana & 50 &
    M-->>P: lista de ScoreInfo
    P->>V: mostrarPuntuaciones(texto)
```

### Cuándo se guarda

El fichero se escribe **cuando un cliente se desconecta**. Si el servidor se detiene con un cliente todavía conectado, las puntuaciones nuevas que no se hayan guardado se pierden.

`scores.txt` se busca en la **carpeta desde la que se ejecuta** el servidor. Si no existe, el servidor muestra el aviso y empieza con la lista vacía.

## Recorrido por clases

Primero el servidor y después el cliente, de abajo hacia arriba. Se omiten los `import` y los comentarios Javadoc.

---

### ScoreInfo

Una entrada del ranking. Es un **`record`**: sus datos no cambian. Su `toString()` ya devuelve el formato del protocolo.

```java
package model;

public record ScoreInfo(String nombre, int puntos) {

    @Override
    public String toString() {
        return String.format("%s & %d & ", nombre, puntos);
    }
}
```

---

### FicheroEntrada

Lee un fichero línea a línea. Si no se pudo abrir, `leerLinea()` devuelve `null` y `cerrar()` no hace nada.

```java
package util;

public class FicheroEntrada {

    private final String nombre;
    private FileReader fichero;
    private BufferedReader lector;

    public FicheroEntrada(String nombre) {
        this.nombre = nombre;
    }

    public void abrir() {
        try {
            fichero = new FileReader(nombre);
            lector = new BufferedReader(fichero);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public String leerLinea() {
        if (lector == null) {
            return null;
        }
        String res = null;
        try {
            res = lector.readLine();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        return res;
    }

    public void cerrar() {
        if (lector == null) {
            return;
        }
        try {
            lector.close();
            fichero.close();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } finally {
            try {
                fichero.close();
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

}
```

---

### FicheroSalida

Escribe líneas en un fichero. `abrir(false)` lo sobrescribe y `abrir(true)` añade al final.

```java
package util;

public class FicheroSalida {

    private final String nombre;
    private FileWriter fichero;
    private BufferedWriter escritor;

    public FicheroSalida(String nombre) {
        this.nombre = nombre;
    }

    public void abrir(boolean anadir) {
        try {
            fichero = new FileWriter(nombre, anadir);
            escritor = new BufferedWriter(fichero);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void escribirLinea(String linea) {
        try {
            escritor.write(linea);
            escritor.newLine();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void cerrar() {
        try {
            escritor.close();
            fichero.close();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } finally {
            try {
                fichero.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
```

---

### HighScores

El ranking del servidor.

```java
package model;

public class HighScores {
    private final List<ScoreInfo> scores;
    private static final int MAX = 10;
    private static final String RUTA = "scores.txt";

    public HighScores(){
        this.scores = new ArrayList<>();
        cargarScores();
    }

    public synchronized void addScore(ScoreInfo score){
        int pos = scores.size();
        for (int i = 0; i < scores.size(); i++) {
            if (scores.get(i).puntos() < score.puntos()){
                pos =i;
                break;
            }

        }
        scores.add(pos,score);
        if (scores.size()> MAX){
            scores.removeLast();
        }
    }

    public void addScore(String linea){
        try {
            String [] trozos = linea.split("&");
            String nombre = trozos[0].trim();
            int puntos = Integer.parseInt(trozos[1].trim());
            addScore(new ScoreInfo(nombre,puntos));
        }catch (NumberFormatException | ArrayIndexOutOfBoundsException e){
            System.out.printf("Línea ignorada: %s%n",linea);
        }

    }

    public synchronized void guardarScores(){
        FicheroSalida f = new FicheroSalida(RUTA);
        f.abrir(false);
        for (ScoreInfo s : scores){
            f.escribirLinea(s.nombre()+"&"+s.puntos());
        }
        f.cerrar();
    }

    public void cargarScores(){
        FicheroEntrada f = new FicheroEntrada(RUTA);
        f.abrir();
        String linea = f.leerLinea();
        while (linea != null){
            addScore(linea);
            linea = f.leerLinea();
        }
        f.cerrar();
    }

    @Override
    public synchronized String toString() {
        StringBuilder sb = new StringBuilder("HIGH$$ ");
        for (ScoreInfo s : scores){
            sb.append(s);
        }
        return sb.toString();
    }
}
```

- **`addScore(ScoreInfo)`**: busca la primera puntuación menor e inserta delante. En un empate, la nueva queda detrás. Si hay más de 10, quita la última.
- **`addScore(String)`**: trocea el texto por `&`. Si el formato es incorrecto, lo avisa y lo ignora.
- **`guardarScores()`** y **`cargarScores()`**: una puntuación por línea, `nombre&puntos`.
- **`toString()`**: monta la respuesta del `get`.

---

### ScoreServer

El servidor **secuencial**.

```java
package server;

public class ScoreServer {
    private final HighScores hs;
    private static final int PORT = 1234;

    public ScoreServer() {
        hs = new HighScores();
        try {
            ServerSocket serverSock = new ServerSocket(PORT);
            Socket clientSock;
            BufferedReader in;
            PrintWriter out;

            while (true) {
                System.out.println("Esperando al cliente...");
                clientSock = serverSock.accept();
                System.out.printf("Conexión del cliente desde %s %n", clientSock.getInetAddress().getHostAddress());

                // Streams sobre el socket: leer líneas y escribir líneas (autoFlush = true)
                in = new BufferedReader(new InputStreamReader(clientSock.getInputStream()));
                out = new PrintWriter(clientSock.getOutputStream(), true);
                processClient(in, out);

                clientSock.close();
                System.out.println("Conexión con el cliente cerrada");
                hs.guardarScores();   // copia de seguridad tras cada cliente, como en el libro
            }
        } catch (IOException e) {
            System.out.println(e);
        }

    }

    private void processClient(BufferedReader in, PrintWriter out) {
        String line;
        boolean done = false;
        try {
            while (!done) {
                if ((line = in.readLine()) == null)
                    done = true;
                else {
                    System.out.println("Client msg: " + line);
                    if (line.trim().equals("bye"))
                        done = true;
                    else
                        doRequest(line, out);
                }
            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    private void doRequest(String line, PrintWriter out) {
        if (line.trim().toLowerCase().equals("get")) {
            System.out.println("Processing 'get'");
            out.println(hs.toString());
        } else if ((line.length() >= 6) && // "score"
                (line.substring(0, 5).toLowerCase().equals("score"))) {
            System.out.println("Processing 'score'");
            hs.addScore(line.substring(5));   // de "score ana & 50 &" queda " ana & 50 &"
        } else
            System.out.println("Ignoring input line");
    }

    static void main() {
        new ScoreServer();
    }
}
```

- El constructor ocupa el puerto y repite: `accept()` → atender → cerrar → guardar.
- Mientras está en **`processClient`** no vuelve a `accept()`: por eso solo atiende a uno.
- **`doRequest`** distingue `get` y `score`. `line.substring(5)` quita la palabra `score`.

---

### ThreadScoreHandler

El trabajo de un hilo: atender a **un cliente**.

```java
package server;

public class ThreadScoreHandler implements Runnable{
    private final Socket socket;
    private final HighScores hs;

    public ThreadScoreHandler(Socket socket, HighScores hs){
        this.socket = socket;
        this.hs = hs;
    }

    @Override
    public void run(){
        try{
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);

            processClient(in,out);

            socket.close();
            hs.guardarScores();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private void processClient(BufferedReader in, PrintWriter out) {
        String line;
        boolean done = false;
        try {
            while (!done) {
                if ((line = in.readLine()) == null)
                    done = true;
                else {
                    System.out.println("Client msg: " + line);
                    if (line.trim().equals("bye"))
                        done = true;
                    else
                        doRequest(line, out);
                }
            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    private void doRequest(String line, PrintWriter out) {
        if (line.trim().toLowerCase().equals("get")) {
            System.out.println("Processing 'get'");
            out.println(hs.toString());
        } else if ((line.length() >= 6) && // "score"
                (line.substring(0, 5).toLowerCase().equals("score"))) {
            System.out.println("Processing 'score'");
            hs.addScore(line.substring(5));
        } else
            System.out.println("Ignoring input line");
    }
}
```

- Hace lo mismo que `ScoreServer` con un cliente, dentro de **`run()`**.
- Recibe el `HighScores` **compartido** en el constructor.

---

### ThreadScoreServer

El servidor **multihilo**.

```java
package server;

public class ThreadScoreServer {
    private final HighScores hs;
    private final int PORT = 1234;

    public ThreadScoreServer(){
        hs = new HighScores();
        try {
            ServerSocket serverSock = new ServerSocket(PORT);
            Socket clientSock;
            while (true){
                System.out.println("Esperando al cliente...");
                clientSock = serverSock.accept();
                // start() crea un hilo nuevo que ejecuta run(); run() a secas se ejecutaría en este mismo hilo
                new Thread(new ThreadScoreHandler(clientSock,hs)).start();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void main(String[] args) {
        new ThreadScoreServer();
    }
}
```

- Crea **un solo** `HighScores`.
- Por cada cliente hace `new Thread(...).start()` y vuelve enseguida a `accept()`.

---

### IModel

```java
package model;

public interface IModel {
    List<ScoreInfo> pedirPuntuaciones() throws IOException;

    void enviarPuntuacion(ScoreInfo score) throws IOException;

    void conectarse() throws IOException;

    void despedirse() throws IOException;
}
```

Los errores de red suben como `IOException` y los gestiona el presentador.

---

### Model

La única clase del cliente que usa sockets y conoce el protocolo.

```java
package model;

public class Model implements IModel{
    private static final int PORT = 1234;
    private final String host;   // IP o nombre del ordenador donde corre el servidor

    private Socket sock;
    private BufferedReader in;   // para leer líneas que envía el servidor
    private PrintWriter out;     // para enviar líneas al servidor

    public Model(String host) {
        this.host = host;
    }

    @Override
    public List<ScoreInfo> pedirPuntuaciones() throws IOException {
        comprobarConexion();
        List<ScoreInfo> res = new ArrayList<>();
        out.println("get");
        String linea = in.readLine();

        // null significa que el servidor ha cerrado la conexión
        if (linea == null) {
            throw new IOException("Se ha perdido la conexión con el servidor");
        }
        if (!linea.startsWith("HIGH$$")) {
            throw new IOException("Respuesta inesperada del servidor: " + linea);
        }
        String datos = linea.substring(6).trim();   // "HIGH$$" tiene 6 caracteres
        String [] trozos = datos.split("&");
        for (int i = 0; i+1 < trozos.length; i+=2){
            String nombre = trozos[i].trim();
            int puntos = Integer.parseInt(trozos[i+1].trim());
            res.add(new ScoreInfo(nombre,puntos));
        }
        return res;
    }

    @Override
    public void enviarPuntuacion(ScoreInfo score) throws IOException {
        comprobarConexion();
        out.println("score "+score);
    }

    @Override
    public void conectarse() throws IOException {
        sock = new Socket(host,PORT);
        in = new BufferedReader(new InputStreamReader(sock.getInputStream()));
        out = new PrintWriter(sock.getOutputStream(),true);
    }

    @Override
    public void despedirse() throws IOException {
        if (out == null){
            return;
        }
        out.println("bye");
        sock.close();

    }

    private void comprobarConexion() throws IOException{
        if (out == null) {
            throw new IOException("No hay conexión con el servidor");
        }
    }
}
```

- **`pedirPuntuaciones()`**: envía `get`, comprueba la respuesta y lee los trozos de dos en dos (nombre, puntos).
- **`conectarse()`**: una sola conexión que se mantiene hasta cerrar la ventana.
- **`comprobarConexion()`**: sin conexión lanza `IOException` en vez de un `NullPointerException`.

El `ScoreInfo` del cliente es igual que el del servidor.

---

### IPresenter

```java
package presenter;

public interface IPresenter {
    void getScores();

    void enviar();

    void cerrar();
}
```

---

### Presenter

```java
package presenter;

public class Presenter implements IPresenter{
    private final IView view;
    private final IModel model;

    public Presenter(IModel model, IView view){
        this.view = view;
        this.model = model;
        this.view.setPresenter(this);
        try {
            model.conectarse();
        } catch (IOException e) {
            view.mostrarMensaje("No se puede conectar con el servidor. ¿Está arrancado?");
        }
    }

    @Override
    public void getScores() {
        try {
            List<ScoreInfo> scores = model.pedirPuntuaciones();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < scores.size(); i++) {
                ScoreInfo s = scores.get(i);
                sb.append(i + 1).append(". ")
                        .append(s.nombre()).append(" : ")
                        .append(s.puntos())
                        .append("\n");
            }
            view.mostrarPuntuaciones(sb.toString());
            if (scores.isEmpty()) {
                view.mostrarMensaje("La lista está vacia");
            }
        } catch (IOException e) {
            view.mostrarMensaje(e.getMessage());
        }
    }

    @Override
    public void enviar() {
        String nombre = view.leerNombre().trim();
        String textoPuntuacion = view.leerPuntuacion();
        if (nombre.isBlank()){
            view.mostrarMensaje("Escribe un nombre");
            return;
        }
        if (nombre.contains("&")){
            view.mostrarMensaje("El nombre no puede contener '&'");
            return;
        }
        int puntuacion;
        try {
            puntuacion = Integer.parseInt(textoPuntuacion.trim());
        } catch (NumberFormatException e) {
            view.mostrarMensaje("La puntuación tiene que ser un número");
            return;
        }
        ScoreInfo s = new ScoreInfo(nombre,puntuacion);
        try {
            model.enviarPuntuacion(s);
            getScores();
        } catch (IOException e) {
            view.mostrarMensaje(e.getMessage());
        }
    }

    @Override
    public void cerrar() {
        try {
            model.despedirse();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }
}
```

- El **constructor** se presenta a la vista y conecta con el servidor.
- **`getScores()`**: convierte la lista en texto numerado.
- **`enviar()`**: valida en orden y sale con `return` en el primer error.

---

### IView

```java
package view;

public interface IView {
    void mostrarPuntuaciones(String lista);

    void mostrarMensaje(String mensaje);

    String leerNombre();

    String leerPuntuacion();

    void setPresenter(IPresenter presenter);
}
```

Ningún método usa tipos de Swing: el presentador no depende de la ventana concreta.

---

### ControlPanel

Los campos de nombre y puntuación y el botón.

```java
package view;

public class ControlPanel extends JPanel {
    private final JTextField textoNombre;
    private final JTextField textoScore;
    private final JButton getScores;

    public ControlPanel() {
        setLayout(new GridBagLayout());

        // Columnas ajustadas para que todo quepa en los 300 px de la ventana:
        // si no cabe, GridBagLayout encoge los campos a su tamaño mínimo (casi cero).
        textoNombre = new JTextField(7);
        textoScore = new JTextField(4);
        textoScore.setActionCommand("enviar");

        getScores = new JButton("Get Scores");
        getScores.setActionCommand("get");
        JPanel filaDatos = crearPar(
                crearPar(new JLabel("Nombre:"),textoNombre),
                crearPar(new JLabel("Puntuación:"),textoScore)
        );
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        add(filaDatos,c);

        c.gridy = 1;
        add(getScores,c);
    }

    private JPanel crearPar(JComponent izquierda, JComponent derecha) {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = 0;
        c.insets = new Insets(2, 2, 2, 2);
        c.gridx = 0;
        panel.add(izquierda, c);
        c.gridx = 1;
        panel.add(derecha, c);
        return panel;
    }
    public String getNombre(){
        return this.textoNombre.getText();
    }
    public String getPuntuacion(){
        return textoScore.getText();
    }
    public void setActionListener(ActionListener listener){
        getScores.addActionListener(listener);
        textoScore.addActionListener(listener);
    }
}
```

El botón y el campo de la puntuación tienen un **`actionCommand`** (`get` y `enviar`) para distinguirlos.

---

### DataPanel

El área de texto con la lista y los mensajes.

```java
package view;

public class DataPanel extends JPanel {
    private final JTextArea area;

    public DataPanel(){
        setLayout(new GridBagLayout());

        this.area = new JTextArea();
        area.setEditable(false);
        JScrollPane pane = new JScrollPane(area);

        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.BOTH;
        c.weightx =1;
        c.weighty =1;

        add(pane,c);
    }
    public void ponerTexto(String texto){
        this.area.setText(texto);
    }
}
```

---

### View

La ventana.

```java
package view;

public class View implements IView, WindowListener, ActionListener {
    private IPresenter presenter;
    private final JFrame jFrame;
    private final ControlPanel controlPanel;
    private final DataPanel dataPanel;

    public View() {
        this.controlPanel = new ControlPanel();
        this.dataPanel = new DataPanel();
        jFrame = new JFrame();
        jFrame.setTitle("High Score Client");
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.addWindowListener(this);
        jFrame.setLayout(new GridBagLayout());

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        c.weighty = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.BOTH;
        jFrame.add(dataPanel, c);

        c.gridy = 1;
        c.weighty = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        jFrame.add(controlPanel, c);
        jFrame.setSize(300, 450);
        jFrame.setVisible(true);
    }

    @Override
    public void mostrarPuntuaciones(String lista) {
        dataPanel.ponerTexto(lista);
    }

    @Override
    public void mostrarMensaje(String mensaje) {
        dataPanel.ponerTexto(mensaje);
    }

    @Override
    public String leerNombre() {
        return controlPanel.getNombre();
    }

    @Override
    public String leerPuntuacion() {
        return controlPanel.getPuntuacion();
    }

    @Override
    public void setPresenter(IPresenter presenter) {
        this.presenter = presenter;
        controlPanel.setActionListener(this);
    }

    // WindowListener obliga a implementar todos sus métodos; solo se usa windowClosing.
    @Override
    public void windowOpened(WindowEvent e) {

    }

    @Override
    public void windowClosing(WindowEvent e) {
        presenter.cerrar();
    }

    @Override
    public void windowClosed(WindowEvent e) {

    }

    @Override
    public void windowIconified(WindowEvent e) {

    }

    @Override
    public void windowDeiconified(WindowEvent e) {

    }

    @Override
    public void windowActivated(WindowEvent e) {

    }

    @Override
    public void windowDeactivated(WindowEvent e) {

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()){
            case "enviar" : presenter.enviar(); break;
            case "get" : presenter.getScores(); break;
        }
    }
}
```

- Implementa **`ActionListener`** (botón y Enter) y **`WindowListener`** (cierre).
- **`windowClosing`** envía el `bye` antes de que termine el programa.

---

### Main

```java
public class Main {
    public static void main(String[] args) {
        String host = "localhost";
        if (args.length > 0) {
            host = args[0];
        }
        IModel model = new Model(host);
        IView view = new View();
        IPresenter presenter = new Presenter(model,view);
    }
}
```

La IP del servidor se pasa como argumento; sin él usa `localhost`.

## Compilar y ejecutar

Hace falta **JDK 25** o superior: los servidores usan un `main` que no es `public`. Desde IntelliJ se ejecuta primero un servidor y después `Main` del cliente.

Desde la terminal, en la raíz del proyecto:

```bash
javac -encoding UTF-8 -d out/servidor $(find Servidor/src -name '*.java')
javac -encoding UTF-8 -d out/cliente $(find Cliente/src -name '*.java')
```

Servidor (en una terminal; para el secuencial, `server.ScoreServer`):

```bash
java -cp out/servidor server.ThreadScoreServer
```

Cliente (en otra terminal; se puede añadir la IP del servidor al final):

```bash
java -cp out/cliente Main
```

Solo puede haber **un servidor a la vez**, porque los dos usan el puerto 1234.

## Pruebas

| # | Prueba | Resultado esperado |
|---|---|---|
| 1 | Abrir el cliente sin servidor | Aviso de que no se puede conectar |
| 2 | Get Scores sin puntuaciones | "La lista está vacia" |
| 3 | Enviar sin nombre | "Escribe un nombre" |
| 4 | Nombre con `&` | Aviso y no se envía |
| 5 | Puntuación que no es un número | Aviso y no se envía |
| 6 | Enviar `ana`, `50` | La lista muestra `1. ana : 50` |
| 7 | Dos clientes con `ScoreServer` | El segundo no recibe respuesta hasta que se cierra el primero |
| 8 | Dos clientes con `ThreadScoreServer` | Los dos reciben respuesta |
| 9 | Cerrar el cliente y reiniciar el servidor | Las puntuaciones se conservan |
