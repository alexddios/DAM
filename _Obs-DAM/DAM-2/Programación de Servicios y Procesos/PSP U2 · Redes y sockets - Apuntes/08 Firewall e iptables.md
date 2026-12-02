---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, nat]
---
# 08 · Firewall e iptables
← [[00 Índice]] · Anterior: [[07 Reenvío de puertos]] · Siguiente: [[09 TCP, UDP y modelos]]

> [!tip] La idea
> El **firewall** decide qué tráfico se acepta y qué se descarta.
>
> 🧠 Un portero con una lista: a unos les deja pasar, a otros les dice «aquí no es» y a otros ni les abre.

## Quédate con esto
- Filtra por IP, puerto, protocolo y sentido
- **Cerrado**: responde (RST en TCP). **Filtrado**: no responde
- En Linux lo hace **netfilter**, configurado con iptables o nftables
- iptables **no** es la tabla de enrutamiento (`ip route`)

## Teoría
Sistema que filtra el tráfico según reglas y permite ocultar los puertos de un servidor que no deban ser accesibles.

### Tráfico no esperado
Si llega algo que no coincide con ninguna regla ni entrada de la tabla, puede responderse que no hay servicio o descartarse en silencio.

### Linux
El filtrado y el NAT los hace el núcleo (subsistema *netfilter*). Se configura con **iptables** o con su sucesora **nftables**. No tienen relación con las tablas de enrutamiento ni con las ARP.

## Esquemas
### Puerto cerrado frente a filtrado
| Cerrado | Filtrado |
|---|---|
| Responde (RST en TCP) | Descarta sin responder |
| Se sabe que hay alguien | Ni sí ni no |
| Más fácil de escanear | Dificulta el escaneo |

## Trampas
> [!warning] Donde se cae
> - Confundir iptables con la tabla de enrutamiento

## Preguntas de examen
> [!question]- 1. ¿Qué es más difícil de escanear, un puerto cerrado o filtrado?
> El filtrado, porque no hay respuesta.

> [!question]- 2. ¿Con qué se consulta la tabla de enrutamiento?
> Con `ip route`.

> [!question]- 3. ¿Qué es netfilter?
> El subsistema del núcleo Linux que filtra y hace NAT.
