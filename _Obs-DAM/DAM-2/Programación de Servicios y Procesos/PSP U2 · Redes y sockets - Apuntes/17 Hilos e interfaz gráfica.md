---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, hilos]
---
# 17 · Hilos e interfaz gráfica
← [[00 Índice]] · Anterior: [[16 Agregación tiene un…]] · Siguiente: [[18 Productor-consumidor]]

> [!tip] La idea
> Swing pinta en **su propio hilo**: ojo al tocar la interfaz desde otro.
>
> 🧠 Solo el rotulista oficial escribe en la pizarra; los demás le pasan una nota.

## Quédate con esto
- Swing actualiza la interfaz en el **Event Dispatch Thread** (EDT)
- Modificarla desde otro hilo puede dar errores o bloqueos
- Una **clase interna anónima** dentro de la vista ve sus atributos
- Ver los componentes **no** hace seguro tocarlos: `SwingUtilities.invokeLater`

## Teoría
Las interfaces Swing manejan sus actualizaciones en un hilo exclusivo, el *Event Dispatch Thread*. Si un hilo secundario modifica un botón o un texto directamente, pueden ocurrir errores de sincronización o bloqueos.

### Clases internas anónimas
Es común definir el hilo dentro de la clase de la vista; así `run()` tiene acceso directo a sus atributos y métodos.

```java
// Dentro de la clase MyView
Thread miHilo = new Thread(new Runnable() {
    @Override
    public void run() {
        // Al ser una clase interna, este hilo "ve" los componentes de la vista
        miBoton.setText("Procesando...");
        actualizarBarraDeProgreso();
    }
});
miHilo.start();
```

> [!warning] Revisa esto de tus notas
> La clase anónima solo da **acceso** a los componentes; no resuelve el problema del EDT. Ese ejemplo sigue modificando el botón desde un hilo secundario.

> [!note] Ampliación (no está en tus notas)
> En Swing, el cambio visual se envía al EDT:
> `SwingUtilities.invokeLater(new Runnable() { public void run() { miBoton.setText("Listo"); } });`

## Esquemas
### Reparto de trabajo
| Hilo secundario | EDT |
|---|---|
| Tareas largas | Pinta y atiende eventos |
| No toca la interfaz directamente | No debe quedarse ocupado |

## Trampas
> [!warning] Donde se cae
> - Creer que la clase anónima hace segura la modificación de la interfaz
> - Llamar a `setText` desde un hilo secundario

## Preguntas de examen
> [!question]- 1. ¿Qué es el EDT?
> El hilo exclusivo de Swing para actualizar la interfaz y atender eventos.

> [!question]- 2. ¿Qué ventaja da la clase interna anónima?
> El run() accede directamente a los atributos y métodos de la vista.

> [!question]- 3. ¿Cómo se actualiza Swing de forma segura desde otro hilo?
> Con SwingUtilities.invokeLater (ampliación).
