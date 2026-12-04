# Productor-consumidor 4: parar la simulación (35 min)

Los hilos no tienen un número fijo de vueltas: trabajan hasta que `Main` los interrumpe.

**Ya dado:** `Main`, `IAlmacen`, `Registro`. **Escribe tú:** `Almacen`, `Productor` y `Consumidor`.

- `Almacen`: como siempre, entre 0 y su capacidad.
- `Productor`: hasta que lo interrumpan, duerme 5 ms, pone una unidad y la apunta justo después.
- `Consumidor`: hasta que lo interrumpan, duerme 10 ms, saca una unidad y la apunta justo después.
- Al interrumpirlos, los hilos deben **terminar**.

**Está bien si** muestra `CORRECTO` en varias ejecuciones.
