package model;

/**
 * Objeto que se mueve por el mundo (clase base de Nave, Torpedo y Meteorito): el id de su imagen en el Catalogo (ej. "Nave") y su estado físico (DatosDinamicObject).
 * Con su propio hilo, cada MS milisegundos calcula cuánto tiempo (dt) ha pasado y mueve el objeto
 * con MRUA, como BasicPhysicsEngine de MVCGameEngine. Así la velocidad va en píxeles por segundo
 * y no depende de lo rápido que gire el hilo.
 * La aceleración sale del empuje y del ángulo: sin empuje no hay aceleración y la velocidad se mantiene (inercia).
 * El empuje y el giro los da getEmpuje() y getGiro(): aquí valen 0 y la clase Nave los sobrescribe con los del jugador.
 */
public abstract class DinamicObject implements Runnable {
    private static final int MS = 16;                  // ~60 pasos por segundo
    private static final double DT_MAX = 0.5;          // segundos; si pasa más, se recorta (como en el motor del profesor)
    protected static final double NANOS_POR_SEGUNDO = 1_000_000_000.0;

    private final int size;          // lado del cuadrado que ocupa el objeto, en píxeles (como size en PhysicsValuesDTO)
    private final String idImagen;   // id de la hoja en el Catalogo: el modelo no tiene la imagen, solo su id
    // volatile: lo escribe el hilo del objeto y lo lee el hilo de la vista (a través del presenter)
    private volatile DatosDinamicObject datos;
    // volatile: lo cambia stop() desde otro hilo y lo lee el bucle de run()
    private volatile boolean running;



    private final int anchoMundo;
    private final int altoMundo;

    /**
     * @param x,y   posición inicial en píxeles
     * @param vx,vy velocidad inicial en píxeles por segundo
     * @param angle ángulo inicial en grados
     * @param size  lado del cuadrado que ocupa el objeto, en píxeles
     * El motor empieza apagado y no gira: lo cambian empujar() y girar().
     */
    public DinamicObject(String idImagen, double x, double y, double vx, double vy, double angle, int size, int anchoMundo, int altoMundo) {
        this.size = size;
        this.idImagen = idImagen;
        this.datos = new DatosDinamicObject(System.nanoTime(), x, y, vx, vy, 0, 0, angle);   // accX y accY empiezan en 0: se calculan en cada paso
        this.anchoMundo = anchoMundo;
        this.altoMundo = altoMundo;
        this.running = false;
    }

    /** Arranca el hilo. Si ya está en marcha no hace nada (evita crear dos hilos). */
    public void start() {
        if (!running) {
            running = true;
            // El reloj empieza ahora: si estuvo parado, el dt del primer paso no cuenta todo el tiempo de la pausa
            DatosDinamicObject d = datos;
            datos = new DatosDinamicObject(System.nanoTime(), d.posX(), d.posY(), d.speedX(), d.speedY(), d.accX(), d.accY(),d.angle());
            new Thread(this, "dinamic-object").start();
        }
    }

    /** Para el hilo; el objeto se queda donde está; start() lo reanuda. */
    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        while (running) {
            datos = integrar(datos);
            // Si se le ha acabado la vida (solo el Torpedo), el while termina y el hilo acaba
            if (haExpirado()) { running = false; }
            try {
                Thread.sleep(MS);
            } catch (InterruptedException e) {
                running = false;
            }
        }
    }

    /**
     * Un paso de movimiento. Devuelve los datos nuevos; no toca los antiguos.
     * Aceleración: sale del empuje y del ángulo actual (accX = empuje·cos, accY = empuje·sin).
     * Movimiento (MRUA): v1 = v0 + a·dt  y  x1 = x0 + (v0 + v1)/2 · dt.
     * Giro: el ángulo avanza con la velocidad angular que pide el jugador: ángulo1 = ángulo0 + giro·dt.
     */
    private DatosDinamicObject integrar(DatosDinamicObject d) {
        long ahora = System.nanoTime();
        double dt = Math.min((ahora - d.timeStamp()) / NANOS_POR_SEGUNDO, DT_MAX);

        double empuje = getEmpuje();     // se lee una sola vez: la Nave lo cambia desde otro hilo y accX y accY deben usar el mismo valor

        double accX = Math.cos(Math.toRadians(d.angle())) * empuje;
        double accY = Math.sin(Math.toRadians(d.angle())) * empuje;

        double nuevaVx = d.speedX() + accX * dt;
        double nuevaVy = d.speedY() + accY * dt;

        double nuevaX = d.posX() + (d.speedX() + nuevaVx) * 0.5 * dt;   // velocidad media
        double nuevaY = d.posY() + (d.speedY() + nuevaVy) * 0.5 * dt;

        if (nuevaX > anchoMundo){
            nuevaX =0;
        }
        if (nuevaX<0){
            nuevaX = anchoMundo;
        }
        if (nuevaY>altoMundo){
            nuevaY=0;
        }
        if (nuevaY<0){
            nuevaY = altoMundo;
        }

        // Giro: se lee una sola vez con getGiro() (la Nave lo cambia desde otro hilo)
        double nuevaVelAng = getGiro();                       // velocidad angular de este paso, en grados por segundo
        double nuevoAng = d.angle() + nuevaVelAng * dt;       // ángulo + velocidad · tiempo

        return new DatosDinamicObject(ahora, nuevaX, nuevaY, nuevaVx, nuevaVy, accX, accY,nuevoAng);
    }

    public String getIdImagen() { return idImagen; }
    public int getSize() { return size; }
    public double getX() { return datos.posX(); }
    public double getY() { return datos.posY(); }
    public double getAngle() { return datos.angle(); }
    /** Velocidad en x, en píxeles por segundo. */
    public double getSpeedX(){
        return datos.speedX();
    }
    /** Velocidad en y, en píxeles por segundo. */
    public double getSpeedY(){
        return datos.speedY();
    }



    /** true mientras su hilo está en marcha; false si se ha parado (por stop() o porque se le acabó la vida). */
    public boolean estaVivo(){
        return running;
    }

    /** Empuje del motor, en píxeles por segundo al cuadrado. Por defecto 0 (sin motor); la Nave lo sobrescribe. */
    protected double getEmpuje() {
        return 0;
    }

    /** Velocidad angular, en grados por segundo. Por defecto 0 (no gira); la Nave lo sobrescribe. */
    protected double getGiro() {
        return 0;
    }

    /** true si al objeto se le ha acabado la vida y debe desaparecer. Por defecto nunca; el Torpedo lo sobrescribe. */
    public boolean haExpirado(){
        return false;
    }
}
