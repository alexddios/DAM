---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, sockets]
---
# 13 · Todo junto: abrir una web
← [[00 Índice]] · Anterior: [[12 Servidor secuencial o multihilo]] · Siguiente: [[14 Crear hilos start() y run()]]

> [!tip] La idea
> Una sola petición web usa **DNS, ARP, switch, TCP, PAT y TLS**.
>
> 🧠 Un viaje con transbordos: cada medio de transporte hace su tramo.

## Quédate con esto
- Primero DNS para tener la IP
- Destino fuera de la LAN: ARP de la puerta de enlace
- Handshake con el 443 desde un puerto efímero
- PAT cambia el origen y anota; la respuesta vuelve sola
- TLS antes de enviar HTTP

## Teoría
El PC `192.168.1.10` escribe `https://example.com`.

1. **DNS:** obtiene la IP pública del servidor (puerto 53).
2. **Destino fuera de la LAN:** no pertenece a `192.168.1.0/24`, va a la puerta de enlace.
3. **ARP:** si no conoce la MAC del router, la pregunta por broadcast.
4. **Switch:** reenvía la trama al router según su tabla MAC.
5. **Socket y handshake:** puerto efímero (p. ej. 51000) y saludo con el 443.
6. **PAT:** `192.168.1.10:51000` pasa a `IP_pública:62001` y se anota.
7. **Respuesta:** el router consulta la tabla y la entrega. No hace falta reenvío de puertos.
8. **TLS:** se negocia el cifrado y después viaja la petición HTTP.

Si el PC alojara el servidor, no habría entrada previa en la tabla NAT y haría falta una regla de reenvío.

## Esquemas
### Recorrido
```mermaid
flowchart LR
  n0["DNS"]
  n1["ARP"]
  n2["Switch"]
  n3["Handshake"]
  n4["PAT"]
  n5["Respuesta"]
  n6["TLS + HTTP"]
  n0 --> n1 --> n2 --> n3 --> n4 --> n5 --> n6
```

## Trampas
> [!warning] Donde se cae
> - Pensar que hace falta reenvío de puertos para recibir la web que has pedido tú

## Preguntas de examen
> [!question]- 1. Enumera en orden lo que ocurre al abrir una web.
> DNS, decidir que es externo, ARP del router, switch, handshake, PAT, respuesta y TLS/HTTP.

> [!question]- 2. ¿Por qué no hace falta reenvío de puertos?
> Porque la petición saliente ya creó la entrada en la tabla NAT.

> [!question]- 3. ¿Qué cambiaría si el PC fuera el servidor?
> Haría falta una regla de reenvío de puertos.
