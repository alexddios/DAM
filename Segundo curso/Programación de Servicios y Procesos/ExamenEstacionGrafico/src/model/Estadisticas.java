package model;

// Dada en el examen: no se modifica.
public class Estadisticas {
    private int atendidos, suministrada, reabastecimientos;

    public synchronized void llegada(int id, int energia) {
        System.out.println("Llega " + id + ": " + energia);
    }

    public synchronized void plazaOcupada(int id) {
        System.out.println("Ocupa plaza: " + id);
    }

    public synchronized void consumo(int id, int restante) {
        suministrada++;
        System.out.println("Consume " + id + "; reserva: " + restante);
    }

    public synchronized void finVehiculo(int id) {
        atendidos++;
        System.out.println("Libera plaza: " + id);
    }

    public synchronized void inicioReabastecimiento() {
        System.out.println("Inicia reabastecimiento");
    }

    public synchronized void finReabastecimiento(boolean incorporada,
                                                 int restante) {
        if (incorporada) reabastecimientos++;
        System.out.println("Fin reabastecimiento; incorporada: "
                + incorporada + "; reserva: " + restante);
    }

    public synchronized void cierre() {
        System.out.println("Estación cerrada");
    }

    public synchronized void mostrar(int restante) {
        System.out.println("Vehiculos atendidos: " + atendidos);
        System.out.println("Energia suministrada: " + suministrada);
        System.out.println("Reabastecimientos: " + reabastecimientos);
        System.out.println("Energia restante: " + restante);
    }
}
