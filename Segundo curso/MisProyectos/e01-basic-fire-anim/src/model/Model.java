package model;

import config.Config;
import config.Estado;

// Guarda el estado de la animación y tiene un hilo propio que mueve el fuego.
// Todo acceso a fire se hace dentro de synchronized (fire).
public class Model implements IModel,Runnable{
    private final int width = 320; // resolución de la simulación (celdas)
    private final int height = 200;
    private final int frameMS = 33; // ms entre pasos: unos 30 por segundo

    // volatile: lo escribe un hilo y lo leen otros, así todos ven el valor actual
    private volatile Estado estado;
    private volatile int pasos;
    private final Fire fire;

    public Model(){
        fire = new Fire(width,height);
        this.estado = Estado.PARADO;
    }
    // Crea y lanza el hilo del modelo. Se llama una sola vez, al arrancar
    @Override
    public void start() { // Inicia el hilo
        Thread thread = new Thread(this, "Model-Fire");
        thread.setDaemon(true); // el hilo se cierra solo al cerrar el programa
        thread.start(); // El hilo se ejecuta
    }
    // Bucle del hilo: solo avanza el fuego si está en marcha.
    // En pausa o parado el hilo sigue vivo, pero no hace nada.
    @Override
    public void run() {
        while (true) {
            if (estado == Estado.EN_MARCHA){
                update();
                pasos++;
            }
            try {
                Thread.sleep(frameMS);
            } catch (InterruptedException e) {
                return; // si interrumpen el hilo, termina
            }
        }
    }

    // Un paso de la simulación, en este orden: encender la base, apagar huecos y subir el calor.
    // synchronized evita que se lea la matriz a medio calcular.
    @Override
    public void update() {
        synchronized (fire) {
            fire.sparksGeneration();
            fire.coolPointsGeneration();
            fire.updateFlames();
        }
    }
    // Devuelve una copia para que la vista pueda pintarla
    // sin que el hilo del modelo la cambie mientras tanto
    @Override
    public int[][] getTemperatures() {
        synchronized (fire){
            int [][] original = fire.getTemperatures();
            int[][] copia = new int[original.length][];
            for (int i = 0; i < original.length; i++) {
                copia[i] = original[i].clone(); // se clona fila a fila: clonar solo la matriz compartiría las filas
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

    // Cambia el estado, apaga el fuego y reinicia el contador de pasos
    @Override
    public void parar() {
        estado = Estado.PARADO;
        synchronized (fire){
            fire.restartTemperatures();
        }
        pasos=0;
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
        synchronized (fire){
            fire.setAtributos(config);
        }
    }

    // Junta los parámetros actuales del fuego en un Config
    @Override
    public Config getConfig() {
        synchronized (fire){
            return new Config(
                    fire.getSparksPercentage(),
                    fire.getCoolPointsPercentage(),
                    fire.getCooling()
            );
        }
    }

}