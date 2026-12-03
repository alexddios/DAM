# Simulacro de hilos (45 min)

Un almacén con capacidad limitada, 2 productores y 4 consumidores.

**Ya dado (no lo cambies):** `Main`, `IAlmacen`, `Registro`.

**Escribe tú:** `Almacen`, `Productor` y `Consumidor`.

- `Almacen` implementa `IAlmacen`. Empieza vacío. El stock nunca baja de 0 ni supera la capacidad.
- `Productor` es un `Runnable`: pone las unidades que le indiquen y apunta cada una en el `Registro`.
- `Consumidor` es un `Runnable`: lo mismo, sacando.

Mira en `Main` qué recibe cada constructor. Hasta que existan las tres clases no compila.

**Está bien si** el programa termina y muestra `CORRECTO` en varias ejecuciones seguidas.
