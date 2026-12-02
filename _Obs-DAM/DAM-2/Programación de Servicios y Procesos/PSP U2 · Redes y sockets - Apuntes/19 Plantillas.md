---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, plantillas]
---
# Plantillas
← [[00 Índice]]

## Servidor TCP mínimo (eco)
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

## Cliente TCP mínimo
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

## Hilo con Runnable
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

## Gestor productor-consumidor (ampliación)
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

## Arrancar productor y consumidor
```java
public class Main {
    public static void main(String[] args) {
        final Manager manager = new Manager();
        Thread productor = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    for (int i = 1; i <= 20; i++) {
                        manager.add(i);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        Thread consumidor = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    for (int i = 1; i <= 20; i++) {
                        System.out.print(manager.remove() + " ");
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        productor.start();
        consumidor.start();
    }
}
```
