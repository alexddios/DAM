package model;

/** Los vehículos llegan de uno en uno, en orden: 1, 2, 3... */
public class Llegadas implements Runnable {
    private final Thread[] vehiculos;

    public Llegadas(Thread[] vehiculos) {
        this.vehiculos = vehiculos;
    }

    @Override
    public void run() {
        try {
            for (Thread vehiculo : vehiculos) {
                vehiculo.start();
                Thread.sleep(200);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
