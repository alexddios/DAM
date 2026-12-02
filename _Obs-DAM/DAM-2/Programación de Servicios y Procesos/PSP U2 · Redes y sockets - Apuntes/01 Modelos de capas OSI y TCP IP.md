---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, base]
---
# 01 · Modelos de capas: OSI y TCP/IP
← [[00 Índice]] · Siguiente: [[02 Direcciones MAC e IP]]

> [!tip] La idea
> Cada capa resuelve **un problema**, sirve a la de arriba y usa la de abajo.
>
> 🧠 Enviar un paquete por mensajería: tú escribes la carta, otro pone el sobre, otro la etiqueta y otro conduce. Nadie necesita saber hacer el trabajo del resto.

## Quédate con esto
- **OSI**: 7 capas, modelo teórico de referencia
- **TCP/IP**: 4 capas, el que se usa en la práctica
- Transporte = comunicación entre **procesos**; Red = entre **máquinas**
- Al enviar se **añaden** cabeceras; al recibir se **quitan**
- El programador trabaja en **transporte**, mediante *sockets*

## Teoría
### Por qué se necesita una red «con cuidado»
A diferencia de leer un disco, la red es un medio **inestable**: los paquetes pueden perderse, llegar desordenados o no llegar, y el otro extremo puede no estar disponible. Nada puede darse por hecho hasta recibir respuesta. No hay que implementar la red desde cero: el sistema operativo ya trae los *drivers* y los protocolos y los expone con la API de ***sockets***.

### Modelo de capas
Organiza la comunicación en niveles independientes. Sirve para **diagnosticar** («¿falla el cable, la IP o la aplicación?») y para **programar** cada capa sobre la anterior.

### OSI
| N.º | Capa | Función | Unidad | Ejemplos |
|---|---|---|---|---|
| 7 | Aplicación | Servicios que usa el usuario | Datos | HTTP, FTP, SMTP, DNS |
| 6 | Presentación | Formato, codificación, cifrado | Datos | TLS (en parte), UTF-8 |
| 5 | Sesión | Mantener el diálogo | Datos | — |
| 4 | Transporte | Entre procesos (puertos) | Segmento o datagrama | TCP, UDP |
| 3 | Red | Entre máquinas de redes distintas | Paquete | IP, ICMP |
| 2 | Enlace | Dentro de la red local | Trama | Ethernet, Wi-Fi, ARP |
| 1 | Física | Bits por el medio | Bit | Cable, radio |

ARP se sitúa entre las capas 2 y 3, porque traduce direcciones de una a otra.

### TCP/IP
«TCP/IP» no es un solo protocolo: es el nombre de la **familia de protocolos** de Internet, llamada así por sus dos principales.

### Encapsulación
Los datos **bajan** por la pila del emisor y cada capa añade su cabecera. En el receptor **suben** y cada capa retira la suya hasta entregarlos al proceso correcto.

## Esquemas
### TCP/IP frente a OSI
| TCP/IP | OSI | Protocolos |
|---|---|---|
| Aplicación | 7, 6 y 5 | HTTP, FTP, SSH, DNS |
| Transporte | 4 | TCP, UDP |
| Internet | 3 | IP, ICMP |
| Acceso a red | 2 y 1 | Ethernet, Wi-Fi |

### Encapsulación en el emisor
```mermaid
flowchart LR
  n0["Datos de la aplicación"]
  n1["Transporte<br/><small>+ puertos</small>"]
  n2["Red<br/><small>+ IP</small>"]
  n3["Enlace<br/><small>+ MAC</small>"]
  n4["Medio físico"]
  n0 --> n1 --> n2 --> n3 --> n4
```

## Trampas
> [!warning] Donde se cae
> - Pensar que «TCP/IP» es un único protocolo
> - Confundir la capa 4 (procesos, puertos) con la capa 3 (máquinas, IP)

## Preguntas de examen
> [!question]- 1. ¿Para qué sirve dividir la comunicación en capas?
> Para diagnosticar por niveles y programar cada capa sobre la anterior sin conocer sus detalles.

> [!question]- 2. ¿Cuántas capas tienen OSI y TCP/IP?
> OSI tiene 7 y TCP/IP agrupa en 4.

> [!question]- 3. ¿Qué es la encapsulación?
> Cada capa añade su cabecera al bajar por la pila; el receptor las va retirando al subir.

> [!question]- 4. ¿Cómo se llama la unidad de datos en las capas 4, 3 y 2?
> Segmento o datagrama, paquete y trama.
