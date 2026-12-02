---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, base]
---
# 03 · Puertos
← [[00 Índice]] · Anterior: [[02 Direcciones MAC e IP]] · Siguiente: [[04 Switch y router]]

> [!tip] La idea
> La **IP** te lleva a la máquina; el **puerto**, al servicio.
>
> 🧠 El edificio es la IP y cada puerta numerada es un servicio distinto que atiende detrás.

## Quédate con esto
- 16 bits: de **0 a 65535**, en TCP y en UDP
- 0–1023 sistema, 1024–49151 registrados, 49152–65535 efímeros
- 22 SSH, 25 SMTP, 53 DNS, 80 HTTP, 443 HTTPS, 3306 MySQL
- El puerto se asocia a un **protocolo**, no a un programa
- Para prácticas, puertos **mayores de 1024** (p. ej. 5000)

## Teoría
Un puerto es un número de 16 bits que indica a qué proceso va dirigido un segmento TCP o UDP. Una máquina puede ofrecer a la vez web, SSH, correo o base de datos.

### Rangos (IANA)
| Rango | Nombre | Uso |
|---|---|---|
| 0 – 1023 | Del sistema (*well-known*) | Servicios estándar; en Linux abrirlos requiere *root* |
| 1024 – 49151 | Registrados | Aplicaciones registradas en IANA (8080, 25565 de Minecraft) |
| 49152 – 65535 | Dinámicos o efímeros | Temporales, para el lado cliente; algunos sistemas usan otro rango |

### Servicio frente a programa
Apache, Nginx, IIS o un servidor propio en Java pueden escuchar en el 80: todos hablan HTTP. **Apache** es un servidor web de código abierto e **IIS** (Internet Information Services) el de Microsoft. Los números son una convención: técnicamente un servicio puede escuchar en cualquier puerto libre.

### Telnet y SSH
Los dos dan una terminal remota. Telnet lo envía todo en texto plano, contraseñas incluidas; SSH lo cifra.

### Siglas
- **SMTP:** *Simple Mail Transfer Protocol*.
- **SNMP:** *Simple Network Management Protocol*.

## Esquemas
### Puertos que hay que saber
| Puerto | Servicio | Para qué |
|---|---|---|
| 20, 21 | FTP | Archivos (21 control, 20 datos en modo activo) |
| 22 | SSH | Terminal cifrada |
| 23 | Telnet | Terminal sin cifrar |
| 25 | SMTP | Envío de correo |
| 53 | DNS (UDP/TCP) | Resolver nombres |
| 80 | HTTP | Web sin cifrar |
| 110 | POP3 | Recibir correo (lo descarga) |
| 143 | IMAP | Recibir correo (lo sincroniza) |
| 161 | SNMP (UDP) | Gestión de red |
| 443 | HTTPS | Web cifrada |
| 3306 | MySQL | Base de datos |
| 5432 | PostgreSQL | Base de datos |

## Trampas
> [!warning] Donde se cae
> - Decir que «Apache es el puerto 80»: Apache es un programa
> - Intentar abrir un puerto menor de 1024 sin privilegios en Linux
> - Confundir POP3 (descarga) con IMAP (sincroniza)

## Preguntas de examen
> [!question]- 1. ¿Cuántos puertos hay?
> 65.536, numerados del 0 al 65535.

> [!question]- 2. ¿En qué rango están el 3306 y el 443?
> 3306 es registrado (1024–49151); 443 es del sistema (0–1023).

> [!question]- 3. ¿Qué diferencia hay entre Telnet y SSH?
> Telnet envía en texto plano; SSH cifra.

> [!question]- 4. ¿Qué puerto recibe un cliente al conectarse?
> Uno efímero que le asigna el sistema operativo.
