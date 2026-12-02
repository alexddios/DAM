---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, nat]
---
# 06 · NAT y PAT
← [[00 Índice]] · Anterior: [[05 Ping, ARP y ARP spoofing]] · Siguiente: [[07 Reenvío de puertos]]

> [!tip] La idea
> El router **cambia direcciones** para que muchas IP privadas salgan por una pública.
>
> 🧠 La centralita de una empresa: desde fuera se ve un solo número, y la centralita apunta qué extensión hizo cada llamada para devolverle la respuesta.

## Quédate con esto
- NAT traduce IP; **PAT** (NAPT, *overload*) traduce IP y puerto
- NAT estático 1↔1; NAT dinámico, conjunto de públicas; PAT, muchas↔1
- El router guarda cada traducción en su **tabla NAT**
- Las respuestas entran solas porque hay una entrada previa
- En el docx, «estático» = reenvío de puertos y «dinámico» = PAT

## Teoría
### El problema
Las IP privadas no circulan por Internet y toda la red suele compartir una sola IP pública.

### Quién inicia
| | Tráfico saliente | Entrante no solicitado |
|---|---|---|
| Inicia | Un equipo de la LAN | Alguien de Internet |
| Problema | IP privadas no enrutables | El router no sabe a qué equipo va |
| Solución | NAT/PAT automático | Reenvío de puertos manual |

### Pasos de PAT
1. El equipo envía la petición a Internet.
2. El router reserva un puerto público y apunta de quién es.
3. Sustituye IP y puerto de origen por los suyos.
4. Al llegar la respuesta consulta la tabla y la reenvía.
5. Cuando la conversación termina o caduca, borra la entrada.

> [!warning] Dos terminologías
> En tus apuntes de NAT_PAT, «NAT/PAT estático» significa **reenvío de puertos** y «NAT/PAT dinámico» significa **PAT**. En la nomenclatura de Cisco, «NAT estático» es 1 a 1 y «NAT dinámico» reparte un conjunto de IP públicas. Lee bien la pregunta antes de contestar.

## Esquemas
### Tipos de NAT
| Tipo | Traducción | Uso |
|---|---|---|
| NAT estático | 1 privada ↔ 1 pública fija | Servidores con IP pública propia |
| NAT dinámico | Privadas ↔ conjunto de públicas, según disponibilidad | Empresas con varias IP públicas |
| PAT | Muchas privadas ↔ 1 pública, por puerto | Redes domésticas |

### Dos PCs, la misma web
| Origen interno | Tras el router | Destino |
|---|---|---|
| 192.168.1.20:50100 | 203.0.113.5:32414 | 198.51.100.7:80 |
| 192.168.1.21:50100 | 203.0.113.5:32415 | 198.51.100.7:80 |

El puerto público distingue de quién es cada respuesta.

## Trampas
> [!warning] Donde se cae
> - Contestar «NAT dinámico» cuando se pregunta por lo que hace un router de casa en terminología Cisco: eso es PAT
> - Creer que PAT solo cambia el puerto: cambia IP y puerto

## Preguntas de examen
> [!question]- 1. ¿Qué diferencia hay entre NAT y PAT?
> NAT traduce direcciones IP; PAT traduce además puertos, y así muchos equipos comparten una IP.

> [!question]- 2. Diez equipos visitan la misma web: ¿cómo sabe el router de quién es cada respuesta?
> Asigna un puerto público distinto a cada conversación y lo anota en su tabla.

> [!question]- 3. ¿Qué es el NAT dinámico (Cisco)?
> Asignar a cada equipo una IP libre de un conjunto de públicas mientras la necesita.

> [!question]- 4. ¿Por qué las respuestas entran sin configurar nada?
> Porque la petición saliente ya creó una entrada en la tabla NAT.
