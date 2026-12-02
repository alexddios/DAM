---
tags: [dam, programacion-de-servicios-y-procesos, examen, psp, test]
---
# Test tipo examen
← [[00 Índice]]

> [!info] Cómo usarlo
> 56 preguntas con 4 opciones. Anota tus respuestas y **luego** abre cada desplegable. Son de práctica, no las del examen.

## Modelos de capas: OSI y TCP/IP → [[01 Modelos de capas OSI y TCP IP]]

> [!question] 1. ¿En qué capa OSI se identifican los procesos mediante puertos?
> - a) Red (3)
> - b) Transporte (4)
> - c) Sesión (5)
> - d) Enlace (2)
>
> > [!success]- Respuesta
> > **b**. Los puertos pertenecen a la capa de transporte.

> [!question] 2. ¿Qué capa de TCP/IP agrupa las capas OSI 5, 6 y 7?
> - a) Transporte
> - b) Internet
> - c) Acceso a red
> - d) Aplicación
>
> > [!success]- Respuesta
> > **d**. Aplicación reúne sesión, presentación y aplicación.

> [!question] 3. ¿Cuál es la unidad de datos de la capa de enlace?
> - a) Trama
> - b) Paquete
> - c) Segmento
> - d) Bit
>
> > [!success]- Respuesta
> > **a**. Paquete es de red y segmento de transporte.

## Direcciones: MAC e IP → [[02 Direcciones MAC e IP]]

> [!question] 4. ¿Cuál de estas direcciones es privada?
> - a) 172.32.0.1
> - b) 192.169.1.1
> - c) 172.20.5.9
> - d) 11.0.0.4
>
> > [!success]- Respuesta
> > **c**. 172.20 está entre 172.16 y 172.31.

> [!question] 5. ¿Qué dirección MAC es la de broadcast?
> - a) 00:00:00:00:00:00
> - b) FF:FF:FF:FF:FF:FF
> - c) 127:0:0:0:0:1
> - d) AA:BB:CC:DD:EE:FF
>
> > [!success]- Respuesta
> > **b**. Todo a unos: la reciben todos en la LAN.

> [!question] 6. ¿Qué protocolo asigna las IP dinámicas?
> - a) ARP
> - b) DNS
> - c) ICMP
> - d) DHCP
>
> > [!success]- Respuesta
> > **d**. DNS resuelve nombres; ARP obtiene MAC.

## Puertos → [[03 Puertos]]

> [!question] 7. ¿Qué puerto usa SSH?
> - a) 22
> - b) 23
> - c) 25
> - d) 21
>
> > [!success]- Respuesta
> > **a**. 23 es Telnet, 25 SMTP y 21 FTP.

> [!question] 8. ¿A qué rango pertenece el puerto 8080?
> - a) Del sistema
> - b) Efímero
> - c) Registrado
> - d) Reservado a UDP
>
> > [!success]- Respuesta
> > **c**. Está entre 1024 y 49151.

> [!question] 9. ¿Qué servicio usa el puerto 53?
> - a) SMTP
> - b) SNMP
> - c) POP3
> - d) DNS
>
> > [!success]- Respuesta
> > **d**. 53 es resolución de nombres.

## Switch y router → [[04 Switch y router]]

> [!question] 10. ¿Qué relaciona la tabla de un switch?
> - a) IP con MAC
> - b) MAC con puerto físico
> - c) Red con interfaz
> - d) IP con puerto TCP
>
> > [!success]- Respuesta
> > **b**. IP con MAC es la tabla ARP.

> [!question] 11. ¿Qué dispositivo bloquea el broadcast?
> - a) Switch
> - b) Punto de acceso
> - c) Router
> - d) Cable cruzado
>
> > [!success]- Respuesta
> > **c**. El router separa dominios de broadcast.

> [!question] 12. ¿Qué protocolo evita la tormenta de broadcast?
> - a) STP
> - b) ARP
> - c) ICMP
> - d) DHCP
>
> > [!success]- Respuesta
> > **a**. STP bloquea enlaces redundantes.

## Ping, ARP y ARP spoofing → [[05 Ping, ARP y ARP spoofing]]

> [!question] 13. ¿Qué mensaje responde a un ping?
> - a) ARP Reply
> - b) SYN + ACK
> - c) Echo Reply
> - d) RST
>
> > [!success]- Respuesta
> > **c**. ICMP Echo Request → Echo Reply.

> [!question] 14. ¿Desde dónde puede hacerse un ARP spoofing?
> - a) Desde cualquier punto de Internet
> - b) Desde el servidor DNS
> - c) Desde el ISP únicamente
> - d) Desde la misma red local
>
> > [!success]- Respuesta
> > **d**. ARP no atraviesa routers.

> [!question] 15. Quieres leer la tabla ARP en Linux:
> - a) ip neigh
> - b) ip route
> - c) ping -c 4
> - d) iptables -L
>
> > [!success]- Respuesta
> > **a**. ip route es la tabla de enrutamiento.

## NAT y PAT → [[06 NAT y PAT]]

> [!question] 16. ¿Qué permite que muchos equipos compartan una única IP pública?
> - a) NAT estático 1 a 1
> - b) PAT
> - c) ARP
> - d) DHCP
>
> > [!success]- Respuesta
> > **b**. PAT distingue las conexiones por puerto.

> [!question] 17. Al salir un paquete con PAT, ¿qué sustituye el router?
> - a) IP y puerto de origen
> - b) IP y puerto de destino
> - c) Solo la MAC de destino
> - d) Solo el puerto de destino
>
> > [!success]- Respuesta
> > **a**. En la salida cambia el origen.

> [!question] 18. ¿Cuándo borra el router una entrada de PAT?
> - a) Nunca, salvo a mano
> - b) Al apagar un PC
> - c) Cuando la conversación termina o caduca
> - d) Cada vez que llega una respuesta
>
> > [!success]- Respuesta
> > **c**. Es temporal.

## Reenvío de puertos → [[07 Reenvío de puertos]]

> [!question] 19. ¿Qué cambia el router al aplicar una regla de reenvío a un paquete entrante?
> - a) IP de origen
> - b) IP y puerto de destino
> - c) Puerto de origen
> - d) MAC del cliente remoto
>
> > [!success]- Respuesta
> > **b**. El origen se conserva.

> [!question] 20. ¿Qué afirmación es cierta?
> - a) El puerto externo debe ser igual al interno
> - b) La regla caduca a los pocos minutos
> - c) Dos destinos pueden compartir puerto externo
> - d) El puerto externo puede diferir del interno
>
> > [!success]- Respuesta
> > **d**. Por ejemplo 8080 → 80.

> [!question] 21. ¿Desde dónde conviene probar la regla?
> - a) Desde fuera de la LAN
> - b) Desde el propio servidor
> - c) Desde otro PC de casa
> - d) Desde la web del router
>
> > [!success]- Respuesta
> > **a**. Por el NAT loopback.

## Firewall e iptables → [[08 Firewall e iptables]]

> [!question] 22. Un puerto TCP responde con RST. Está…
> - a) Filtrado
> - b) Abierto
> - c) Cerrado
> - d) Reenviado
>
> > [!success]- Respuesta
> > **c**. El filtrado no contesta.

> [!question] 23. ¿Cuál es la sucesora de iptables?
> - a) netfilter
> - b) nftables
> - c) ip route
> - d) iproute2
>
> > [!success]- Respuesta
> > **b**. netfilter es el subsistema del núcleo.

## TCP, UDP y modelos → [[09 TCP, UDP y modelos]]

> [!question] 24. ¿Cuál es el segundo paso del handshake?
> - a) SYN
> - b) ACK
> - c) SYN + ACK
> - d) RST
>
> > [!success]- Respuesta
> > **c**. Lo envía el servidor.

> [!question] 25. ¿Qué clase Java corresponde a UDP?
> - a) ServerSocket
> - b) DatagramSocket
> - c) Socket
> - d) PrintWriter
>
> > [!success]- Respuesta
> > **b**. Socket y ServerSocket son TCP.

> [!question] 26. ¿Qué NO garantiza TCP?
> - a) El orden
> - b) La entrega
> - c) La ausencia de duplicados
> - d) La confidencialidad
>
> > [!success]- Respuesta
> > **d**. Sin TLS viaja en claro.

## Sockets: bind, accept y buffer → [[10 Sockets bind, accept y buffer]]

> [!question] 27. ¿Qué puerto local usa el socket que devuelve `accept()`?
> - a) El mismo que el ServerSocket
> - b) Uno efímero nuevo
> - c) El del cliente
> - d) El siguiente libre
>
> > [!success]- Respuesta
> > **a**. Solo cambia el extremo remoto.

> [!question] 28. ¿Qué hace `new ServerSocket(5000)`?
> - a) connect
> - b) accept
> - c) bind y listen
> - d) Solo reserva un buffer
>
> > [!success]- Respuesta
> > **c**. Deja el puerto abierto.

> [!question] 29. Un cliente llama a un puerto sin servidor. Recibe:
> - a) BindException
> - b) ConnectException
> - c) UnknownHostException
> - d) Un mensaje vacío
>
> > [!success]- Respuesta
> > **b**. Conexión rechazada.

## Cliente y servidor en Java → [[11 Cliente y servidor en Java]]

> [!question] 30. ¿Qué clase usa el cliente para conectarse?
> - a) ServerSocket
> - b) DatagramPacket
> - c) Socket
> - d) BufferedReader
>
> > [!success]- Respuesta
> > **c**. ServerSocket es del servidor.

> [!question] 31. `readLine()` no termina. Causa probable:
> - a) El otro extremo usó print
> - b) El puerto es mayor de 1024
> - c) Se usó try-with-resources
> - d) El servidor usa localhost
>
> > [!success]- Respuesta
> > **a**. Falta el salto de línea.

> [!question] 32. ¿Qué pasa al ejecutar `new ServerSocket(80)` en Linux sin root?
> - a) ConnectException
> - b) Escucha en otro puerto
> - c) Se queda bloqueado
> - d) BindException
>
> > [!success]- Respuesta
> > **d**. Los puertos bajos requieren privilegios.

## Servidor secuencial o multihilo → [[12 Servidor secuencial o multihilo]]

> [!question] 33. ¿Cuántos clientes atiende a la vez un servidor secuencial?
> - a) Uno
> - b) Dos
> - c) Tantos como puertos
> - d) Tantos como hilos
>
> > [!success]- Respuesta
> > **a**. De uno en uno.

> [!question] 34. ¿Qué clase gestiona un pool de hilos?
> - a) ServerSocket
> - b) DatagramSocket
> - c) ExecutorService
> - d) PrintWriter
>
> > [!success]- Respuesta
> > **c**. Limita el número de hilos.

## Todo junto: abrir una web → [[13 Todo junto abrir una web]]

> [!question] 35. ¿Qué ocurre primero al escribir una URL?
> - a) Handshake
> - b) Resolución DNS
> - c) PAT
> - d) TLS
>
> > [!success]- Respuesta
> > **b**. Sin IP no hay a quién conectarse.

> [!question] 36. ¿De qué equipo pregunta el PC la MAC para llegar a example.com?
> - a) Del servidor web
> - b) Del switch
> - c) Del DNS remoto
> - d) De la puerta de enlace
>
> > [!success]- Respuesta
> > **d**. El destino está fuera de la LAN.

## Crear hilos: start() y run() → [[14 Crear hilos start() y run()]]

> [!question] 37. Se llama a `hilo.run()` desde main. ¿Dónde se ejecuta?
> - a) En un hilo nuevo
> - b) En el hilo de main
> - c) En el hilo de Swing
> - d) No se ejecuta
>
> > [!success]- Respuesta
> > **b**. Es una llamada normal a un método.

> [!question] 38. ¿Qué interfaz se implementa para crear un hilo sin gastar la herencia?
> - a) Callback
> - b) Thread
> - c) Runnable
> - d) ActionListener
>
> > [!success]- Respuesta
> > **c**. Thread es una clase, no una interfaz.

> [!question] 39. ¿Qué método hay que sobrescribir?
> - a) start()
> - b) main()
> - c) init()
> - d) run()
>
> > [!success]- Respuesta
> > **d**. start() no se toca.

## Arquitectura MVP → [[15 Arquitectura MVP]]

> [!question] 40. ¿Quién actualiza el modelo tras un evento del usuario?
> - a) La vista
> - b) El presentador
> - c) El propio modelo
> - d) El hilo de Swing
>
> > [!success]- Respuesta
> > **b**. La vista solo avisa.

> [!question] 41. ¿Qué recibe el constructor del presentador?
> - a) `MyView` y `MyModel` como tipos
> - b) Nada: los crea él
> - c) `IView` e `IModel`
> - d) Un `Thread` por capa
>
> > [!success]- Respuesta
> > **c**. Depende de interfaces.

## Agregación: tiene un… → [[16 Agregación tiene un…]]

> [!question] 42. ¿Cuál es un ejemplo de agregación?
> - a) Un coche es un vehículo
> - b) Un coche tiene ruedas
> - c) Una clase implementa Runnable
> - d) Un hilo ejecuta run()
>
> > [!success]- Respuesta
> > **b**. «Es un» sería herencia.

> [!question] 43. ¿Quién crea las ruedas en el ejemplo?
> - a) El constructor de Wheel solo
> - b) El método getPressure
> - c) El código de fuera, que luego las añade
> - d) La máquina virtual sola
>
> > [!success]- Respuesta
> > **c**. Se instancian aparte y se agregan.

## Hilos e interfaz gráfica → [[17 Hilos e interfaz gráfica]]

> [!question] 44. ¿Qué hilo actualiza la interfaz en Swing?
> - a) El de main siempre
> - b) El Event Dispatch Thread
> - c) El que se cree primero
> - d) Cualquier Runnable
>
> > [!success]- Respuesta
> > **b**. Es el EDT.

> [!question] 45. Una clase interna anónima en la vista permite:
> - a) Acceder a sus componentes
> - b) Heredar de dos clases
> - c) Evitar llamar a start()
> - d) Pintar sin ningún hilo
>
> > [!success]- Respuesta
> > **a**. Da acceso, no seguridad entre hilos.

## Productor-consumidor → [[18 Productor-consumidor]]

> [!question] 46. ¿Quién implementa la exclusión mutua?
> - a) El productor
> - b) El consumidor
> - c) El recurso
> - d) El gestor
>
> > [!success]- Respuesta
> > **d**. Es el monitor central.

> [!question] 47. El almacén está vacío y el consumidor llama a remove(). Debe:
> - a) Devolver un recurso nulo
> - b) Quedar bloqueado esperando
> - c) Crear él un recurso
> - d) Terminar su run()
>
> > [!success]- Respuesta
> > **b**. Espera a que produzcan.

> [!question] 48. ¿Qué palabra clave da la exclusión mutua?
> - a) `static`
> - b) `final`
> - c) `synchronized`
> - d) `volatile`
>
> > [!success]- Respuesta
> > **c**. Un hilo a la vez en el monitor.

## Ping, ARP y ARP spoofing → [[05 Ping, ARP y ARP spoofing]]

> [!question] 49. ¿Qué tabla relaciona IP con MAC?
> - a) Tabla CAM
> - b) Tabla NAT
> - c) Tabla ARP
> - d) Tabla de enrutamiento
>
> > [!success]- Respuesta
> > **c**. CAM es MAC → puerto.

## NAT y PAT → [[06 NAT y PAT]]

> [!question] 50. Un router doméstico, en terminología Cisco, hace sobre todo:
> - a) PAT (NAT overload)
> - b) NAT estático 1 a 1
> - c) NAT dinámico con pool
> - d) Solo conmutación
>
> > [!success]- Respuesta
> > **a**. Muchas privadas, una pública.

## Reenvío de puertos → [[07 Reenvío de puertos]]

> [!question] 51. Un cliente de Internet quiere llegar a tu servidor web. Necesitas:
> - a) Nada más
> - b) Una regla de reenvío
> - c) Un switch gestionable
> - d) UDP en lugar de TCP
>
> > [!success]- Respuesta
> > **b**. No hay entrada previa en la tabla.

## Puertos → [[03 Puertos]]

> [!question] 52. ¿Cuál es un puerto efímero habitual?
> - a) 80
> - b) 3306
> - c) 1023
> - d) 51000
>
> > [!success]- Respuesta
> > **d**. Está entre 49152 y 65535.

## TCP, UDP y modelos → [[09 TCP, UDP y modelos]]

> [!question] 53. ¿Qué opción describe a HTTPS?
> - a) HTTP sobre UDP
> - b) HTTP + ICMP
> - c) HTTP + TLS sobre TCP
> - d) HTTP sobre ARP
>
> > [!success]- Respuesta
> > **c**. TLS aporta el cifrado.

## Switch y router → [[04 Switch y router]]

> [!question] 54. ¿Qué dispositivo trabaja en capa 3?
> - a) Router
> - b) Switch
> - c) Hub
> - d) Cable
>
> > [!success]- Respuesta
> > **a**. Decide por IP.

## Crear hilos: start() y run() → [[14 Crear hilos start() y run()]]

> [!question] 55. ¿Qué produce un hilo nuevo?
> - a) `new Thread(r)` sin más
> - b) `r.run()`
> - c) `new Thread(r).start()`
> - d) `implements Runnable`
>
> > [!success]- Respuesta
> > **c**. Sin start() no hay hilo.

## Arquitectura MVP → [[15 Arquitectura MVP]]

> [!question] 56. ¿Qué capa de MVP no debe tener lógica de negocio?
> - a) View
> - b) Model
> - c) Todas
> - d) Ninguna
>
> > [!success]- Respuesta
> > **a**. La vista muestra y captura.
