---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, repaso]
---
# Preguntas de repaso
← [[00 Índice]]

> [!info] Cómo usarlo
> Responde antes de abrir cada desplegable.

## Modelos de capas: OSI y TCP/IP → [[01 Modelos de capas OSI y TCP IP]]
> [!question]- 1. ¿Para qué sirve dividir la comunicación en capas?
> Para diagnosticar por niveles y programar cada capa sobre la anterior sin conocer sus detalles.

> [!question]- 2. ¿Cuántas capas tienen OSI y TCP/IP?
> OSI tiene 7 y TCP/IP agrupa en 4.

> [!question]- 3. ¿Qué es la encapsulación?
> Cada capa añade su cabecera al bajar por la pila; el receptor las va retirando al subir.

> [!question]- 4. ¿Cómo se llama la unidad de datos en las capas 4, 3 y 2?
> Segmento o datagrama, paquete y trama.

## Direcciones: MAC e IP → [[02 Direcciones MAC e IP]]
> [!question]- 5. ¿Por qué no se puede acceder desde Internet a 192.168.1.10?
> Es una IP privada: no se enruta en Internet y se repite en millones de redes.

> [!question]- 6. ¿Es 172.32.0.5 privada?
> No. El rango privado va de 172.16.0.0 a 172.31.255.255.

> [!question]- 7. ¿Qué es la puerta de enlace?
> La IP del router de la LAN al que se envía el tráfico destinado fuera de la red.

> [!question]- 8. ¿Para qué sirve `localhost`?
> Se refiere a la propia máquina (127.0.0.1): sirve para probar cliente y servidor en un equipo.

> [!question]- 9. ¿Cuándo hace falta una IP estática?
> En servidores, para que los clientes los encuentren siempre en la misma dirección.

## Puertos → [[03 Puertos]]
> [!question]- 10. ¿Cuántos puertos hay?
> 65.536, numerados del 0 al 65535.

> [!question]- 11. ¿En qué rango están el 3306 y el 443?
> 3306 es registrado (1024–49151); 443 es del sistema (0–1023).

> [!question]- 12. ¿Qué diferencia hay entre Telnet y SSH?
> Telnet envía en texto plano; SSH cifra.

> [!question]- 13. ¿Qué puerto recibe un cliente al conectarse?
> Uno efímero que le asigna el sistema operativo.

## Switch y router → [[04 Switch y router]]
> [!question]- 14. ¿Qué hace un switch si no conoce la MAC de destino?
> Inunda: envía por todos los puertos menos el de entrada.

> [!question]- 15. ¿Cómo aprende el switch?
> Anota la MAC de origen de cada trama y el puerto por el que llegó.

> [!question]- 16. ¿Para qué sirve STP?
> Para evitar bucles entre switches bloqueando enlaces redundantes.

> [!question]- 17. ¿Qué es la ruta por defecto?
> 0.0.0.0/0: adonde va lo que no coincide con ninguna otra regla.

## Ping, ARP y ARP spoofing → [[05 Ping, ARP y ARP spoofing]]
> [!question]- 18. ¿Qué protocolo usa ping?
> ICMP.

> [!question]- 19. ¿A qué MAC se envía una petición ARP?
> A la de broadcast, FF:FF:FF:FF:FF:FF.

> [!question]- 20. Si el destino está en Internet, ¿qué MAC lleva la trama? ¿Y qué IP el paquete?
> La MAC de la puerta de enlace; la IP sigue siendo la del servidor remoto.

> [!question]- 21. ¿Por qué es posible el ARP spoofing?
> Porque ARP no tiene autenticación.

> [!question]- 22. ¿Cómo se mitiga?
> Con cifrado extremo a extremo e inspección ARP dinámica.

## NAT y PAT → [[06 NAT y PAT]]
> [!question]- 23. ¿Qué diferencia hay entre NAT y PAT?
> NAT traduce direcciones IP; PAT traduce además puertos, y así muchos equipos comparten una IP.

> [!question]- 24. Diez equipos visitan la misma web: ¿cómo sabe el router de quién es cada respuesta?
> Asigna un puerto público distinto a cada conversación y lo anota en su tabla.

> [!question]- 25. ¿Qué es el NAT dinámico (Cisco)?
> Asignar a cada equipo una IP libre de un conjunto de públicas mientras la necesita.

> [!question]- 26. ¿Por qué las respuestas entran sin configurar nada?
> Porque la petición saliente ya creó una entrada en la tabla NAT.

## Reenvío de puertos → [[07 Reenvío de puertos]]
> [!question]- 27. Dos servidores SSH en casa y una IP pública: ¿qué reglas?
> Dos puertos públicos distintos, p. ej. 22 → PC1:22 y 2222 → PC2:22.

> [!question]- 28. ¿Por qué el servidor necesita IP privada fija?
> Si cambia, la regla deja de apuntar a él.

> [!question]- 29. ¿Qué es un proxy inverso aquí?
> Un servidor que recibe el puerto 80 y reparte según el nombre de dominio.

> [!question]- 30. ¿Quién decide a qué equipo va cada petición?
> El router, con sus reglas.

## Firewall e iptables → [[08 Firewall e iptables]]
> [!question]- 31. ¿Qué es más difícil de escanear, un puerto cerrado o filtrado?
> El filtrado, porque no hay respuesta.

> [!question]- 32. ¿Con qué se consulta la tabla de enrutamiento?
> Con `ip route`.

> [!question]- 33. ¿Qué es netfilter?
> El subsistema del núcleo Linux que filtra y hace NAT.

## TCP, UDP y modelos → [[09 TCP, UDP y modelos]]
> [!question]- 34. ¿Cuáles son los tres pasos del handshake?
> SYN, SYN+ACK y ACK.

> [!question]- 35. ¿Por qué un videojuego suele usar UDP?
> Prima la rapidez; un dato perdido importa menos que el retraso.

> [!question]- 36. ¿Qué añade HTTPS a HTTP?
> Cifrado mediante TLS.

> [!question]- 37. ¿Qué es P2P?
> Un modelo en el que cada nodo actúa a la vez como cliente y servidor.

## Sockets: bind, accept y buffer → [[10 Sockets bind, accept y buffer]]
> [!question]- 38. ¿Qué hace `accept()`?
> Bloquea hasta que llega un cliente y devuelve un Socket conectado con él.

> [!question]- 39. ¿Qué distingue dos conexiones en el mismo puerto del servidor?
> La pareja completa de extremos: la IP y el puerto de cada cliente.

> [!question]- 40. ¿Qué excepción salta si el puerto ya está ocupado?
> BindException.

> [!question]- 41. ¿Para qué sirve el buffer?
> Guarda los datos recibidos hasta que el programa los lee.

## Cliente y servidor en Java → [[11 Cliente y servidor en Java]]
> [!question]- 42. ¿Qué significa el `true` en `new PrintWriter(out, true)`?
> Autoflush: cada println envía los datos al momento.

> [!question]- 43. ¿Qué línea del servidor bloquea hasta que llega un cliente?
> `serverSocket.accept()`.

> [!question]- 44. ¿Por qué usar try-with-resources?
> Cierra sockets y streams aunque haya una excepción.

> [!question]- 45. ¿Qué necesita saber el cliente?
> La IP o nombre del servidor y el puerto.

## Servidor secuencial o multihilo → [[12 Servidor secuencial o multihilo]]
> [!question]- 46. ¿Qué le pasa al segundo cliente en un servidor secuencial?
> Espera en cola hasta que el servidor vuelve a accept().

> [!question]- 47. ¿Qué hace el hilo principal de un servidor multihilo?
> Aceptar conexiones y lanzar un hilo por cada una.

> [!question]- 48. ¿Qué riesgo tiene crear hilos sin límite?
> Agotar recursos; se usa un pool.

## Todo junto: abrir una web → [[13 Todo junto abrir una web]]
> [!question]- 49. Enumera en orden lo que ocurre al abrir una web.
> DNS, decidir que es externo, ARP del router, switch, handshake, PAT, respuesta y TLS/HTTP.

> [!question]- 50. ¿Por qué no hace falta reenvío de puertos?
> Porque la petición saliente ya creó la entrada en la tabla NAT.

> [!question]- 51. ¿Qué cambiaría si el PC fuera el servidor?
> Haría falta una regla de reenvío de puertos.

## Crear hilos: start() y run() → [[14 Crear hilos start() y run()]]
> [!question]- 52. ¿Por qué se recomienda Runnable frente a Thread?
> Java no tiene herencia múltiple: Runnable deja la herencia libre.

> [!question]- 53. ¿Qué diferencia hay entre run() y start()?
> start() crea un hilo nuevo que ejecuta run(); run() directo no crea ninguno.

> [!question]- 54. ¿Cuándo termina un hilo?
> Cuando termina de ejecutarse su método run().

> [!question]- 55. ¿Cuándo no conviene crear un hilo?
> En tareas minúsculas: cuesta más crearlo que ejecutarlas.

## Arquitectura MVP → [[15 Arquitectura MVP]]
> [!question]- 56. ¿Qué regla fundamental cumple la vista?
> No contiene lógica de negocio.

> [!question]- 57. ¿Para qué sirven las interfaces en MVP?
> Para que ninguna capa dependa de la implementación concreta de otra.

> [!question]- 58. ¿Dónde se ensamblan las piezas?
> En un nivel superior, como main, inyectándolas por constructor.

## Agregación: tiene un… → [[16 Agregación tiene un…]]
> [!question]- 59. ¿Qué relación expresa la agregación?
> «Tiene un»: un objeto contiene referencias a otros.

> [!question]- 60. ¿Con qué estructura se implementa?
> Un array o un ArrayList.

## Hilos e interfaz gráfica → [[17 Hilos e interfaz gráfica]]
> [!question]- 61. ¿Qué es el EDT?
> El hilo exclusivo de Swing para actualizar la interfaz y atender eventos.

> [!question]- 62. ¿Qué ventaja da la clase interna anónima?
> El run() accede directamente a los atributos y métodos de la vista.

> [!question]- 63. ¿Cómo se actualiza Swing de forma segura desde otro hilo?
> Con SwingUtilities.invokeLater (ampliación).

## Productor-consumidor → [[18 Productor-consumidor]]
> [!question]- 64. Nombra los cuatro actores.
> Productor, consumidor, recurso y gestor.

> [!question]- 65. ¿Qué evita synchronized en add() y remove()?
> Las condiciones de carrera sobre el recurso compartido.

> [!question]- 66. ¿Cuándo se bloquea cada uno?
> El consumidor si no hay recursos; el productor si el almacén está lleno.

> [!question]- 67. ¿Qué hace notifyAll()?
> Despierta a los hilos que esperan en ese monitor para que vuelvan a comprobar la condición.

## Transversales
> [!question]- 68. Diferencia entre tabla MAC, tabla ARP, tabla de enrutamiento y tabla NAT.
> MAC: MAC → puerto físico (switch). ARP: IP → MAC (equipos y routers). Enrutamiento: red → interfaz o salto. NAT: IP y puerto públicos ↔ privados.

> [!question]- 69. Una web propia no se ve desde fuera pero sí en casa. ¿Qué revisas?
> Regla de reenvío, IP fija del servidor, su firewall y que la prueba se haga desde fuera.

> [!question]- 70. ¿Qué direcciones cambian de tramo en tramo y cuáles no?
> Las MAC cambian en cada tramo. La IP de destino se mantiene hacia el servidor (salvo traducción NAT en el router).

> [!question]- 71. ¿Qué diferencia hay entre «puerto» de un switch y «puerto» TCP?
> El del switch es una boca física; el TCP es un número de 16 bits que identifica un servicio.

> [!question]- 72. ¿Por qué TCP necesita handshake y UDP no?
> TCP está orientado a conexión; UDP envía datagramas independientes.

> [!question]- 73. ¿Puede un mismo puerto del servidor tener varios clientes?
> Sí: cada conexión se distingue por la pareja completa de extremos.

> [!question]- 74. ¿En qué se parecen un servidor multihilo y productor-consumidor?
> Ambos reparten trabajo entre hilos y deben proteger lo que comparten.

> [!question]- 75. En MVP, ¿dónde pondrías el Manager?
> En el modelo: es lógica y datos, no interfaz.
