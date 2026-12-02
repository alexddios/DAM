---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, errores]
---
# Errores típicos
← [[00 Índice]]

| Síntoma | Causa | Solución |
|---|---|---|
| `Connection refused` | Nadie escucha en ese puerto | Arrancar antes el servidor y revisar IP y puerto |
| `BindException: Address already in use` | El puerto está ocupado | Cerrar el otro proceso o cambiar de puerto |
| `BindException: Permission denied` | Puerto menor de 1024 sin root | Usar un puerto mayor, p. ej. 5000 |
| Cliente y servidor se quedan esperando | Sin flush o sin salto de línea | Autoflush y `println` |
| El reenvío de puertos «no funciona» desde casa | El router no soporta NAT loopback | Probar desde datos móviles |
| No responde al ping | Firewall que descarta ICMP | No asumir que está apagado |
| El programa no hace nada en paralelo | Se llamó a `run()` | Llamar a `start()` |
| La interfaz falla o se queda bloqueada | Se toca Swing desde otro hilo o se ocupa el EDT | `invokeLater` y tareas largas fuera del EDT |
| `IllegalMonitorStateException` | `wait()` o `notifyAll()` fuera de `synchronized` | Llamarlos dentro del monitor |
