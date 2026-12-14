// Recursos compartidos: las 4 plazas y la reserva de energía.
public class Estacion {
    private final Estadisticas datos;
    private int plazasLibres = 4;
    private int energia = 100;
    private int terminados = 0;
    private boolean cerrada = false;

    public Estacion(Estadisticas datos) {
        this.datos = datos;
    }

    public synchronized void ocuparPlaza(int id) throws InterruptedException {
        while (plazasLibres == 0) {
            wait();
        }
        plazasLibres--;
        datos.plazaOcupada(id);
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
