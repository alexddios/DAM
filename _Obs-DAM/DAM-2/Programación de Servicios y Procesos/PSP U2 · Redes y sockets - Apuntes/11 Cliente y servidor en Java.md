---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, sockets]
---
# 11 · Cliente y servidor en Java
← [[00 Índice]] · Anterior: [[10 Sockets bind, accept y buffer]] · Siguiente: [[12 Servidor secuencial o multihilo]]

> [!tip] La idea
> El servidor **espera** con `ServerSocket`; el cliente **llama** con `Socket`.
>
> 🧠 Como un teléfono: uno espera junto al aparato y el otro marca el número; después hablan los dos.

## Quédate con esto
- `ServerSocket` + `accept()` en el servidor; `Socket(host, port)` en el cliente
- Leer con `BufferedReader`, escribir con `PrintWriter`
- El `true` de `PrintWriter` es el **autoflush**
- **try-with-resources** cierra todo solo
- `readLine()` espera un `\n`: enviar con `println`

## Teoría
El servidor mínimo atiende **un** cliente, lee una línea y responde con `Echo:`. El cliente envía `Hello` e imprime la respuesta.

Salida del cliente con el servidor en marcha:

```
Echo: Hello
```

Sin servidor se captura `ConnectException`. El texto del mensaje depende del idioma del sistema (en español, `Conexión rehusada`).

### Cuidados
- Un socket sin cerrar mantiene recursos del SO ocupados.
- Sin autoflush ni `flush()`, los datos pueden quedarse en el buffer y los dos extremos esperarse.
- Toda operación de red puede fallar: capturar `IOException` y sus subclases (`ConnectException`, `SocketTimeoutException`, `UnknownHostException`).

## Esquemas
### Orden de ejecución
```mermaid
flowchart LR
  n0["Arrancar Server"]
  n1["Arrancar Client"]
  n2["Cliente envía Hello"]
  n3["Servidor responde Echo: Hello"]
  n0 --> n1 --> n2 --> n3
```

## Código
### Server.java
```java
import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws IOException {
        try (
            // bind + listen
            ServerSocket serverSocket = new ServerSocket(5000);
            // blocks until a client connects
            Socket client = serverSocket.accept();
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(
                    client.getOutputStream(), true)
        ) {
            String msg = in.readLine();
            out.println("Echo: " + msg);
        }
    }
}
```

1. Streams en `java.io`, sockets en `java.net`.
2. Clase y `main`; se declara `IOException` porque toda operación de red puede fallar.
3. Dentro de `try (...)` todo se cierra solo. `ServerSocket` hace **bind + listen** en el 5000.
4. `accept()` se bloquea hasta que llega un cliente y devuelve su socket.
5. Lector de líneas sobre el flujo de entrada del cliente.
6. Escritor con **autoflush**.
7. Lee una línea y la devuelve con `Echo:`.
8. Al salir del bloque se cierran los recursos.

### Client.java
```java
import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) throws IOException {
        try (
            // connect (three-way handshake)
            Socket socket = new Socket("localhost", 5000);
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()))
        ) {
            out.println("Hello");
            System.out.println(in.readLine());
        } catch (ConnectException e) {
            System.err.println("Connection refused: " + e.getMessage());
        }
    }
}
```

1. Imports, clase y `main`.
2. `new Socket` conecta (three-way handshake) a este mismo equipo, puerto 5000.
3. Escritor con autoflush.
4. Lector de la respuesta.
5. Envía con `println` e imprime lo que contesta el servidor.
6. Si no hay nadie escuchando, se captura `ConnectException`.

## Trampas
> [!warning] Donde se cae
> - Enviar con `print` y leer con `readLine()`: se queda esperando
> - Olvidar el autoflush
> - Arrancar el cliente antes que el servidor

## Preguntas de examen
> [!question]- 1. ¿Qué significa el `true` en `new PrintWriter(out, true)`?
> Autoflush: cada println envía los datos al momento.

> [!question]- 2. ¿Qué línea del servidor bloquea hasta que llega un cliente?
> `serverSocket.accept()`.

> [!question]- 3. ¿Por qué usar try-with-resources?
> Cierra sockets y streams aunque haya una excepción.

> [!question]- 4. ¿Qué necesita saber el cliente?
> La IP o nombre del servidor y el puerto.
