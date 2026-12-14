package model;

import java.util.ArrayDeque;
import java.util.Queue;

// Recursos compartidos: las 4 plazas y la reserva de energía.
public class Estacion {
    private final Estadisticas datos;
    private int plazasLibres = 4;
    private int energia = 100;
    private int terminados = 0;
    private boolean cerrada = false;
    private final Queue<Integer> cola = new ArrayDeque<>();   // orden de llegada

    public Estacion(Estadisticas datos) {
        this.datos = datos;
    }

    // Avisar y apuntarse a la cola van juntos para que los dos órdenes coincidan.
    public synchronized void llegar(int id, int cantidad) {
        datos.llegada(id, cantidad);
        cola.add(id);
    }

    public synchronized void ocuparPlaza(int id) throws InterruptedException {
        while (plazasLibres == 0 || cola.peek() != id) {
            wait();
        }
        cola.remove();
        plazasLibres--;
        datos.plazaOcupada(id);
        notifyAll(); // si queda otra plaza libre, que pase el siguiente
    }

    public synchronized void consumirUnidad(int id) throws InterruptedException {
        while (energia == 0) {
            wait();
        }
        energia--;
        datos.consumo(id, energia);
        notifyAll(); // el reabastecedor vuelve a mirar si ya toca
    }

    public synchronized void liberarPlaza(int id) {
        plazasLibres++;
        terminados++;
        datos.finVehiculo(id);
        if (terminados == 20) {
            cerrada = true;
            datos.cierre();
        }
        notifyAll(); // despierta a quien espera plaza y, al cerrar, al reabastecedor
    }

    // Devuelve true si hay que reponer y false si la estación ha cerrado.
    public synchronized boolean esperarReabastecimiento() throws InterruptedException {
        while (energia > 30 && !cerrada) {
            wait();
        }
        if (cerrada) {
            return false;
        }
        datos.inicioReabastecimiento();
        return true;
    }

    public synchronized void terminarReabastecimiento() {
        boolean incorporada = !cerrada;
        if (incorporada) {
            energia += 70;
        }
        datos.finReabastecimiento(incorporada, energia);
        notifyAll(); // despierta a los vehículos que esperan energía
    }

    public synchronized int getEnergiaDisponible() {
        return energia;
    }
}
