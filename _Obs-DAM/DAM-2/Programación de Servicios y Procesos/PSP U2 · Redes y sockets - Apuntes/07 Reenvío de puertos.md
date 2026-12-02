---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, nat]
---
# 07 · Reenvío de puertos
← [[00 Índice]] · Anterior: [[06 NAT y PAT]] · Siguiente: [[08 Firewall e iptables]]

> [!tip] La idea
> Una **regla manual** que dice a qué equipo interno entregar lo que llega por un puerto.
>
> 🧠 Dejar escrito al portero: «todo lo que llegue a la ventanilla 8080 súbelo al 3.º B».

## Quédate con esto
- Hace falta cuando **inicia alguien de fuera**
- Cambia IP y puerto de **destino**; es permanente
- Un puerto público solo va a **un** destino
- IP fija al servidor, abrir su firewall y probar **desde fuera**
- Para varios webs en el 80: **proxy inverso** por nombre de dominio

## Teoría
Sin entrada previa en la tabla NAT, el router descarta la petición. La regla lo soluciona: «lo que llegue a la IP pública por TCP 8080, reenvíalo a `192.168.1.20:80`».

### Cómo funciona
1. El cliente envía a la **IP pública**.
2. El router no sabe a quién entregar solo con la IP.
3. Mira el **puerto de destino** y busca una regla.
4. Cambia el destino por la IP privada y el puerto del servidor.

### Detalles
- El puerto público y el interno no tienen por qué coincidir.
- Una regla puede filtrar además por IP de origen.
- En el router se llama *Port Forwarding*, «Abrir puertos» o «Servidor virtual».

### Configuración
1. IP privada estática (o reserva DHCP) para el servidor.
2. Entrar en la web del router.
3. Crear la regla: protocolo, puerto externo, IP interna, puerto interno.
4. Permitir el puerto en el firewall del servidor.
5. Probar desde fuera, por ejemplo con datos móviles: muchos routers no soportan **NAT loopback**.

## Esquemas
### Dos webs con una IP pública (203.0.113.5)
| Puerto público | Destino interno | Se entra con |
|---|---|---|
| 80 | 192.168.1.10:80 | http://203.0.113.5 |
| 81 | 192.168.1.11:80 | http://203.0.113.5:81 |

### Petición entrante
```mermaid
flowchart LR
  n0["Cliente → IP pública:81"]
  n1["Router<br/><small>busca regla para el 81</small>"]
  n2["192.168.1.11:80"]
  n0 --> n1 --> n2
```

## Trampas
> [!warning] Donde se cae
> - Probar la regla desde dentro de casa y creer que está mal
> - Asignar el mismo puerto público a dos servidores
> - Olvidar el firewall del propio servidor

## Preguntas de examen
> [!question]- 1. Dos servidores SSH en casa y una IP pública: ¿qué reglas?
> Dos puertos públicos distintos, p. ej. 22 → PC1:22 y 2222 → PC2:22.

> [!question]- 2. ¿Por qué el servidor necesita IP privada fija?
> Si cambia, la regla deja de apuntar a él.

> [!question]- 3. ¿Qué es un proxy inverso aquí?
> Un servidor que recibe el puerto 80 y reparte según el nombre de dominio.

> [!question]- 4. ¿Quién decide a qué equipo va cada petición?
> El router, con sus reglas.
