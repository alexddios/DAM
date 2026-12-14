import java.util.Random;

// Dado en el examen: no se modifica.
public class Main {
    public static void main(String[] args)
            throws InterruptedException {
        // Crear los objetos compartidos y el generador aleatorio.
        Estadisticas datos = new Estadisticas();
        Estacion estacion = new Estacion(datos);
        Random random = new Random();

        // Preparar el encargado y los 20 vehículos.
        Thread encargado = new Thread(
                new Reabastecedor(estacion, datos));
        Thread[] vehiculos = new Thread[20];

        for (int i = 0; i < vehiculos.length; i++) {
            // Energía aleatoria entre 10 y 20, ambos incluidos.
            int energia = 10 + random.nextInt(11);
            vehiculos[i] = new Thread(
                    new Vehiculo(i + 1, energia, estacion, datos));
        }

        // Iniciar todos los hilos sin esperar entre arranques.
        encargado.start();
        for (Thread vehiculo : vehiculos) {
            vehiculo.start();
        }

        // Esperar a que terminen los 20 vehículos.
        for (Thread vehiculo : vehiculos) {
            vehiculo.join();
        }

        // Esperar al encargado tras el cierre de la estación.
        encargado.join();

        // Mostrar las estadísticas cuando todos han terminado.
        datos.mostrar(estacion.getEnergiaDisponible());
    }
}
