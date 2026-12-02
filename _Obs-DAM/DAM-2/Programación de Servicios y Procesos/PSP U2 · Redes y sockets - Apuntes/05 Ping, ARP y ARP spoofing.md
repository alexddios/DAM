---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, aparatos]
---
# 05 · Ping, ARP y ARP spoofing
← [[00 Índice]] · Anterior: [[04 Switch y router]] · Siguiente: [[06 NAT y PAT]]

> [!tip] La idea
> **Ping** pregunta «¿estás ahí?»; **ARP** pregunta «¿qué MAC tiene esta IP?».
>
> 🧠 ARP es gritar en clase «¿quién es Marta?»: lo oyen todos y solo contesta Marta. El spoofing es que otro conteste «soy yo».

## Quédate con esto
- Ping usa **ICMP** (Echo Request / Reply) y mide el RTT
- ARP traduce **IP → MAC** dentro de la LAN
- La petición va por **broadcast**; la respuesta, directa
- Si el destino está fuera, se pregunta por la MAC de la **puerta de enlace**
- ARP no autentica: permite **Man-in-the-Middle** en la LAN

## Teoría
### Ping
Envía ICMP *Echo Request* y espera *Echo Reply*. Comprueba si una máquina es alcanzable y mide el tiempo de ida y vuelta.

```bash
ping -c 4 192.168.1.1
```

Que no responda **no** implica que esté apagada: muchos firewalls descartan ICMP. Tampoco sirve para saber si un puerto está abierto, porque no usa TCP.

### ARP
La trama se entrega por MAC, así que antes de enviar hay que traducir la IP.

```bash
ip neigh        # tabla ARP en Linux
```

### ARP spoofing
Cualquier equipo puede responder, o mandar respuestas no pedidas, diciendo «la IP del router soy yo». El atacante engaña a la víctima y al router, y todo el tráfico pasa por él: **Man-in-the-Middle**. Solo es posible desde la misma red local.

**Defensas:** cifrado extremo a extremo (HTTPS, SSH), que impide leer lo interceptado, e inspección ARP dinámica en switches gestionables.

## Esquemas
### Cómo resuelve ARP
```mermaid
flowchart LR
  n0["Mirar la caché ARP"]
  n1["Petición broadcast<br/><small>¿quién tiene 192.168.1.1?</small>"]
  n2["Respuesta directa<br/><small>solo el dueño de la IP</small>"]
  n3["Guardar IP–MAC un tiempo"]
  n0 --> n1 --> n2 --> n3
```

### Man-in-the-Middle
```mermaid
flowchart LR
  n0["A la víctima<br/><small>«el router soy yo»</small>"]
  n1["Al router<br/><small>«la víctima soy yo»</small>"]
  n2["El tráfico pasa por el atacante"]
  n0 --> n1 --> n2
```

## Trampas
> [!warning] Donde se cae
> - Preguntar por ARP la MAC de un servidor de Internet: se pregunta la del router
> - Deducir que un equipo está apagado porque no responde al ping
> - Usar ping para comprobar un puerto

## Preguntas de examen
> [!question]- 1. ¿Qué protocolo usa ping?
> ICMP.

> [!question]- 2. ¿A qué MAC se envía una petición ARP?
> A la de broadcast, FF:FF:FF:FF:FF:FF.

> [!question]- 3. Si el destino está en Internet, ¿qué MAC lleva la trama? ¿Y qué IP el paquete?
> La MAC de la puerta de enlace; la IP sigue siendo la del servidor remoto.

> [!question]- 4. ¿Por qué es posible el ARP spoofing?
> Porque ARP no tiene autenticación.

> [!question]- 5. ¿Cómo se mitiga?
> Con cifrado extremo a extremo e inspección ARP dinámica.
