---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, aparatos]
---
# 04 · Switch y router
← [[00 Índice]] · Anterior: [[03 Puertos]] · Siguiente: [[05 Ping, ARP y ARP spoofing]]

> [!tip] La idea
> El **switch** reparte dentro de una red por MAC; el **router** une redes por IP.
>
> 🧠 El switch es el conserje que reparte el correo dentro del edificio; el router es la oficina de correos que decide a qué ciudad va.

## Quédate con esto
- Switch: capa 2, **tabla MAC** (MAC → puerto físico)
- Si no conoce el destino, **inunda** todos los puertos menos el de entrada
- Router: capa 3, **tabla de enrutamiento**, una IP por interfaz
- El switch propaga el broadcast; el router lo **bloquea**
- El «router» de casa junta router, switch, Wi-Fi, DHCP, NAT, firewall y web de administración

## Teoría
### Switch
1. **Aprendizaje:** de cada trama anota la MAC de origen y el puerto físico por el que llegó (tabla MAC o CAM).
2. **Reenvío:** si conoce la MAC de destino, envía solo por ese puerto.
3. **Inundación (*flooding*):** si no la conoce, o es broadcast, envía por todos menos el de entrada.

> [!warning] Tabla MAC no es tabla ARP
> La tabla MAC (MAC → puerto) es del switch. La tabla ARP (IP → MAC) la tienen equipos y routers. El switch no lee IP.

**Bucles:** si los switches forman un ciclo, las tramas de broadcast circulan sin fin (tormenta de broadcast). **STP** (*Spanning Tree Protocol*) bloquea los enlaces redundantes.

### Router
- Cada interfaz pertenece a una red distinta y tiene su IP.
- La tabla de enrutamiento dice «para llegar a la red X, enviar por la interfaz Y o al router Z».
- La ruta por defecto `0.0.0.0/0` manda a Internet lo que no coincide con otra regla.
- Separa la **WAN** (externa) de la **LAN** (interna).

## Esquemas
### Switch frente a router
| Aspecto | Switch | Router |
|---|---|---|
| Capa | 2 (enlace) | 3 (red) |
| Dirección | MAC | IP |
| Tabla | MAC → puerto | Red → interfaz o salto |
| Alcance | Una red | Entre redes |
| Broadcast | Lo propaga | Lo bloquea |

### El router de casa
| Función | Qué hace |
|---|---|
| Router | Encamina entre LAN y WAN |
| Switch | Puertos LAN cableados |
| Punto de acceso | Wi-Fi |
| DHCP | Reparte IP privadas |
| NAT/PAT | Traduce a la IP pública |
| Firewall | Filtra el tráfico entrante |
| Servidor web | Interfaz de administración (192.168.1.1) |

## Trampas
> [!warning] Donde se cae
> - Decir que el switch tiene tabla ARP
> - Creer que un router tiene una sola IP
> - Pensar que la web del router sirve páginas de Internet

## Preguntas de examen
> [!question]- 1. ¿Qué hace un switch si no conoce la MAC de destino?
> Inunda: envía por todos los puertos menos el de entrada.

> [!question]- 2. ¿Cómo aprende el switch?
> Anota la MAC de origen de cada trama y el puerto por el que llegó.

> [!question]- 3. ¿Para qué sirve STP?
> Para evitar bucles entre switches bloqueando enlaces redundantes.

> [!question]- 4. ¿Qué es la ruta por defecto?
> 0.0.0.0/0: adonde va lo que no coincide con ninguna otra regla.
