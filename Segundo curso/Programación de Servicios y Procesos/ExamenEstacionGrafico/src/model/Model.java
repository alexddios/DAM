package model;

import java.util.List;
import java.util.Random;

/** Arranca la simulación igual que el Main del examen. */
public class Model implements IModel {
    private EstadisticasGraficas datos;

    @Override
    public synchronized void iniciar() {
        if (datos != null && datos.foto().enMarcha()) {
            return;
        }
        datos = new EstadisticasGraficas();
        Estacion estacion = new Estacion(datos);
        Random random = new Random();

        Thread encargado = new Thread(new Reabastecedor(estacion, datos));
        Thread[] vehiculos = new Thread[20];
        for (int i = 0; i < vehiculos.length; i++) {
            int energia = 10 + random.nextInt(11);
            vehiculos[i] = new Thread(new Vehiculo(i + 1, energia, estacion, datos));
        }

        encargado.setDaemon(true);
        encargado.start();
        for (Thread vehiculo : vehiculos) {
            vehiculo.setDaemon(true);
        }
        Thread llegadas = new Thread(new Llegadas(vehiculos));
        llegadas.setDaemon(true);
        llegadas.start();

        // Los join() no pueden ir en el hilo de Swing: la ventana se congelaría.
        Thread vigilante = new Thread(new Vigilante(llegadas, vehiculos, encargado, estacion, datos));
        vigilante.setDaemon(true);
        vigilante.start();
    }

    @Override
    public synchronized Foto getFoto() {
        if (datos == null) {
            return new Foto(new VehiculoFoto[4], List.of(), List.of(), 100, false,
                    0, 0, 0, 0, false, false, false);
        }
        return datos.foto();
    }
}
