# Ejercicios de práctica: hilos y comunicaciones


**Cómo hacerlos:** proyecto vacío, sin mirar lo anterior y sin lambdas. Abre la pista solo si llevas 10 minutos sin avanzar.

**Si tienes poco tiempo:** haz el 3, el 5, el 7 y el 9.

---

## Bloque 1 · Crear hilos y `join()` (como PracticaExamen)

### 1. Sumadores (15 min)
Cuatro hilos suman cada uno un tramo: 1-1000, 1001-2000, 2001-3000 y 3001-4000. El `main` espera a todos, muestra cada suma parcial y la total.

**Comprueba:** el total es siempre `8002000`.

> [!tip]- Pista
> Guarda el objeto `Runnable` además del `Thread`, para pedirle su resultado después del `join()`.

### 2. Carrera (20 min)
Cinco corredores dan 10 pasos cada uno. En cada paso duermen un tiempo aleatorio entre 50 y 150 ms y muestran `Corredor 3: paso 4`. Al terminar todos, muestra el tiempo de cada uno y quién ha ganado.

**Comprueba:** las líneas salen mezcladas y los tiempos aparecen después del último paso.

> [!tip]- Pista
> El ganador es el de menor duración. `Thread.sleep()` obliga a capturar `InterruptedException`.

---

## Bloque 2 · Recurso compartido (como PracticaExamen2)

### 3. Contador compartido (15 min)
Diez hilos suman 1 a un mismo contador, 1000 veces cada uno. Hazlo primero **sin** `synchronized` y después **con** él.

**Comprueba:** con `synchronized` sale siempre `10000`. Sin él, a veces sale menos. Si siempre sale bien, sube a 100000 veces.

> [!tip]- Pista
> Todos los hilos deben recibir **el mismo** objeto contador por el constructor.

### 4. Números y letras por turnos (30 min)
Dos hilos y una impresora. Uno imprime del 1 al 10 y el otro de la A a la J, **alternándose**.

**Comprueba:** sale siempre `1 A 2 B 3 C 4 D 5 E 6 F 7 G 8 H 9 I 10 J`.

> [!tip]- Pista
> La impresora guarda de quién es el turno. Quien no lo tiene espera con `wait()` dentro de un `while`; quien imprime cambia el turno y llama a `notifyAll()`.

### 5. Aparcamiento (30 min)
Un aparcamiento tiene 3 plazas y llegan 8 coches, cada uno en un hilo. El coche entra (o espera si está lleno), se queda entre 500 y 1500 ms y sale. Muestra las plazas ocupadas en cada entrada y salida.

**Comprueba:** nunca hay más de 3 ni menos de 0, y los 8 coches terminan.

> [!tip]- Pista
> Es un productor-consumidor: `entrar()` y `salir()` son los dos métodos `synchronized`. El coche duerme **fuera** de ellos.

---

## Bloque 3 · Servidor y cliente (como PracticaExamen3)

En todos: puerto `1234`, un hilo por cliente y **una línea de respuesta por cada mensaje**.

### 6. Servidor calculadora (35 min)
| El cliente envía | El servidor responde |
|---|---|
| `suma 3 4` | `7` |
| `resta 10 4` | `6` |
| `mayus hola` | `HOLA` |
| `bye` | nada, cierra |
| cualquier otra cosa | `ERROR` |

**Comprueba:** `suma a b` y `suma 3` responden `ERROR` y la conexión sigue abierta.

> [!tip]- Pista
> `linea.split(" ")` separa las palabras. Mira cuántas hay antes de usarlas y captura `NumberFormatException`.

### 7. Contraseña con tres intentos (30 min)
Como PracticaExamen3, pero el cliente tiene 3 intentos. El servidor responde `OK`, `FALLO` o, en el tercer fallo, `BLOQUEADO` y cierra.

**Comprueba:** acertar al tercer intento deja entrar. Cerrar el cliente a medias no produce ninguna excepción en el servidor.

> [!tip]- Pista
> Cuenta los intentos en una variable local del manejador. El bucle sigue mientras no haya acertado **y** queden intentos.

### 8. Contador de todos (30 min)
El servidor guarda un número común a todos los clientes. `sumar` le suma 1 y responde el valor nuevo; `ver` responde el actual; `bye` sale.

**Comprueba:** lo que suma un cliente lo ve otro.

> [!tip]- Pista
> El objeto contador se crea **una vez** en el servidor y se pasa a cada manejador. Sus métodos son `synchronized`.

---

## Simulacro

### 9. Reserva de entradas (45 min, sin pistas ni apuntes)
Servidor multihilo con contraseña y 10 entradas disponibles.

| El cliente envía | El servidor responde |
|---|---|
| contraseña correcta | `OK` |
| contraseña incorrecta | `FALLO` y cierra |
| `libres` | número de entradas que quedan |
| `reservar 3` | `RESERVADAS` o `NO HAY SUFICIENTES` |
| `bye` | nada, cierra |

Escribe también el cliente.

**Comprueba**
- [ ] Con dos clientes, entre los dos nunca reservan más de 10.
- [ ] `reservar -5` y `reservar abc` no cambian las entradas ni rompen nada.
- [ ] Un cliente callado no bloquea a los demás.
- [ ] Cerrar el cliente sin `bye` no produce excepciones de `null`.
