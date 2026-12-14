package model;

public class Vehiculo implements Runnable {
    private final int id;
    private final int energia;
    private final Estacion estacion;
    private final Estadisticas datos;

    public Vehiculo(int id, int energia, Estacion estacion, Estadisticas datos) {
        this.id = id;
        this.energia = energia;
        this.estacion = estacion;
        this.datos = datos;
    }

    @Override
    public void run() {
        try {
            estacion.llegar(id, energia);
            estacion.ocuparPlaza(id);
            for (int i = 0; i < energia; i++) {
                estacion.consumirUnidad(id);
                Thread.sleep(100); // fuera de synchronized: las 4 plazas cargan a la vez
            }
            estacion.liberarPlaza(id);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
