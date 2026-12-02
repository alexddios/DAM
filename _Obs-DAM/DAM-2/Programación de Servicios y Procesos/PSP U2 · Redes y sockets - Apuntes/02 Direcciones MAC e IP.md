---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, base]
---
# 02 · Direcciones: MAC e IP
← [[00 Índice]] · Anterior: [[01 Modelos de capas OSI y TCP IP]] · Siguiente: [[03 Puertos]]

> [!tip] La idea
> La **MAC** identifica una tarjeta en la red local; la **IP** permite llegar entre redes.
>
> 🧠 La IP es la dirección del edificio, el puerto el piso y la puerta, y la MAC la identidad del cartero que entrega en cada tramo.

## Quédate con esto
- MAC: 48 bits, solo dentro de la LAN; broadcast `FF:FF:FF:FF:FF:FF`
- Privadas: `10/8`, `172.16/12`, `192.168/16`
- La IP es **de la interfaz**, no de la máquina
- Pública/privada y estática/dinámica son clasificaciones **independientes**
- Puerta de enlace: IP del router para salir de la red; `127.0.0.1` es uno mismo

## Teoría
### Dirección MAC
Identificador físico de **48 bits** (hexadecimal) de cada interfaz. Solo tiene sentido en la red local: **no atraviesa routers**. La dirección `FF:FF:FF:FF:FF:FF` es la de **broadcast**: la reciben todas las máquinas de la LAN y se usa cuando no se sabe a quién dirigirse.

### Dirección IP
Identificador lógico que permite encaminar paquetes entre redes. IPv4 tiene 32 bits. Cada interfaz tiene la suya: un router tiene al menos dos (lado LAN y lado Internet).

### Pública y privada
| Tipo | Ámbito | Quién la asigna | Enrutable en Internet |
|---|---|---|---|
| Pública | Única en Internet | El ISP | Sí |
| Privada | Única solo en la LAN | Administrador o DHCP del router | No |

En casa, normalmente **solo el router** tiene IP pública, en su interfaz WAN.

### Estática y dinámica
- **Estática:** se asigna una vez y no cambia. La necesitan los servidores.
- **Dinámica:** la asigna **DHCP** y puede cambiar. Habitual en equipos de casa y en muchas IP públicas domésticas.

### Otros conceptos
- **Puerta de enlace (*gateway*):** IP del router en tu red, a la que se envía todo lo que va fuera. Sin ella solo hay comunicación en la LAN.
- **Loopback:** `127.0.0.1` (`localhost`) es la propia máquina; permite probar cliente y servidor en el mismo equipo.
- **Notación:** `192.168.1.10:80`, nunca `192.168.1.10/80`. La barra es para la máscara (`/24`).
- **Paquete:** como un sobre; fuera lleva origen y destino y dentro la información.

## Esquemas
### Rangos privados (RFC 1918)
| Clase | Rango | CIDR |
|---|---|---|
| A | 10.0.0.0 – 10.255.255.255 | 10.0.0.0/8 |
| B | 172.16.0.0 – 172.31.255.255 | 172.16.0.0/12 |
| C | 192.168.0.0 – 192.168.255.255 | 192.168.0.0/16 |

### MAC frente a IP
| MAC | IP |
|---|---|
| Física, 48 bits | Lógica, 32 bits (IPv4) |
| Capa de enlace | Capa de red |
| No sale de la LAN | Viaja entre redes |

## Trampas
> [!warning] Donde se cae
> - `172.32.0.5` **no** es privada: el bloque llega hasta `172.31.255.255`
> - Escribir `IP/puerto` en lugar de `IP:puerto`
> - Creer que una IP privada es siempre dinámica (o la pública siempre estática)

## Preguntas de examen
> [!question]- 1. ¿Por qué no se puede acceder desde Internet a 192.168.1.10?
> Es una IP privada: no se enruta en Internet y se repite en millones de redes.

> [!question]- 2. ¿Es 172.32.0.5 privada?
> No. El rango privado va de 172.16.0.0 a 172.31.255.255.

> [!question]- 3. ¿Qué es la puerta de enlace?
> La IP del router de la LAN al que se envía el tráfico destinado fuera de la red.

> [!question]- 4. ¿Para qué sirve `localhost`?
> Se refiere a la propia máquina (127.0.0.1): sirve para probar cliente y servidor en un equipo.

> [!question]- 5. ¿Cuándo hace falta una IP estática?
> En servidores, para que los clientes los encuentren siempre en la misma dirección.
