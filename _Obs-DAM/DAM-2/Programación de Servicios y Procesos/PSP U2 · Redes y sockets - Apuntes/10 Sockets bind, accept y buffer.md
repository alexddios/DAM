---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, sockets]
---
# 10 · Sockets: bind, accept y buffer
← [[00 Índice]] · Anterior: [[09 TCP, UDP y modelos]] · Siguiente: [[11 Cliente y servidor en Java]]

> [!tip] La idea
> Un **socket** es un extremo de una comunicación, identificado por IP y puerto.
>
> 🧠 El `ServerSocket` es la recepción de un hotel; `accept()` te asigna un recepcionista propio mientras la recepción sigue atendiendo.

## Quédate con esto
- **bind** reserva el puerto; **listen** espera conexiones
- `accept()` **bloquea** y devuelve un socket nuevo
- El socket nuevo usa el **mismo puerto local**
- El **buffer** guarda los datos hasta que el programa los lee
- Sin nadie escuchando: `ConnectException`

## Teoría
Una conexión TCP queda identificada por la pareja de sockets: IP y puerto de origen, IP y puerto de destino. La **API de sockets** es la interfaz del sistema operativo para usar TCP o UDP; en Java está en `java.net`.

### Bind, escucha y buffer
- **bind:** el servidor pide un puerto concreto. Si está ocupado, `BindException`.
- **listen:** el puerto queda abierto a la espera.
- **buffer:** memoria intermedia del SO; retiene los datos aunque el programa todavía no esté leyendo.
- Si un cliente llama a un puerto sin nadie escuchando, el SO destino rechaza: `ConnectException: Connection refused`.

## Esquemas
### Ciclo de vida
| Paso | Servidor | Cliente |
|---|---|---|
| 1 | `new ServerSocket(port)`: bind + listen | — |
| 2 | `accept()` se bloquea | `new Socket(host, port)`: connect |
| 3 | `accept()` devuelve un Socket | Conexión establecida |
| 4 | Leer y escribir | Leer y escribir |
| 5 | Cerrar el Socket del cliente | Cerrar el Socket |
| 6 | Volver a `accept()` o cerrar | — |

## Trampas
> [!warning] Donde se cae
> - Creer que `accept()` abre un puerto nuevo
> - Confundir el socket de escucha con el de conexión

## Preguntas de examen
> [!question]- 1. ¿Qué hace `accept()`?
> Bloquea hasta que llega un cliente y devuelve un Socket conectado con él.

> [!question]- 2. ¿Qué distingue dos conexiones en el mismo puerto del servidor?
> La pareja completa de extremos: la IP y el puerto de cada cliente.

> [!question]- 3. ¿Qué excepción salta si el puerto ya está ocupado?
> BindException.

> [!question]- 4. ¿Para qué sirve el buffer?
> Guarda los datos recibidos hasta que el programa los lee.
