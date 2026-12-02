---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, plan]
---
# Plan de estudio
← [[00 Índice]]

> [!warning] Prueba: 4 dic 2026

> [!info] El examen del viernes es solo práctico (hilos y comunicaciones). La teoría entra más adelante.

Método: escribe en un proyecto vacío, compila y ejecuta; solo después compara con tu proyecto.

## Mié 2 · Práctico de hilos: rehaz PracticaExamen desde cero y el núcleo de MiProductorConsumidor (Resource, Producer, Consumer, interrupt y join)
- [ ] Repasa [[14 Crear hilos start() y run()]] y [[18 Productor-consumidor]] (25 min) #estudio/examen 📅 2026-12-02
- [ ] `PracticaExamen` en un proyecto vacío: 10 `Runnable`, `start()`, `join()` y tiempo de cada hilo (30 min) #estudio/examen 📅 2026-12-02
- [ ] `Resource` con `synchronized`, `while` + `wait()` y `notifyAll()` (30 min) #estudio/examen 📅 2026-12-02
- [ ] `Producer`, `Consumer` y un `main` de prueba; pararlos con `interrupt()` y `join()` (40 min) #estudio/examen 📅 2026-12-02

## Jue 3 · Práctico de comunicaciones: servidor secuencial, servidor multihilo y cliente. Después, pausa, invokeLater y MVP del productor-consumidor
- [ ] Repasa [[10 Sockets bind, accept y buffer]], [[11 Cliente y servidor en Java]] y [[12 Servidor secuencial o multihilo]] (30 min) #estudio/examen 📅 2026-12-03
- [ ] `ScoreServer`: `accept()`, streams y mensajes `get`, `score`, `bye` (40 min) #estudio/examen 📅 2026-12-03
- [ ] `ThreadScoreServer` + `ThreadScoreHandler` y `HighScores` con `synchronized` (30 min) #estudio/examen 📅 2026-12-03
- [ ] `Model` del cliente: conectar, pedir puntuaciones, enviar y despedirse (35 min) #estudio/examen 📅 2026-12-03
- [ ] Productor-consumidor: pausa, `Watcher`, `invokeLater`, botones con `ActionListener` y MVP (45 min). Antes, [[17 Hilos e interfaz gráfica]] y [[15 Arquitectura MVP]] #estudio/examen 📅 2026-12-03

## Vie 4 · Por la mañana: ensayo de los dos proyectos sin mirar y repaso solo de lo que falle
- [ ] Ensayo sin mirar: productor y consumidor sobre un recurso (30 min) #estudio/examen 📅 2026-12-04
- [ ] Ensayo sin mirar: servidor multihilo y cliente que se conecte (40 min) #estudio/examen 📅 2026-12-04
- [ ] Repasa solo lo que haya fallado, con [[19 Plantillas]] #estudio/examen 📅 2026-12-04

## Ya hecho (teoría)
- [x] [[01 Modelos de capas OSI y TCP IP]] #estudio/examen 📅 2026-12-02 ✅ 2026-12-02
- [x] [[02 Direcciones MAC e IP]] #estudio/examen 📅 2026-12-02 ✅ 2026-12-02
- [x] [[03 Puertos]] #estudio/examen 📅 2026-12-02 ✅ 2026-12-02
- [x] [[04 Switch y router]] #estudio/examen 📅 2026-12-02 ✅ 2026-12-02
- [x] [[14 Crear hilos start() y run()]] #estudio/examen 📅 2026-12-02 ✅ 2026-12-02
- [x] [[15 Arquitectura MVP]] #estudio/examen 📅 2026-12-02 ✅ 2026-12-02
- [x] [[16 Agregación tiene un…]] #estudio/examen 📅 2026-12-02 ✅ 2026-12-02
