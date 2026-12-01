# Examen SGE RA2 (28/11/25), resuelto

Fuentes: apuntes del Tema 2, actividades 09, 11 y 13 y el documento de clase sobre fracasos en ERP. Las empresas de ejemplo son inventadas.

---

## 1. Conceptos ERP (2 puntos)

### 1.a Características de un ERP

Un **ERP** (*Enterprise Resource Planning*) es un sistema que integra la gestión de todas las áreas de la empresa.

Características principales:

- **Modularidad:** cada módulo corresponde a un área funcional y comparte la información con el resto.
- **Integración:** los datos se introducen **una sola vez** en una **base de datos central** y se reutilizan en todos los módulos.

Otras características:

- **Orientado a los procesos** de la empresa.
- **Multiplataforma** (normalmente).
- **Acceso desde varias ubicaciones** y dispositivos.
- **Estandarizado:** se diseña según el funcionamiento básico de las empresas y sirve para cualquier sector.
- **Adaptable:** permite cierta adaptación a las particularidades de cada empresa.
- **Información en tiempo real**, de forma selectiva y jerárquica (cada usuario ve lo que le corresponde).
- **Escalable:** crece en módulos, usuarios, datos y capacidad sin comprometer el funcionamiento.
- **Integrable** con cuadros de mando (*Dashboard*, *ScoreCard*) y **BI**.

### 1.b Componentes de un ERP y funcionalidades principales

Los componentes de un ERP son sus **módulos**, que se agrupan en dos:

- **Back-Office:** procesos **internos** que mantienen la empresa en funcionamiento (contabilidad, RRHH, almacén, producción).
- **Front-Office:** relación con el **exterior**, clientes y proveedores, la parte que genera beneficios (CRM, SCM, comercio electrónico, TPV).

Módulos principales:

| Módulo | Funcionalidades |
|---|---|
| Contabilidad y finanzas | Automatiza la contabilidad, se alimenta de ventas y compras, factura, gestiona pagos, impuestos y bancos, contabilidad analítica e informes. Sigue el plan contable local |
| Comercial y marketing | De la oportunidad a la factura: presupuestos, visitas y llamadas, listas de precios, descuentos y campañas |
| Recursos humanos | Selección, contratación, nóminas, beneficios sociales, normativa, asistencia, permisos y vacaciones; rendimiento y costes por departamento |
| CRM (relación con clientes) | Controla todos los contactos con los clientes para fidelizar y aumentar las ventas |
| Compras y proveedores | Proveedores, listas de precios, órdenes de compra, contratos, reposición, seguimiento y entrega de pedidos |
| Almacén y logística | Existencias, entradas de proveedores, reabastecimiento, rotación, traspasos y transporte |

Otros: **SCM** (cadena de suministro), **SRM** (relación con proveedores), **PLM** (ciclo de vida del producto), **KMS** (gestión del conocimiento), **TPV/POS**, comercio electrónico **B2B** y **B2C**, producción (**MRP II**) y proyectos.

---

## 2. Infraestructura (2,5 puntos)

### 2.a Infraestructura de los ERP y ayuda del Cloud Computing

Los ERP actuales tienen una estructura **cliente-servidor** sobre **bases de datos relacionales**, con tres componentes:

1. **Módulo cliente:** lo que usa el usuario. La tendencia es el **cliente ligero** (navegador web); el cliente pesado, que se repartía la inteligencia con el servidor, ya no se usa.
2. **Infraestructura de comunicaciones:** conecta clientes y servidores desde cualquier dispositivo y lugar.
3. **Módulo servidor:** contiene la **inteligencia del ERP**, el lenguaje de programación, la base de datos y su sistema gestor.

Puede ser de una o varias capas (navegador → web intermedia → aplicación en servidor). Se usan servidores **físicos o virtuales** y comunicaciones protegidas por un **cortafuegos**, que permite el acceso de usuarios desde la red interna, desde el exterior a la intranet y de clientes al *e-Commerce* (el servidor web se sitúa en una **DMZ**).

La instalación puede ser **On-Premise** (en la propia empresa), en la sede de un proveedor (*housing* o *hosting*) o en la **nube**.

**¿Ayuda el Cloud Computing? Sí.** Ofrece servidores, almacenamiento, plataformas y aplicaciones por Internet con **pago por uso**, así que la empresa no necesita comprar infraestructura ni tener personal para mantenerla, puede escalar fácilmente y dedica sus recursos al negocio.

| Servicio | Qué ofrece | Gestiona el cliente | Ejemplos |
|---|---|---|---|
| **IaaS** (infraestructura como servicio) | Máquinas virtuales, almacenamiento y redes | Sistema operativo, entorno, aplicaciones y datos | Amazon EC2, Azure VM |
| **PaaS** (plataforma como servicio) | Plataforma lista para desarrollar y desplegar | Su aplicación y sus datos | Heroku, Google App Engine |
| **SaaS** (software como servicio) | Aplicación completa lista para usar | Solo el uso, usuarios y configuración | Salesforce, Microsoft 365, Holded |

La nube puede ser **pública, privada o híbrida** (los sistemas críticos se dejan en la privada). Inconvenientes: datos y *know-how* en manos externas, dependencia del proveedor y de Internet, y las versiones Cloud no siempre tienen las mismas funciones que las On-Premise.

### 2.b Tipos de licenciamiento

**ERP propietario (privativo):** lo comercializan la empresa propietaria y sus *partners*. Tiene coste de licencia (por usuarios concurrentes, volumen de datos, etc.), coste de mantenimiento recurrente (normalmente anual) y no se accede al código. Ejemplos: SAP, Oracle NetSuite, Microsoft Dynamics.

**ERP libre (Open Source):** lo desarrolla una comunidad, la licencia es gratuita y lo fundamental es que el **código fuente está disponible**. No siempre sale gratis: hay costes de instalación, soporte, formación o módulos de pago. Ejemplos: Odoo Community, Dolibarr, Adempiere.

**Modelos de precio:**

| Modelo | Pago | Coste inicial | Coste recurrente |
|---|---|---|---|
| Licencia perpetua | Único, de por vida; las actualizaciones se contratan aparte | Alto | Medio |
| Suscripción (SaaS) | Cuota periódica | Bajo | Alto |
| Open Source | Licencia gratuita | Medio (instalación) | Medio (soporte) |

En todos hay que sumar **migración de datos** y **formación**.

**Complemento (actividad 09):** **Copyright** reserva todos los derechos (solo derecho de uso). **Copyleft** permite usar, estudiar, modificar y redistribuir manteniendo la misma licencia (GPL, LGPL). **Creative Commons** es para obras creativas, con las condiciones BY, SA, NC y ND.

### 2.c Ventajas e inconvenientes de una solución ERP

| Ventajas | Inconvenientes |
|---|---|
| Mejor gestión con información centralizada y casi en tiempo real | Costes de implementación |
| Mejor control de tiempos | Costes de licencias y mantenimiento |
| Mejor aprovisionamiento | Cambios en la forma de trabajar |
| Mejor servicio al cliente | Exige la participación de los empleados |
| Control sobre los recursos humanos | Necesidad de formación |
| Mayor productividad y reducción de costes | Dependencia del proveedor |

Además, aporta **acceso controlado** a la información, apoya decisiones operativas y estratégicas y da **ventaja competitiva**. Como riesgo añadido, el acceso desde fuera exige más **seguridad**.

---

## 3. Implantación (2,5 puntos)

### 3.a Dificultades de implantar un ERP

Según estimaciones de Gartner, fracasan entre el **55 % y el 75 %** de los proyectos, la mayoría por estrategia, organización y gestión, no por el software.

- Mala elección del tipo de solución, o **sobrepersonalizar** el estándar.
- Objetivos poco claros y falta de planificación.
- Expectativas poco realistas.
- Subestimar costes, tiempos y recursos.
- Requisitos mal definidos.
- Datos migrados de mala calidad (duplicados, incompletos).
- Pruebas insuficientes, sin probar los circuitos completos.
- Baja implicación de la dirección.
- Mala comunicación entre cliente, desarrolladores y usuarios, y conflictos entre departamentos.
- **Resistencia al cambio** y poca formación.
- Gestión inadecuada del proyecto.

Ejemplos reales: Hershey (1999), Nike (2000) y Lidl.

### 3.b Gestión del cambio de Kotter

Modelo propuesto por **John Kotter** (profesor de Harvard, *Leading Change*, 1996) para dirigir cambios en las organizaciones. Idea central: un cambio no sale adelante por decreto; hay que preparar a las personas, crear un grupo que lo lidere, lograr resultados visibles y convertirlo en la forma normal de trabajar.

**Fase 1, preparar el terreno**

1. **Crear sentido de urgencia:** que la plantilla entienda la oportunidad o amenaza y por qué hay que cambiar ya.
2. **Formar una coalición guía:** participan **patrocinadores de la alta dirección y líderes de las áreas afectadas**. Son los patrocinadores del cambio y delegan las tareas directas en personas de su confianza.
3. **Definir una visión estratégica:** aclarar cómo será el futuro y vincular las iniciativas a esa visión.

**Fase 2, implicar y facilitar**

4. **Comunicar la visión y reclutar voluntarios:** las personas delegadas explican la visión, lideran el cambio junto a los trabajadores y suman gente que quiera contribuir.
5. **Eliminar barreras:** quitar obstáculos (procesos, normas, falta de herramientas o de coordinación).
6. **Generar victorias a corto plazo:** lograr, reconocer y comunicar pequeños éxitos pronto.

**Fase 3, implantar y consolidar**

7. **Mantener la aceleración:** seguir impulsando cambios sin declarar la victoria demasiado pronto.
8. **Consolidar el cambio en la cultura:** que los nuevos hábitos sustituyan a los antiguos.

Truco para memorizar: **U**rgencia, **C**oalición, **V**isión, **V**oluntarios, **B**arreras, **V**ictorias, **A**celeración, **C**ultura.

### 3.c Dos ejemplos de gestión del cambio

#### Empresa 1: Transportes Mediterráneo S.L.

- **Actividad:** reparto de mercancía por la península.
- **Dimensión:** pyme de Valencia, 60 empleados y 25 camiones.
- **Áreas:** Dirección, Administración y facturación, Tráfico (rutas), Conductores, Almacén, Comercial y RRHH.
- **Cambio:** pasar de papel y hojas de cálculo a un ERP.

| Paso | Aplicación |
|---|---|
| 1. Urgencia | Dirección enseña a todas las áreas las facturas retrasadas, las reclamaciones y un competidor que ofrece seguimiento online |
| 2. Coalición | Patrocinadores: gerente y responsables de Administración, Tráfico, Almacén, Comercial y RRHH. Delegan en personas de confianza: un conductor veterano, una administrativa y un planificador, con apoyo de un informático externo |
| 3. Visión | "En un año, cada entrega se registra desde el móvil y se factura el mismo día" |
| 4. Visión y voluntarios | Las personas delegadas explican la visión y voluntarios de cada área prueban el sistema y ayudan a sus compañeros |
| 5. Barreras | Se elimina la doble entrada de datos, se compran móviles y RRHH ajusta horarios para la formación |
| 6. Victorias | A los 3 meses, la ruta piloto factura el mismo día y se comunica a toda la empresa |
| 7. Aceleración | Se extiende a todas las rutas, a Contabilidad, Almacén y a un portal de seguimiento para Comercial |
| 8. Cultura | El ERP entra en el manual de acogida y en la evaluación; el papel deja de aceptarse |

**Por áreas:** Administración factura automáticamente; Tráfico planifica rutas en el ERP; Conductores registran entregas con el móvil; Almacén controla entradas y salidas; Comercial consulta el estado de los envíos; RRHH gestiona turnos y formación; Dirección consulta indicadores.

#### Empresa 2: Clínica Dental Sonrisa Balear

- **Actividad:** servicios de salud dental.
- **Dimensión:** clínica de Palma, 5 dentistas, 4 auxiliares, 3 recepcionistas y la directora (13 personas).
- **Áreas:** Dirección, Recepción, Área clínica (dentistas y auxiliares) y Administración y facturación (la llevan la directora y recepción).
- **Cambio:** sustituir agenda de papel y carpetas por un software de gestión con citas online e historial digital.

| Paso | Aplicación |
|---|---|
| 1. Urgencia | La directora muestra las citas perdidas del trimestre y los pacientes que piden reservar por Internet |
| 2. Coalición | Patrocinadoras: la directora y las responsables de Recepción y del Área clínica. Delegan en personas de confianza: una recepcionista y una auxiliar veterana |
| 3. Visión | "Reservar en menos de un minuto, con recordatorio e historial disponible al instante" |
| 4. Visión y voluntarios | Las personas delegadas explican la visión, y dos recepcionistas y una auxiliar prueban el programa y forman al resto |
| 5. Barreras | Se importan las fichas antiguas, se dedican dos tardes a formación y se crea un protocolo de protección de datos |
| 6. Victorias | El primer mes bajan los olvidos de citas gracias a los recordatorios |
| 7. Aceleración | Se añaden firma digital, facturación integrada y reserva web |
| 8. Cultura | Se archiva el papel, los nuevos aprenden con el programa y se revisa cada trimestre |

**Por áreas:** Recepción gestiona citas y recordatorios; el Área clínica usa el historial digital; Administración factura desde el sistema; Dirección revisa resultados.

---

## 4. Inteligencia de negocio (3 puntos)

La **BI** (*Business Intelligence*) analiza la información disponible para obtener conocimiento y decidir a nivel operativo, táctico y estratégico. Complementa al ERP. Recorrido: **ETL → Data Warehouse → OLAP / Data Mining → KPI → BSC**.

### 4.a Definiciones

**ETL** (*Extract, Transform and Load*): extrae datos de distintas fuentes, los **limpia y los pone en un formato común**, y los carga en el Data Warehouse.

**Data Warehouse** (almacén de datos): base de datos muy estructurada que reúne el historial de la empresa para apoyar la toma de decisiones. Sus datos están **orientados a temas**, **integrados**, **varían en el tiempo** y **no son volátiles**.

**OLAP** (*On-Line Analytical Processing*): analiza los datos en **cubos de tres o más dimensiones**, normalmente en **solo lectura**. Ejemplo: ventas por producto, tienda y mes.

**Data Mining** (minería de datos): busca **patrones ocultos** en muchos datos para **describir y predecir** comportamientos. Ejemplo: qué productos se compran juntos.

**KPI** (*Key Performance Indicator*): indicador clave de desempeño. Es un número que **mide si se cumple un objetivo** en un periodo. Ejemplo: ventas del mes.

**BSC** (*Balanced ScoreCard*, cuadro de mando integral): muestra **los KPI de forma gráfica** para ver cómo va la empresa. Tiene cuatro perspectivas: **financiera, clientes, procesos y aprendizaje**.

### 4.b Tres empresas con los seis conceptos

#### 1. Supermercados Costa Azul

Venta de alimentación; cadena con 200 tiendas y unos 3.000 empleados. Áreas: Dirección, Compras, Almacén y logística, Tiendas, Marketing, Finanzas y RRHH.

- **ETL:** cada noche extrae las ventas de las cajas, unifica códigos de producto y las carga en el almacén central.
- **Data Warehouse:** guarda cinco años de ventas por tienda, producto, hora y cliente.
- **OLAP:** el director comercial cruza categoría, provincia y mes y baja hasta la tienda donde caen los lácteos.
- **Data Mining:** descubre que ciertos productos se compran juntos y Marketing los coloca cerca.
- **KPI:** porcentaje de roturas de stock, meta inferior al 2 % mensual.
- **BSC:** financiera, subir el margen; clientes, mejorar la fidelidad; procesos, reducir roturas de stock; aprendizaje, formar al personal de tienda.

#### 2. Transportes Mediterráneo S.L.

Logística y transporte; 60 empleados y 25 camiones. Áreas: Dirección, Administración, Tráfico, Conductores, Almacén, Comercial y RRHH.

- **ETL:** reúne datos del ERP, del GPS de los camiones y de los recibos de combustible y les da formato común.
- **Data Warehouse:** histórico de entregas, rutas, consumos y facturas.
- **OLAP:** analiza el coste por ruta, camión y mes.
- **Data Mining:** predice qué rutas y horarios acumulan más retrasos.
- **KPI:** entregas a tiempo (meta 96 %) y coste por kilómetro.
- **BSC:** financiera, reducir coste por kilómetro; clientes, menos reclamaciones; procesos, más entregas puntuales; aprendizaje, formar a conductores en conducción eficiente.

#### 3. Clínica Dental Sonrisa Balear

Salud dental; 13 personas en Palma. Áreas: Dirección, Recepción, Área clínica y Administración.

- **ETL:** extrae citas, historiales y facturas, corrige pacientes duplicados y los carga.
- **Data Warehouse:** histórico de citas, tratamientos e ingresos.
- **OLAP:** ingresos por tratamiento, dentista y trimestre.
- **Data Mining:** detecta qué pacientes tienen más riesgo de no presentarse para enviarles un recordatorio extra.
- **KPI:** porcentaje de citas perdidas, meta inferior al 5 % mensual.
- **BSC:** financiera, aumentar ingresos; clientes, mejorar satisfacción; procesos, dar cita en menos de 48 horas; aprendizaje, formar en el nuevo software.
