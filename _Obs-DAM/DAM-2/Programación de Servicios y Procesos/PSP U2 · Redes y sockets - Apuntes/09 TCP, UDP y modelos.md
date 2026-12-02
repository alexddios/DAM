---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, sockets]
---
# 09 · TCP, UDP y modelos
← [[00 Índice]] · Anterior: [[08 Firewall e iptables]] · Siguiente: [[10 Sockets bind, accept y buffer]]

> [!tip] La idea
> **TCP** garantiza la entrega; **UDP** envía rápido y sin promesas.
>
> 🧠 TCP es una llamada: se descuelga, se habla en orden y se confirma. UDP es lanzar octavillas.

## Quédate con esto
- TCP: con conexión, fiable, flujo de bytes. UDP: sin conexión, datagramas
- Handshake: **SYN → SYN+ACK → ACK**
- Fiable **no** es seguro: el cifrado lo pone TLS
- La conexión es bidireccional y punto a punto
- Cliente-servidor: el cliente inicia. P2P: todos hacen de ambos

## Teoría
### Usos
- **TCP:** web, correo, FTP, SSH, archivos. En Java, `Socket` y `ServerSocket`.
- **UDP:** DNS, *streaming*, juegos en línea, VoIP. En Java, `DatagramSocket` y `DatagramPacket`.

### Three-way handshake
Intercambio inicial con el que TCP establece la conexión antes de enviar datos. Una vez abierta ya no importa quién la inició: ambos leen y escriben igual. Una conexión TCP une **dos** extremos, no varios destinos. En esta unidad se usa TCP.

### Fiable no significa seguro
Los datos llegan completos y en orden, pero sin cifrar. HTTPS es HTTP + TLS sobre TCP.

### Modelos
En cliente-servidor, el **servidor** debe estar en marcha antes y en una dirección conocida (IP estática y puerto fijo). El **cliente** solo necesita la IP o el nombre y el puerto; su propio puerto es efímero.

## Esquemas
### TCP frente a UDP
|  | TCP | UDP |
|---|---|---|
| Conexión | Sí | No |
| Fiabilidad | Entrega, orden, sin duplicados | Ninguna |
| Velocidad | Más lento | Más rápido |
| Unidad | Flujo de bytes | Datagramas |

### Three-way handshake
```mermaid
flowchart LR
  n0["SYN<br/><small>cliente → servidor</small>"]
  n1["SYN + ACK<br/><small>servidor → cliente</small>"]
  n2["ACK<br/><small>cliente → servidor</small>"]
  n0 --> n1 --> n2
```

### Modelos
| Cliente-servidor | P2P |
|---|---|
| Servidor espera en IP y puerto conocidos | Cada nodo es cliente y servidor |
| Web, correo, bases de datos | BitTorrent |

## Trampas
> [!warning] Donde se cae
> - Decir que TCP es seguro porque es fiable
> - Ordenar mal el handshake

## Preguntas de examen
> [!question]- 1. ¿Cuáles son los tres pasos del handshake?
> SYN, SYN+ACK y ACK.

> [!question]- 2. ¿Por qué un videojuego suele usar UDP?
> Prima la rapidez; un dato perdido importa menos que el retraso.

> [!question]- 3. ¿Qué añade HTTPS a HTTP?
> Cifrado mediante TLS.

> [!question]- 4. ¿Qué es P2P?
> Un modelo en el que cada nodo actúa a la vez como cliente y servidor.
