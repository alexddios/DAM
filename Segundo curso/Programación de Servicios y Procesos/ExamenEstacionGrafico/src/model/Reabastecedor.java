package model;

public class Reabastecedor implements Runnable {
    private final Estacion estacion;
    private final Estadisticas datos;

    public Reabastecedor(Estacion estacion, Estadisticas datos) {
        this.estacion = estacion;
        this.datos = datos;
    }

    @Override
    public void run() {
        try {
            while (estacion.esperarReabastecimiento()) {
                Thread.sleep(3000); // fuera de synchronized: se sigue consumiendo
                estacion.terminarReabastecimiento();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
