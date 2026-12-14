package model;

/** Hace los join() del Main del examen y muestra el resumen. */
public class Vigilante implements Runnable {
    private final Thread llegadas;
    private final Thread[] vehiculos;
    private final Thread encargado;
    private final Estacion estacion;
    private final Estadisticas datos;

    public Vigilante(Thread llegadas, Thread[] vehiculos, Thread encargado, Estacion estacion, Estadisticas datos) {
        this.llegadas = llegadas;
        this.vehiculos = vehiculos;
        this.encargado = encargado;
        this.estacion = estacion;
        this.datos = datos;
    }

    @Override
    public void run() {
        try {
            llegadas.join();   // join() sobre un hilo sin arrancar no esperaría
            for (Thread vehiculo : vehiculos) {
                vehiculo.join();
            }
            encargado.join();
            datos.mostrar(estacion.getEnergiaDisponible());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
