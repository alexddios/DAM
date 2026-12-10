# Servidor de puntuaciones

**Ranking de puntuaciones en red**: un servidor guarda las 10 mejores y un cliente con ventana Swing (arquitectura **MVP**) las pide y envía otras nuevas. Se comunican con **sockets TCP** en el puerto 1234 y un protocolo de texto. Hay dos versiones del servidor, una **secuencial** y otra **multihilo** (un hilo por cliente), para ver la diferencia.

Práctica de la Unidad 1 (Ejercicio 3) de *Programación de Servicios y Procesos* (2º DAM).

## Ejecutarlo

Son dos módulos independientes, `Servidor` y `Cliente`. Necesita **JDK 25** o superior.

- **IntelliJ IDEA**: File → Open, elegir esta carpeta. Ejecutar primero un servidor (`server.ThreadScoreServer` o `server.ScoreServer`) y después `Main` del cliente.
- **Terminal**, desde esta carpeta:
  ```bash
  javac -encoding UTF-8 -d out/servidor $(find Servidor/src -name '*.java')
  javac -encoding UTF-8 -d out/cliente $(find Cliente/src -name '*.java')
  java -cp out/servidor server.ThreadScoreServer     # en una terminal
  java -cp out/cliente Main                          # en otra
  ```

Las puntuaciones se guardan en `scores.txt`, en la carpeta desde la que se ejecuta el servidor.

## Estructura

```
Servidor/src/
├── server/   ScoreServer (secuencial), ThreadScoreServer y ThreadScoreHandler (multihilo)
├── model/    HighScores (el ranking) y ScoreInfo (una entrada)
└── util/     FicheroEntrada y FicheroSalida
Cliente/src/
├── Main.java
├── model/      IModel, Model (sockets) y ScoreInfo
├── presenter/  IPresenter y Presenter
└── view/       IView, View, ControlPanel y DataPanel
```

## Documentación

La documentación completa (sockets, protocolo, hilos, recorrido por clases y pruebas) está en [`Documentacion/U1 - E03 - Servidor de puntuaciones.md`](../Documentacion/U1%20-%20E03%20-%20Servidor%20de%20puntuaciones.md).

Se puede probar una simulación en el navegador en [alexddios.github.io/proyectos/servidor-puntuaciones](https://alexddios.github.io/proyectos/servidor-puntuaciones).
