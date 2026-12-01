# SGE RA2 en ideas

## 1. Conceptos ERP (2 p)

**ERP:** sistema de información integrado de módulos que operan sobre una base de datos común

**1.a Características**
- **Modularidad:** un módulo por cada área funcional
- **Integración:** dato una sola vez, base de datos central
- **Multiplataforma:** distintos sistemas operativos
- **Acceso:** desde varios sitios y dispositivos
- **Escalable:** crece
- **Adaptable:** se ajusta a la empresa
- **Tiempo real:** información al momento

**1.b Módulos** (Back-Office = interno; Front-Office = clientes y proveedores)
- **Contabilidad:** facturas, pagos, impuestos
- **Comercial:** presupuestos, ventas, campañas
- **RRHH:** contratos, nóminas, vacaciones
- **CRM:** contacto con clientes
- **Compras:** proveedores y pedidos
- **Almacén:** stock y entregas

## 2. Infraestructura (2,5 p)

**2.a Cliente-servidor** con base de datos relacional
- **Cliente:** navegador (cliente ligero)
- **Infraestructura de Comunicaciones:** red protegida con cortafuegos
- **Servidor:** programa y base de datos

**Cloud ayuda:** pago por uso, sin comprar ni mantener servidores, fácil de ampliar
- **IaaS:** alquilas máquinas (servidores, almacenamiento y red)
- **PaaS:** plataforma para programar (sistema operativo y entorno)
- **SaaS:** programa listo para usar

**2.b Licencias**
- **Propietario:** de pago, sin código (SAP)
- **Open Source:** código disponible, no siempre gratis (Odoo)
- **Pago:** licencia perpetua (una vez) o suscripción (cuota)

**2.c Ventajas e inconvenientes**

| Ventajas                | Inconvenientes            |
| ----------------------- | ------------------------- |
| Mejor gestión           | Coste de implantación     |
| Control de tiempos      | Coste de licencias        |
| Mejor aprovisionamiento | Cambios de trabajo        |
| Mejor servicio          | Implicar empleados        |
| Control de RRHH         | Formación                 |
| Productividad           | Dependencia del proveedor |

## 3. Implantación (2,5 p)

**3.a Dificultades**
- Mala elección del ERP
- Objetivos poco claros
- Costes y plazos mal calculados
- Pocas pruebas
- Dirección poco implicada
- Mala comunicación
- Resistencia al cambio y poca formación

**3.b Kotter:** modelo de 8 pasos para dirigir un cambio en una empresa.

1. **Urgencia:** ver por qué cambiar ya
2. **Coalición:** alta dirección y líderes de áreas (patrocinadores); delegan en personas de confianza
3. **Visión:** cómo será el futuro
4. **Comunicar la visión:** los delegados la explican, lideran y suman voluntarios
5. **Barreras:** quitar obstáculos
6. **Victorias:** pequeños logros pronto
7. **Aceleración:** no parar
8. **Cultura:** el cambio se vuelve costumbre

**3.c Transportes Mediterráneo**
- Reparto, 60 empleados, 25 camiones
- Áreas: Dirección, Administración, Tráfico, Conductores, Almacén, Comercial, RRHH
- Cambio: de papel a ERP

1. Facturas tarde y quejas
2. Gerente y jefes de área patrocinan; delegan en gente de confianza
3. Entregar y facturar el mismo día
4. Los delegados explican la visión; voluntarios prueban y ayudan
5. Móviles y formación
6. Ruta piloto funciona
7. Todas las rutas y áreas
8. Fuera el papel

**3.c Clínica Dental Sonrisa Balear**
- Salud dental, 13 personas
- Áreas: Dirección, Recepción, Área clínica, Administración
- Cambio: de agenda de papel a software

1. Citas perdidas
2. Directora y responsables patrocinan; delegan en recepcionista y auxiliar
3. Reserva rápida e historial al instante
4. Los delegados explican la visión; voluntarios enseñan al resto
5. Pasar fichas y formar
6. Menos olvidos con recordatorios
7. Reserva web y facturación
8. Archivar el papel

## 4. Inteligencia de negocio (3 p)
**BI:** Cadena funcional continua de extracción

**4.a Definiciones**
- **ETL** (*Extract, Transform and Load*): extrae, limpia y carga
- **Data Warehouse:** guarda el historial para decidir
- **OLAP** (*On-Line Analytical Processing*): analiza en cubos de 3 o más dimensiones
- **Data Mining:** busca patrones ocultos, describe y predice
- **KPI** (*Key Performance Indicator*): número que mide un objetivo en un periodo
- **BSC** (*Balanced ScoreCard*): muestra KPI en gráficos; financiera, clientes, procesos y aprendizaje

**4.b Súper Costa Azul**
- Alimentación, 200 tiendas, 3.000 empleados
- Áreas: Dirección, Compras, Almacén, Tiendas, Marketing, Finanzas, RRHH
- **ETL:** limpia ventas de las cajas
- **DWH:** 5 años de ventas
- **OLAP:** ventas por producto, provincia y mes
- **Mining:** productos que se compran juntos
- **KPI:** falta de producto menor del 2 %
- **BSC:** panel de margen, fidelidad, stock y formación

**4.b Transportes Mediterráneo** (ficha en 3.c)
- **ETL:** junta GPS, combustible y ERP
- **DWH:** historial de rutas
- **OLAP:** coste por ruta, camión y mes
- **Mining:** predice retrasos
- **KPI:** 96 % de entregas a tiempo
- **BSC:** panel de costes, quejas, puntualidad y formación

**4.b Clínica Dental** (ficha en 3.c)
- **ETL:** junta citas y facturas
- **DWH:** historial de pacientes
- **OLAP:** ingresos por tratamiento, dentista y mes
- **Mining:** predice quién faltará
- **KPI:** citas perdidas menos del 5 %
- **BSC:** panel de ingresos, satisfacción, esperas y formación
