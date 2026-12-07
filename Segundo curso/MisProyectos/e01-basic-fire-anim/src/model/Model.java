package model;

import config.Config;
import config.Estado;

// Guarda el estado y los pasos, y mueve la simulación en su propio hilo
public class Model implements IModel, Runnable {

    // Pasos de la simulación por segundo
    private volatile int velocidad = 30;

    private volatile Estado estado;
    private volatile int pasos;
    // También es el cerrojo que protege las temperaturas y los parámetros
    private final Fire fire;

    public Model(int width, int height) {
        fire = new Fire(width, height);
        this.estado = Estado.PARADO;
    }

    @Override
    public void start() { // Inicia el hilo
        Thread thread = new Thread(this, "Model-Fire");
        thread.setDaemon(true); // el hilo se cierra solo al cerrar el programa
        thread.start(); // El hilo se ejecuta
    }

    // Bucle del hilo: solo avanza si está en marcha
    @Override
    public void run() {
        while (true) {
            synchronized (fire) {
                if (estado == Estado.EN_MARCHA) {
                    update();
                    pasos++;
                }
            }
            try {
                Thread.sleep(1000/velocidad);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    // Un paso de la simulación: chispas, puntos fríos y propagación
    @Override
    public void update() {
        synchronized (fire) {
            fire.sparksGeneration();
            fire.coolPointsGeneration();
            fire.updateFlames();
        }
    }

    // Devuelve una copia fila a fila para que la vista no lea la matriz mientras cambia
    @Override
    public int[][] getTemperatures() {
        synchronized (fire) {
            int[][] original = fire.getTemperatures();
            int[][] copia = new int[original.length][];
            for (int i = 0; i < original.length; i++) {
                copia[i] = original[i].clone();
            }
            return copia;
        }
    }

    @Override
    public void iniciar() {
        estado = Estado.EN_MARCHA;
    }

    @Override
    public void pausar() {
        estado = Estado.EN_PAUSA;
    }

    // Detiene la simulación, apaga el fuego y reinicia el contador
    @Override
    public void parar() {
        synchronized (fire) {
            estado = Estado.PARADO;
            fire.restartTemperatures();
            pasos = 0;
        }

    }

    @Override
    public Estado getEstado() {
        return estado;
    }

    @Override
    public int getPasos() {
        return pasos;
    }

    @Override
    public void aplicarConfig(Config config) {
        synchronized (fire) {
            fire.setAtributos(config);
        }
        velocidad = config.velocidad();
    }

    // Lee los valores del fuego dentro del mismo bloqueo para que no se mezclen
    @Override
    public Config getConfig() {
        synchronized (fire) {
            return new Config(
                    fire.getSparksPercentage(),
                    fire.getCoolPointsPercentage(),
                    fire.getCooling(),
                    velocidad
            );
        }
    }

    @Override
    public int getWidth() {
        return fire.getWidth();
    }

    @Override
    public int getHeight() {
        return fire.getHeight();
    }

    @Override
    public void encender(int x, int y) {
        synchronized (fire){
            fire.encender(x,y);
        }
    }

}