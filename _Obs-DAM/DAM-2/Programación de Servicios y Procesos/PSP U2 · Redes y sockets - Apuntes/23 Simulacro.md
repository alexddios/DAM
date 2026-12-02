---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, simulacro]
---
# Simulacro
← [[00 Índice]]

> [!info] 40 minutos, sin apuntes
> Es de práctica, no el examen real.

## A. Teoría
1. Compara switch y router (capa, dirección, tabla y broadcast).

> [!success]- Soluciones
> 1. Switch: capa 2, MAC, tabla MAC → puerto, propaga broadcast. Router: capa 3, IP, enrutamiento, lo bloquea.

## A. Teoría
2. Explica TCP frente a UDP y dibuja el three-way handshake.

> [!success]- Soluciones
> 2. TCP: con conexión y fiable; UDP: sin conexión ni garantías. SYN, SYN+ACK, ACK.

## A. Teoría
3. ¿Qué es el ARP spoofing y cómo se mitiga?

> [!success]- Soluciones
> 3. Respuestas ARP falsas para colocarse en medio. Cifrado extremo a extremo e inspección ARP dinámica.

## B. Casos
4. Dos webs en 192.168.1.10 y .11 y una IP pública. Escribe las reglas y las URL.

> [!success]- Soluciones
> 4. 80 → .10:80 y 81 → .11:80; http://IP y http://IP:81. Para ambas en el 80, proxy inverso.

## B. Casos
5. Traza el viaje de una petición a https://example.com desde 192.168.1.10.

> [!success]- Soluciones
> 5. DNS, destino externo, ARP del router, switch, handshake al 443, PAT, respuesta por tabla NAT, TLS y HTTP.

## C. Código
6. Escribe de memoria un servidor que lea una línea y la devuelva con `Echo: `.

> [!success]- Soluciones
> 6. Compara con la plantilla «Servidor TCP mínimo»: ServerSocket, accept, BufferedReader, PrintWriter con autoflush y try-with-resources.

## C. Código
7. Escribe el cliente y gestiona que el servidor no esté.

> [!success]- Soluciones
> 7. Compara con «Cliente TCP mínimo»: Socket(host, port), println, readLine y catch de ConnectException.

## D. Hilos
8. Explica start() frente a run() y por qué se prefiere Runnable.

> [!success]- Soluciones
> 8. start() crea el hilo que ejecuta run(); run() directo es secuencial. Runnable deja libre la herencia.

## D. Hilos
9. Dibuja MVP con sus interfaces y escribe el montaje en main.

> [!success]- Soluciones
> 9. MyView, MyModel y MyPresenter implementan IView, IModel e IPresenter; new MyPresenter(v, m).

## D. Hilos
10. Escribe un Manager con add() y remove() para un almacén limitado.

> [!success]- Soluciones
> 10. Compara con la plantilla: synchronized, while + wait() y notifyAll().
