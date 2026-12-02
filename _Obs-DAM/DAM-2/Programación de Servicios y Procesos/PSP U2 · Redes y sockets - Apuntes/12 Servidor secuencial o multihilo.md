---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, sockets]
---
# 12 · Servidor secuencial o multihilo
← [[00 Índice]] · Anterior: [[11 Cliente y servidor en Java]] · Siguiente: [[13 Todo junto abrir una web]]

> [!tip] La idea
> El **secuencial** atiende de uno en uno; el **multihilo** delega cada cliente en un hilo.
>
> 🧠 Una caja con un solo dependiente y cola, frente a un restaurante que asigna un camarero a cada mesa.

## Quédate con esto
- Secuencial: `accept` → atender entero → cerrar → `accept`
- Multihilo: `accept` → crear hilo → `accept` enseguida
- Un cliente lento **bloquea** al secuencial
- Demasiados hilos agotan recursos: usar **pool** (`ExecutorService`)

## Teoría
- **Secuencial:** acepta una conexión, la atiende por completo y solo entonces vuelve a `accept()`. Los demás esperan en cola.
- **Multihilo (concurrente):** tras cada `accept()` entrega el cliente a un hilo nuevo y vuelve de inmediato a `accept()`.

La creación y sincronización de hilos se estudia en la unidad de programación multihilo.

### Práctica de la unidad
Hay que desarrollar un cliente, un servidor secuencial y un servidor multihilo en TCP, probarlos primero en `localhost` y después entre ordenadores del aula, conectando varios clientes a la vez. Referencia: libro de texto a partir de la página 770. Aquí no se incluye la solución.

## Esquemas
### Secuencial
```mermaid
flowchart LR
  n0["accept"]
  n1["Atender al cliente entero"]
  n2["Cerrar y repetir"]
  n0 --> n1 --> n2
```

### Multihilo
```mermaid
flowchart LR
  n0["accept"]
  n1["Crear hilo con su socket"]
  n2["Volver a accept"]
  n0 --> n1 --> n2
```

El hilo atiende y cierra por su cuenta.

### Comparación
|  | Secuencial | Multihilo |
|---|---|---|
| Clientes a la vez | 1 | Varios |
| Complejidad | Baja | Mayor |
| Riesgo | Cliente lento bloquea | Agotar recursos |
| Uso | Pruebas, peticiones breves | Servidores reales |

## Trampas
> [!warning] Donde se cae
> - Pensar que en el secuencial el segundo cliente es rechazado: normalmente espera en cola

## Preguntas de examen
> [!question]- 1. ¿Qué le pasa al segundo cliente en un servidor secuencial?
> Espera en cola hasta que el servidor vuelve a accept().

> [!question]- 2. ¿Qué hace el hilo principal de un servidor multihilo?
> Aceptar conexiones y lanzar un hilo por cada una.

> [!question]- 3. ¿Qué riesgo tiene crear hilos sin límite?
> Agotar recursos; se usa un pool.
