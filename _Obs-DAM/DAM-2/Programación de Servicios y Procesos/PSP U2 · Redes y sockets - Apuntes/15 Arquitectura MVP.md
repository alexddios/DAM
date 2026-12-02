---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, hilos]
---
# 15 · Arquitectura MVP
← [[00 Índice]] · Anterior: [[14 Crear hilos start() y run()]] · Siguiente: [[16 Agregación tiene un…]]

> [!tip] La idea
> El **Presenter** está en medio: la vista pinta y el modelo sabe.
>
> 🧠 Un restaurante: la sala es la vista, la cocina el modelo y el camarero el presentador. El cliente no entra en cocina.

## Quédate con esto
- **Model**: lógica de negocio y datos
- **View**: muestra y recoge eventos, **sin lógica de negocio**
- **Presenter**: intermediario que actualiza modelo y vista
- Cada capa tiene su interfaz: `IModel`, `IView`, `IPresenter`
- Las dependencias se crean **fuera** (en `main`) y se inyectan por constructor

## Teoría
MVP es una evolución de MVC para separar estrictamente la lógica de negocio de la interfaz.

### Diseño por contratos
Ninguna capa conoce la implementación real de otra. `MyView` implementa `IView`, `MyModel` implementa `IModel` y `MyPresenter` implementa `IPresenter`. El presentador recibe `IView` e `IModel`, así que no sabe nada de las clases concretas.

### Inyección de dependencias
El montaje se hace en un nivel superior, como `main`, no dentro de las clases:

```java
// Se instancian las implementaciones concretas
IView v = new MyView();
IModel m = new MyModel();

// Se inyectan en el presentador a través del constructor
IPresenter p = new MyPresenter(v, m);
```

## Esquemas
### Quién habla con quién
```mermaid
flowchart LR
  n0["View<br/><small>el usuario pulsa</small>"]
  n1["Presenter<br/><small>decide</small>"]
  n2["Model<br/><small>cambia datos</small>"]
  n3["View<br/><small>el Presenter la actualiza</small>"]
  n0 --> n1 --> n2 --> n3
```

### Responsabilidades
| Capa | Hace | No hace |
|---|---|---|
| Model | Reglas y datos | Pintar |
| View | Mostrar y capturar eventos | Lógica de negocio |
| Presenter | Coordinar | Conocer las clases concretas |

## Trampas
> [!warning] Donde se cae
> - Meter lógica de negocio en la vista
> - Hacer `new MyModel()` dentro del presentador

## Preguntas de examen
> [!question]- 1. ¿Qué regla fundamental cumple la vista?
> No contiene lógica de negocio.

> [!question]- 2. ¿Para qué sirven las interfaces en MVP?
> Para que ninguna capa dependa de la implementación concreta de otra.

> [!question]- 3. ¿Dónde se ensamblan las piezas?
> En un nivel superior, como main, inyectándolas por constructor.
