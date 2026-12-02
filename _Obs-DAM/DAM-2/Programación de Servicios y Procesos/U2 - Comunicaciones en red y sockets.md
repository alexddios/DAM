---
tags:
  - dam2
  - programacion-de-servicios-y-procesos
unidad: 2
tema: Fundamentos de redes, puertos, NAT y programación con sockets TCP
---

# Unidad 2. Comunicaciones en red y sockets

---

## 1. Introducción

En la unidad anterior se estudiaron los procesos dentro de una misma máquina. Cuando dos procesos se ejecutan en máquinas distintas, necesitan comunicarse a través de una red. A diferencia de la lectura de un disco, la red es un medio **inestable**: los paquetes pueden perderse, llegar desordenados o no llegar nunca, y el otro extremo puede no estar disponible. Por ello, nada puede darse por hecho hasta recibir respuesta.

Para programar este tipo de aplicaciones no es necesario implementar la red desde cero: el sistema operativo ya incluye los *drivers* y la pila de protocolos, y los expone mediante una API, los ***sockets***. Antes de usarla, conviene entender qué ocurre por debajo.

---

## 2. Modelos de capas: OSI y TCP/IP

### 2.1. Por qué se usan capas

> [!note] Definición: modelo de capas
> Forma de organizar la comunicación en niveles independientes. Cada capa resuelve un problema concreto, ofrece un servicio a la capa superior y utiliza el servicio de la inferior, sin conocer los detalles internos del resto.

La utilidad es doble: permite **diagnosticar** problemas por niveles («¿falla el cable, la IP o la aplicación?») y permite **programar** cada capa sobre la anterior. Un programador de aplicaciones solo trabaja con la capa de transporte a través de los *sockets*; el resto lo resuelve el sistema operativo.

### 2.2. Modelo OSI

El modelo OSI (*Open Systems Interconnection*) es un modelo **teórico** de referencia con 7 capas. No se implementa tal cual, pero sirve como vocabulario común.

| N.º | Capa | Función | Unidad de datos | Ejemplos |
|---|---|---|---|---|
| 7 | Aplicación | Servicios que usa el usuario | Datos | HTTP, FTP, SMTP, DNS |
| 6 | Presentación | Formato, codificación, cifrado | Datos | TLS (en parte), UTF-8 |
| 5 | Sesión | Mantener el diálogo entre extremos | Datos | — |
| 4 | Transporte | Comunicación entre **procesos** (puertos) | Segmento / datagrama | TCP, UDP |
| 3 | Red | Comunicación entre **máquinas** de redes distintas | Paquete | IP, ICMP |
| 2 | Enlace | Comunicación dentro de la **red local** | Trama | Ethernet, Wi-Fi, ARP* |
| 1 | Física | Transmisión de bits por el medio | Bit | Cable, radio |

\* ARP se sitúa entre las capas 2 y 3, ya que traduce direcciones de una a otra.

### 2.3. Modelo TCP/IP

> [!info] ¿Por qué «TCP/IP» va junto?
> No es un error. «TCP/IP» es el nombre de la **familia de protocolos** que usa Internet, y se llama así por sus dos protocolos principales: TCP (transporte) e IP (red). No designa un único protocolo.

El modelo TCP/IP es el que se usa en la práctica y agrupa las capas de OSI en cuatro:

| TCP/IP | Equivale en OSI | Protocolos |
|---|---|---|
| Aplicación | 7, 6 y 5 | HTTP, FTP, SSH, DNS |
| Transporte | 4 | TCP, UDP |
| Internet | 3 | IP, ICMP |
| Acceso a red | 2 y 1 | Ethernet, Wi-Fi |

### 2.4. Encapsulación: el viaje de la información

Cuando un proceso envía datos, estos **bajan** por la pila de su máquina; cada capa añade su cabecera. En el receptor, los datos **suben** por la pila y cada capa retira la cabecera que le corresponde, hasta entregar los datos al proceso correcto.

```mermaid
flowchart LR
    subgraph A[Emisor]
        A1[Aplicación: datos] --> A2[Transporte: + puertos] --> A3[Red: + IP] --> A4[Enlace: + MAC]
    end
    subgraph B[Receptor]
        B4[Enlace] --> B3[Red] --> B2[Transporte] --> B1[Aplicación]
    end
    A4 -- medio físico --> B4
```

---

## 3. Direccionamiento: MAC, IP y puertos

Para que un mensaje llegue a su destino se necesitan tres identificadores, uno por cada nivel relevante.

| Identificador | Capa | Identifica | Formato | Ejemplo |
|---|---|---|---|---|
| Dirección MAC | Enlace | Una tarjeta de red (interfaz) | 48 bits, hexadecimal | `3C:52:82:1A:4F:0B` |
| Dirección IP | Red | Una interfaz de una máquina en la red | IPv4: 32 bits | `192.168.1.10` |
| Puerto | Transporte | Un servicio o proceso dentro de la máquina | 16 bits (0-65535) | `80` |

> [!example] Analogía postal
> La IP es la dirección del edificio, el puerto es el número de piso y puerta, y la MAC es la identidad del cartero que entrega en cada tramo del recorrido.

### 3.1. Dirección MAC

> [!note] Definición: dirección MAC
> Identificador físico de 48 bits asignado a cada interfaz de red. Solo tiene sentido **dentro de la red local**: no atraviesa routers.

Existe una dirección MAC especial, `FF:FF:FF:FF:FF:FF`, llamada **dirección de *broadcast*** (difusión): una trama enviada a ella la reciben todas las máquinas de la red local. Se usa cuando no se sabe a quién dirigirse (véase el apartado 5).

### 3.2. Dirección IP

> [!note] Definición: dirección IP
> Identificador lógico de una interfaz de red que permite encaminar paquetes entre redes distintas.

> [!important] Una IP por interfaz
> La IP no pertenece a la máquina, sino a cada interfaz («boca») de red. Un router con una interfaz hacia Internet y otra hacia la red de casa tiene **dos IP distintas**.

#### Pública y privada

| Tipo | Ámbito | Quién la asigna | Enrutable en Internet |
|---|---|---|---|
| Pública | Única en todo Internet | El ISP (proveedor de Internet) | Sí |
| Privada | Única solo dentro de la LAN | El administrador o el servidor DHCP del router | No |

Los rangos privados están reservados por el RFC 1918:

| Rango | Prefijo | Uso habitual |
|---|---|---|
| `10.0.0.0` – `10.255.255.255` | `10.0.0.0/8` | Grandes empresas |
| `172.16.0.0` – `172.31.255.255` | `172.16.0.0/12` | Empresas medianas, Docker |
| `192.168.0.0` – `192.168.255.255` | `192.168.0.0/16` | Redes domésticas |

En una red doméstica típica, **solo el router tiene IP pública** (en su interfaz WAN); el resto de dispositivos usan IP privadas. Además, existe la dirección de *loopback* `127.0.0.1` (`localhost`), que se refiere a la propia máquina y es útil para probar cliente y servidor en el mismo equipo.

#### Estática y dinámica

Es una clasificación **independiente** de la anterior: una IP puede ser pública o privada y, a la vez, estática o dinámica.

- **Estática:** se asigna una vez y no cambia. Necesaria para servidores, a los que los clientes deben encontrar siempre en la misma dirección.
- **Dinámica:** se asigna automáticamente (protocolo DHCP) y puede cambiar. Es lo habitual en los equipos de casa y en la IP pública de muchos contratos domésticos.

#### Puerta de enlace

> [!note] Definición: puerta de enlace (*gateway*)
> IP del router de la red local al que una máquina envía todo el tráfico cuyo destino está fuera de su red. Sin ella configurada, la máquina solo puede comunicarse dentro de la LAN.

### 3.3. Puertos

> [!note] Definición: puerto
> Número de 16 bits (0-65535) que identifica, dentro de una máquina, a qué proceso o servicio va dirigido un segmento TCP o UDP.

Una máquina puede ofrecer varios servicios a la vez (web, SSH, base de datos). La IP lleva el mensaje hasta la máquina; el puerto indica al sistema operativo **a qué proceso** entregárselo. La notación habitual es `IP:puerto`, por ejemplo `192.168.1.10:80` (no `192.168.1.10/80`: la barra se usa para la máscara de red).

| Rango | Nombre | Uso |
|---|---|---|
| 0 – 1023 | Puertos del sistema (*well-known*) | Servicios estándar; en Linux, abrirlos requiere privilegios de *root* |
| 1024 – 49151 | Puertos de usuario (registrados) | Aplicaciones concretas registradas en la IANA |
| 49152 – 65535 | Dinámicos o efímeros | Asignados temporalmente por el SO al lado cliente |

Puertos habituales:

| Puerto | Protocolo | Servicio |
|---|---|---|
| 20, 21 | TCP | FTP (20: datos, 21: control) |
| 22 | TCP | SSH (terminal remota cifrada) |
| 23 | TCP | Telnet (terminal remota sin cifrar, obsoleto) |
| 25 | TCP | SMTP (envío de correo) |
| 53 | UDP/TCP | DNS (resolución de nombres) |
| 80 | TCP | HTTP |
| 161 | UDP | SNMP (gestión de dispositivos de red) |
| 443 | TCP | HTTPS (HTTP sobre TLS) |
| 3306 / 5432 | TCP | MySQL / PostgreSQL |

> [!warning] Servicio frente a programa
> Un puerto se asocia a un **protocolo**, no a un programa concreto. Apache, Nginx o un servidor propio en Java pueden escuchar en el puerto 80: todos hablan HTTP. Apache no es un puerto ni un protocolo, sino un servidor web.

> [!info] Asignación de puertos y privilegios
> Los números asignados son una convención: técnicamente, cualquier servicio puede escuchar en cualquier puerto libre. Para las prácticas se recomienda usar puertos superiores a 1024 (por ejemplo, 5000), porque no requieren privilegios.

---

## 4. Dispositivos de red: switch y router

### 4.1. Switch

> [!note] Definición: *switch* (conmutador)
> Dispositivo de capa 2 que conecta las máquinas de una misma red local y reenvía cada trama solo por el puerto físico donde está el destinatario, según su dirección MAC.

Funcionamiento:

1. **Aprendizaje:** cada vez que recibe una trama, anota en su **tabla de direcciones MAC** (también llamada tabla CAM) la MAC de origen y el puerto físico por el que ha llegado.
2. **Reenvío:** si la MAC de destino está en la tabla, envía la trama solo por ese puerto.
3. **Inundación (*flooding*):** si la MAC de destino no está en la tabla (o es de *broadcast*), envía la trama por todos los puertos excepto el de entrada.

> [!warning] Tabla MAC no es tabla ARP
> El switch trabaja con su **tabla de direcciones MAC** (MAC → puerto físico). La **tabla ARP** (IP → MAC) la mantienen los equipos y los routers, no el switch. El switch no lee direcciones IP.

> [!info] Bucles entre switches
> Conectar switches formando un ciclo (por ejemplo, un equipo o un switch unido a otros dos switches que a su vez están unidos entre sí) provoca que las tramas de *broadcast* circulen indefinidamente (tormenta de *broadcast*). El protocolo STP (*Spanning Tree Protocol*) lo evita bloqueando enlaces redundantes.

### 4.2. Router

> [!note] Definición: *router* (encaminador)
> Dispositivo de capa 3 que conecta redes distintas y decide por qué interfaz reenviar cada paquete según la IP de destino y su **tabla de enrutamiento**.

- Cada interfaz del router pertenece a una red distinta y tiene su propia IP.
- La **tabla de enrutamiento** contiene reglas del tipo «para llegar a la red X, enviar por la interfaz Y o al router Z». La regla por defecto (`0.0.0.0/0`) envía a Internet todo lo que no coincide con otra regla.
- Separa la **WAN** (*Wide Area Network*, red externa, Internet) de la **LAN** (*Local Area Network*, red interna).

### 4.3. Diferencias

| Aspecto | Switch | Router |
|---|---|---|
| Capa OSI | 2 (enlace) | 3 (red) |
| Dirección que usa | MAC | IP |
| Tabla | Direcciones MAC (MAC → puerto) | Enrutamiento (red → interfaz/salto) |
| Alcance | Dentro de una red | Entre redes |
| *Broadcast* | Lo propaga | Lo bloquea |

### 4.4. El «router» doméstico

El aparato que instala el ISP en casa combina varios dispositivos en uno:

| Función | Qué hace |
|---|---|
| Router | Encamina entre la LAN y la WAN (puerto WAN hacia el ISP) |
| Switch | Conecta los puertos LAN cableados |
| Punto de acceso | Ofrece la red Wi-Fi |
| Servidor DHCP | Asigna IP privadas a los equipos |
| NAT/PAT | Traduce IP privadas a la IP pública (apartado 6) |
| *Firewall* | Filtra el tráfico entrante |
| Servidor web | Sirve la **interfaz de administración** (p. ej. `http://192.168.1.1`), no páginas de Internet |

```mermaid
flowchart LR
    ISP((Internet / ISP)) ---|WAN: IP pública| R[Router doméstico]
    R ---|LAN: 192.168.1.1| SW[Switch integrado]
    SW --- PC1[PC 192.168.1.10]
    SW --- PC2[Servidor 192.168.1.20]
    R -. Wi-Fi .- M[Móvil 192.168.1.30]
```

---

## 5. Protocolos de diagnóstico y resolución: ICMP y ARP

### 5.1. Ping

> [!note] Definición: *ping*
> Herramienta que envía mensajes ICMP *Echo Request* a una IP y espera un *Echo Reply*. Comprueba si una máquina es alcanzable y mide el tiempo de ida y vuelta (RTT).

```bash
ping -c 4 192.168.1.1
```

> [!warning] Que no responda al ping no implica que esté apagada
> Muchos *firewalls* descartan los mensajes ICMP. Además, *ping* usa ICMP, no TCP: no sirve para comprobar si un puerto concreto está abierto.

### 5.2. ARP

Aunque los programas se dirijan a una IP, dentro de la red local la trama se entrega por **MAC**. Por tanto, antes de enviar, el equipo necesita traducir la IP de destino a una MAC.

> [!note] Definición: ARP (*Address Resolution Protocol*)
> Protocolo que obtiene la dirección MAC correspondiente a una IP de la red local.

Funcionamiento:

1. El equipo consulta su **tabla (caché) ARP**. Si ya conoce la MAC, la usa.
2. Si no, envía una **petición ARP a la MAC de *broadcast*** («¿quién tiene la IP 192.168.1.1?»). La reciben todos los equipos de la LAN.
3. Solo el propietario de esa IP responde, de forma directa, con su MAC.
4. El emisor guarda la pareja IP-MAC en su tabla ARP durante un tiempo.

```mermaid
sequenceDiagram
    participant PC as PC 192.168.1.10
    participant ALL as Toda la LAN (broadcast)
    participant R as Router 192.168.1.1
    PC->>ALL: ARP Request: who has 192.168.1.1?
    R-->>PC: ARP Reply: 192.168.1.1 is at AA:BB:CC:DD:EE:FF
    PC->>R: Trama a AA:BB:CC:DD:EE:FF con el paquete IP
```

> [!important] Destino fuera de la LAN
> Si la IP de destino está fuera de la red local, el equipo **no** pregunta por la MAC del destino final, sino por la MAC de su **puerta de enlace**. La trama va al router, y la IP de destino del paquete sigue siendo la del servidor remoto.

```bash
ip neigh        # show the ARP table on Linux
```

### 5.3. Ataque *Man-in-the-Middle* mediante ARP

ARP no tiene autenticación: cualquier equipo puede responder, o enviar respuestas no solicitadas, diciendo «la IP del router soy yo». Esto se conoce como ***ARP spoofing*** (suplantación ARP).

> [!danger] ARP spoofing
> El atacante envía respuestas ARP falsas a la víctima (asociando la IP del router a su propia MAC) y al router (asociando la IP de la víctima a su MAC). A partir de ese momento, todo el tráfico entre la víctima e Internet pasa por el atacante, que puede leerlo o modificarlo: es un ataque ***Man-in-the-Middle*** (hombre en el medio). Solo es posible desde dentro de la misma red local.

Las principales defensas son el cifrado extremo a extremo (HTTPS, SSH), que impide leer el contenido aunque se intercepte, y la inspección ARP dinámica en switches gestionables.

---

## 6. Tráfico saliente y entrante: NAT, PAT y *port forwarding*

### 6.1. Dos situaciones distintas

Lo que se gestiona depende de **quién inicia** la comunicación:

| | Tráfico saliente | Tráfico entrante no solicitado |
|---|---|---|
| Quién inicia | Un equipo de la LAN (p. ej. el navegador pide una web) | Alguien de Internet (p. ej. un cliente pide nuestro servidor) |
| Problema | Los equipos tienen IP privadas, no enrutables | El router recibe la petición en su IP pública y no sabe a qué equipo interno pertenece |
| Solución | NAT/PAT automático | Regla de *port forwarding* configurada manualmente |

### 6.2. NAT y PAT

> [!note] Definición: NAT (*Network Address Translation*)
> Técnica por la que el router sustituye la IP de origen privada de los paquetes salientes por su IP pública, y deshace el cambio en las respuestas.

> [!note] Definición: PAT (*Port Address Translation*)
> Variante de NAT, también llamada NAT con sobrecarga o NAPT, que traduce además el **puerto** de origen. Permite que muchos equipos compartan una única IP pública: el router distingue las conexiones por el puerto.

| Tipo | Traducción | Uso |
|---|---|---|
| NAT estático | 1 IP privada ↔ 1 IP pública fija | Servidores con IP pública propia |
| NAT dinámico | IP privadas ↔ un conjunto de IP públicas, asignadas según disponibilidad | Empresas con varias IP públicas |
| PAT | Muchas IP privadas ↔ 1 IP pública, distinguidas por puerto | Redes domésticas |

El router guarda cada traducción en su **tabla NAT**. Cuando llega la respuesta, consulta la tabla y sabe a qué equipo interno reenviarla. Por eso las respuestas a peticiones salientes entran sin configuración adicional.

```mermaid
sequenceDiagram
    participant PC as PC 192.168.1.10:51000
    participant R as Router (IP pública 203.0.113.5)
    participant W as Servidor web 93.184.216.34:443
    PC->>R: src 192.168.1.10:51000 → dst 93.184.216.34:443
    Note over R: Tabla NAT: 203.0.113.5:62001 ↔ 192.168.1.10:51000
    R->>W: src 203.0.113.5:62001 → dst 93.184.216.34:443
    W-->>R: src 93.184.216.34:443 → dst 203.0.113.5:62001
    R-->>PC: src 93.184.216.34:443 → dst 192.168.1.10:51000
```

### 6.3. Reenvío de puertos (*port forwarding*)

Si un cliente de Internet quiere conectarse a un servidor alojado en la LAN, envía la petición a la IP pública del router. Como no hay ninguna entrada previa en la tabla NAT, el router descarta el paquete. Para que llegue, se configura una regla de **reenvío de puertos**, que es un NAT estático de destino:

> «Todo lo que llegue a la IP pública por el puerto TCP 8080, reenviarlo a `192.168.1.20:80`».

> [!example] Dos servidores web detrás de una sola IP pública
> Ambos esperan en el puerto 80 de su máquina, pero desde fuera solo existe una IP pública. El elemento que decide adónde va cada petición es el **router**, mediante sus reglas de reenvío. Por ejemplo: puerto externo 80 → `192.168.1.20:80`; puerto externo 8080 → `192.168.1.21:80`. Si se quiere que ambos respondan por el puerto 80 externo, se necesita un *proxy* inverso que los distinga por el nombre de dominio.

Pasos generales para configurarlo:

1. Asignar al servidor una **IP privada estática** (o una reserva DHCP); si cambiara, la regla dejaría de apuntar a él.
2. Entrar en la interfaz web del router (normalmente la IP de la puerta de enlace).
3. Crear la regla: protocolo, puerto externo, IP interna y puerto interno.
4. Permitir el puerto en el *firewall* del servidor.
5. Probar **desde fuera** de la LAN (por ejemplo, con datos móviles).

### 6.4. *Firewall* e iptables

> [!note] Definición: *firewall* (cortafuegos)
> Sistema que filtra el tráfico según reglas (IP, puerto, protocolo, sentido) y decide si se acepta o se descarta. Permite ocultar los puertos de un servidor que no deban ser accesibles.

En Linux, el filtrado y el NAT los realiza el núcleo (subsistema *netfilter*), y se configuran con herramientas como **iptables** o su sucesora **nftables**.

> [!warning] iptables no son las tablas de enrutamiento
> *iptables* es la herramienta de *firewall* y NAT de Linux; no tiene relación con las tablas de enrutamiento ni con las tablas ARP. La tabla de enrutamiento se consulta con `ip route`.

---

## 7. Capa de transporte: TCP y UDP

### 7.1. Comparación

| Característica | TCP | UDP |
|---|---|---|
| Conexión | Orientado a conexión | Sin conexión |
| Fiabilidad | Garantiza entrega, orden y ausencia de duplicados (retransmite lo perdido) | No garantiza nada |
| Velocidad | Más lento (control y confirmaciones) | Más rápido y ligero |
| Unidad | Flujo de bytes (*stream*) | Datagramas independientes |
| Usos | Web, correo, FTP, SSH, transferencia de archivos | DNS, *streaming*, videojuegos en línea, VoIP |
| Clase Java | `Socket`, `ServerSocket` | `DatagramSocket`, `DatagramPacket` |

> [!danger] Fiable no significa seguro
> TCP es **fiable** (los datos llegan completos y en orden), pero no **seguro**: viajan sin cifrar y cualquiera que los intercepte puede leerlos. La seguridad la aporta una capa adicional, TLS, como en HTTPS (HTTP + TLS sobre TCP).

En esta unidad se trabaja con **TCP**.

### 7.2. Establecimiento de la conexión: *three-way handshake*

> [!note] Definición: *three-way handshake* (saludo en tres pasos)
> Intercambio inicial con el que TCP establece una conexión antes de enviar datos.

```mermaid
sequenceDiagram
    participant C as Cliente
    participant S as Servidor (escuchando)
    C->>S: SYN
    S-->>C: SYN + ACK
    C->>S: ACK
    Note over C,S: Conexión establecida: ambos pueden enviar y recibir
```

Una vez establecida, la conexión es **bidireccional y simétrica**: ya no importa quién la inició, ambos extremos leen y escriben de la misma manera. La comunicación es siempre entre **dos** extremos (punto a punto); no hay llamadas a múltiples destinos en una misma conexión TCP.

---

## 8. Modelos de comunicación: cliente-servidor y P2P

| Modelo | Descripción | Ejemplo |
|---|---|---|
| Cliente-servidor | Un servidor ofrece un servicio en una IP y puerto conocidos y espera; los clientes inician la conexión | Web, correo, bases de datos |
| *Peer-to-peer* (P2P) | Todos los nodos actúan a la vez como cliente y servidor | BitTorrent |

En el modelo cliente-servidor:

- El **servidor** debe estar en marcha antes y en una dirección conocida (IP estática y puerto fijo).
- El **cliente** solo necesita conocer la IP (o el nombre) y el puerto del servidor; su propio puerto lo asigna el sistema operativo (puerto efímero).

---

## 9. Sockets

### 9.1. Concepto

> [!note] Definición: *socket*
> Extremo (*endpoint*) de una comunicación entre dos procesos a través de la red. Se identifica por una IP y un puerto; una conexión TCP queda identificada por la pareja de *sockets* de sus dos extremos (IP y puerto de origen, IP y puerto de destino).

> [!note] Definición: API de *sockets*
> Interfaz que el sistema operativo ofrece a los programas para usar TCP o UDP sin conocer las capas inferiores. En Java se encuentra en el paquete `java.net`.

### 9.2. *Bind*, escucha y *buffer*

- **Enlazar (*bind*):** el servidor pide al sistema operativo un puerto concreto. El SO reserva recursos y asocia ese puerto al proceso. Si el puerto ya está ocupado, falla (`BindException`).
- **Escuchar (*listen*):** el puerto queda abierto a la espera de conexiones.
- ***Buffer*:** los datos que llegan se almacenan en una memoria intermedia del SO hasta que el programa los lee. Así, el SO sabe qué datos pertenecen a qué proceso y los retiene aunque el programa todavía no esté leyendo.
- Si un cliente se conecta a un puerto **sin nadie escuchando**, el sistema operativo destino rechaza la conexión y el cliente recibe un error (`ConnectException: Connection refused`).

### 9.3. Ciclo de vida de una conexión TCP

| Paso | Servidor | Cliente |
|---|---|---|
| 1 | Crear `ServerSocket(port)`: *bind* + *listen* | — |
| 2 | `accept()`: se bloquea esperando | Crear `Socket(host, port)`: *connect* (*handshake*) |
| 3 | `accept()` devuelve un `Socket` conectado con ese cliente | El constructor termina: conexión establecida |
| 4 | Leer y escribir con los *streams* del `Socket` | Leer y escribir con los *streams* del `Socket` |
| 5 | Cerrar el `Socket` del cliente | Cerrar el `Socket` |
| 6 | Volver a `accept()` o cerrar el `ServerSocket` | — |

> [!important] El socket de escucha y el socket de conexión son distintos
> `accept()` devuelve un **socket nuevo**, dedicado a ese cliente, mientras el `ServerSocket` sigue escuchando para recibir a otros clientes. El socket nuevo **usa el mismo puerto local** que el de escucha: no se cambia de puerto. El SO distingue cada conexión por la pareja completa de extremos (IP y puerto del cliente incluidos).

### 9.4. Servidor mínimo

```java
try (ServerSocket serverSocket = new ServerSocket(5000);   // bind + listen
     Socket client = serverSocket.accept();                // blocks until a client connects
     BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
     PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
    String msg = in.readLine();
    out.println("Echo: " + msg);
}
```

### 9.5. Cliente mínimo

```java
try (Socket socket = new Socket("localhost", 5000);        // connect (three-way handshake)
     PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
     BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
    out.println("Hello");
    System.out.println(in.readLine());
} catch (ConnectException e) {
    System.err.println("Connection refused: " + e.getMessage());
}
```

Salida del cliente:

```
Echo: Hello
```

Si no hay ningún servidor escuchando en el puerto:

```
Connection refused: Connection refused
```

> [!tip] Cierre de recursos
> El bloque *try-with-resources* cierra automáticamente *sockets* y *streams*, aunque se produzca una excepción. Un *socket* que no se cierra mantiene ocupados recursos del SO.

> [!tip] Vaciado del *buffer* de salida
> El segundo argumento `true` de `PrintWriter` activa el *autoflush*: cada `println` envía los datos inmediatamente. Sin él, los datos pueden quedarse en el *buffer* y el otro extremo se queda esperando indefinidamente.

### 9.6. Servidor secuencial y servidor multihilo

> [!note] Definición: servidor secuencial
> Servidor que atiende a los clientes **de uno en uno**: acepta una conexión, la atiende por completo y solo entonces vuelve a `accept()`. Los demás clientes esperan en cola.

> [!note] Definición: servidor multihilo (concurrente)
> Servidor que, tras cada `accept()`, delega la atención del cliente en un **hilo nuevo** y vuelve inmediatamente a `accept()`. Varios clientes se atienden a la vez.

```mermaid
flowchart TB
    subgraph SEQ[Servidor secuencial]
        S1[accept] --> S2[Atender al cliente completo] --> S3[Cerrar socket del cliente] --> S1
    end
    subgraph MT[Servidor multihilo]
        M1[accept] --> M2[Crear hilo con el socket del cliente] --> M1
        M2 -.-> H[Hilo: atender y cerrar]
    end
```

| Aspecto | Secuencial | Multihilo |
|---|---|---|
| Clientes simultáneos | 1 | Varios |
| Complejidad | Baja | Mayor (concurrencia, recursos compartidos) |
| Riesgo | Un cliente lento bloquea a todos | Demasiados hilos agotan recursos |
| Uso | Peticiones muy breves, pruebas | Servidores reales |

> [!info] Alcance
> La creación y sincronización de hilos se estudia en la unidad de programación multihilo. En servidores reales se usa un *pool* de hilos (`ExecutorService`) en lugar de crear un hilo por cliente sin límite.

---

## 10. Errores típicos

> [!danger] Confundir la tabla MAC del switch con la tabla ARP
> El switch asocia MAC con puertos físicos; la tabla ARP asocia IP con MAC y la tienen los equipos y routers.

> [!danger] Creer que `accept()` abre un puerto nuevo
> El socket devuelto comparte el puerto local del `ServerSocket`; lo que cambia es el extremo remoto.

> [!warning] Escribir sin *flush*
> Sin *autoflush* ni `flush()`, el cliente y el servidor pueden quedarse bloqueados esperándose mutuamente.

> [!warning] Leer con `readLine()` mensajes sin salto de línea
> `readLine()` se bloquea hasta recibir `\n`. Si el otro extremo envía con `print` en vez de `println`, la lectura no termina.

> [!warning] Usar puertos menores de 1024 sin privilegios
> En Linux, `new ServerSocket(80)` falla con `BindException: Permission denied` si no se ejecuta como *root*.

> [!warning] Probar el *port forwarding* desde dentro de la LAN
> Muchos routers no permiten acceder a su propia IP pública desde la red interna (*NAT loopback*). La prueba debe hacerse desde fuera.

> [!warning] Dar por hecho que la otra parte está ahí
> Toda operación de red puede fallar: se deben capturar `IOException` y sus subclases (`ConnectException`, `SocketTimeoutException`, `UnknownHostException`).

---

## 11. Ejemplo integrador: qué ocurre al abrir una web desde casa

El usuario del PC `192.168.1.10` escribe `https://example.com` en el navegador.

1. **DNS:** el navegador obtiene la IP pública del servidor a partir del nombre (consulta al puerto 53).
2. **Destino fuera de la LAN:** la IP no pertenece a `192.168.1.0/24`, así que el paquete debe ir a la puerta de enlace `192.168.1.1`.
3. **ARP:** si el PC no conoce la MAC del router, la pregunta por *broadcast* y la guarda en su tabla ARP.
4. **Switch:** la trama llega al switch integrado, que la reenvía por el puerto del router según su tabla MAC.
5. **Socket y *handshake*:** el SO asigna al navegador un puerto efímero (p. ej. 51000) y comienza el *three-way handshake* con el puerto 443 del servidor.
6. **PAT:** el router sustituye `192.168.1.10:51000` por `IP_pública:62001`, lo anota en su tabla NAT y encamina el paquete hacia el ISP según su ruta por defecto.
7. **Respuesta:** el servidor responde a `IP_pública:62001`; el router consulta la tabla NAT y la entrega a `192.168.1.10:51000`. Como es tráfico de respuesta, no hace falta *port forwarding*.
8. **TLS:** sobre la conexión TCP fiable se negocia el cifrado; solo entonces viaja la petición HTTP.

Si los papeles se invierten y el PC aloja un servidor al que alguien de Internet quiere conectarse, el paso 7 no existe: no hay entrada previa en la tabla NAT, y se necesita una regla de reenvío de puertos.

---

## 12. Enunciado del ejercicio práctico

> [!example] Práctica: cliente y servidores TCP en Java
> Se desarrollarán tres programas en Java que se comuniquen mediante *sockets* TCP:
>
> 1. **Cliente:** se conecta a un servidor indicado por IP (o nombre) y puerto, envía mensajes introducidos por el usuario y muestra las respuestas recibidas. Debe gestionar el caso de que el servidor no esté disponible y cerrar correctamente la conexión.
> 2. **Servidor secuencial:** escucha en un puerto y atiende a los clientes de uno en uno. Mientras atiende a uno, los demás deben quedar a la espera.
> 3. **Servidor multihilo:** escucha en un puerto y atiende a cada cliente en un hilo independiente, de modo que varios clientes puedan comunicarse con él simultáneamente.
>
> Se probará primero en la misma máquina (`localhost`) y después conectando ordenadores distintos de la red del aula. Se comprobará la diferencia de comportamiento entre ambos servidores conectando varios clientes a la vez.
>
> Referencia: libro de texto, a partir de la página 770.

---

## Bibliografía

- [All About Sockets – What Is a Socket?](https://docs.oracle.com/javase/tutorial/networking/sockets/definition.html) (documentación oficial de Oracle)
- [Reading from and Writing to a Socket](https://docs.oracle.com/javase/tutorial/networking/sockets/readingWriting.html) (documentación oficial de Oracle)
- [Writing the Server Side of a Socket](https://docs.oracle.com/javase/tutorial/networking/sockets/clientServer.html) (documentación oficial de Oracle)
- [RFC 1918: Address Allocation for Private Internets](https://www.rfc-editor.org/rfc/rfc1918) (estándar de la IETF)
- [Service Name and Transport Protocol Port Number Registry](https://www.iana.org/assignments/service-names-port-numbers/service-names-port-numbers.xhtml) (registro oficial de la IANA)
