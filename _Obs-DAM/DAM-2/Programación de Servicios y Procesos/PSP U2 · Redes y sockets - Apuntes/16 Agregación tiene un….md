---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, hilos]
---
# 16 · Agregación: tiene un…
← [[00 Índice]] · Anterior: [[15 Arquitectura MVP]] · Siguiente: [[17 Hilos e interfaz gráfica]]

> [!tip] La idea
> Un objeto **tiene** otros objetos y los guarda en una colección.
>
> 🧠 Un coche tiene ruedas: las montas, las cambias y preguntas su presión a través del coche.

## Quédate con esto
- Relación «tiene un»
- El contenedor guarda referencias en un array o `ArrayList`
- Ofrece métodos sin exponer la colección
- Los objetos contenidos se crean aparte y se le añaden

## Teoría
La clase `Car` gestiona objetos `Wheel`:

- `addWheel(Wheel w)`: añade una rueda.
- `setWheel(Wheel w, int index)`: asigna o reemplaza en una posición.
- `getPressure()`: recorre las ruedas y devuelve información de su presión.
- `getWeight()`: calcula el peso total del vehículo.

```java
Car c = new Car();

// Las ruedas se instancian de forma independiente
Wheel w1 = new Wheel();
Wheel w2 = new Wheel();

// Se agregan al objeto contenedor
c.addWheel(w1);
c.addWheel(w2);
```

## Esquemas
### Coche y ruedas
- `Car`
  - `Wheel` w1
  - `Wheel` w2
  - `Wheel` w3
  - `Wheel` w4

## Trampas
> [!warning] Donde se cae
> - Confundirlo con herencia: una rueda **no es** un coche
> - Exponer la lista interna en vez de ofrecer métodos

## Preguntas de examen
> [!question]- 1. ¿Qué relación expresa la agregación?
> «Tiene un»: un objeto contiene referencias a otros.

> [!question]- 2. ¿Con qué estructura se implementa?
> Un array o un ArrayList.
