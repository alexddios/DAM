package model;

import config.Config;

import java.util.Random;

// La simulación: una matriz de temperaturas que en cada paso
// enciende la base y hace subir el calor.
public class Fire {
    private  int sparksPercentage = 40; // % de celdas de la base que se encienden
    private  int coolPointsPercentage = 30; // % de celdas de la base que se apagan
    private  int cooling = 1; // enfriamiento máximo por paso: controla la altura de la llama

    private final int width;
    private final int height;
    private final int [][] temperatures; // [y][x], de 0 (frío) a 255 (máximo calor)

    private final Random random = new Random();

    public Fire(int width, int height) {
        this.width = width;
        this.height = height;
        temperatures = new int[height][width]; // Java la llena de ceros: empieza apagado
    }

    // Chispas: pone a 255 algunas celdas de la fila de abajo (la base)
    public void sparksGeneration(){
        int base = height -1;
        for (int x = 0; x < width; x++) {
            if (random.nextInt(100)<sparksPercentage){ // número de 0 a 99: se cumple ese % de las veces
                temperatures[base][x] = 255;
            }
        }
    }
    // Puntos fríos: apaga algunas celdas de la base para que la llama no sea un bloque
    public void coolPointsGeneration(){
        int base = height -1;
        for (int x = 0; x < width; x++) {
            if (random.nextInt(100)< coolPointsPercentage){
                temperatures[base][x] = 0;
            }
        }
    }
    // Un paso de la subida del calor. La base no se calcula (llega hasta height-2).
    // Se recorre de arriba abajo, así que la fila y+1 todavía tiene los valores
    // del paso anterior: el calor sube una fila por paso.
    public void updateFlames(){
        // Cada celda toma la media de las 3 de debajo (y+1) y de sí misma: el fuego sube
        for (int y = 0; y < height - 1; y++){
            for (int x = 0; x < width; x++) {
                int actual = temperatures[y][x];
                int left   = temperatures[y+1][Math.max(x-1, 0)];        // evita salir por la izquierda
                int center = temperatures[y+1][x];
                int right  = temperatures[y+1][Math.min(x+1, width-1)]; // evita salir por la derecha

                // Se enfría un poco al subir, sin bajar de 0
                temperatures[y][x] = Math.max(0, (actual + left + center + right) / 4- random.nextInt(cooling +1));
            }
        }
    }
    // Pone todo el fuego a 0: se usa al parar
    public void restartTemperatures(){
        for (int i = 0; i < temperatures.length; i++) {
            for (int j = 0; j < temperatures[0].length; j++) {
                temperatures[i][j]=0;
            }
        }
    }

    // Devuelve la matriz original, no una copia (la copia la hace Model)
    public int[][] getTemperatures() {
        return temperatures;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
    // Aplica los nuevos parámetros; ya vienen validados por el Presenter
    public void setAtributos(Config config){
        this.sparksPercentage = config.chispas();
        this.coolPointsPercentage = config.puntosFrios();
        this.cooling = config.enfriamiento();
    }

    public int getSparksPercentage() {
        return sparksPercentage;
    }

    public int getCoolPointsPercentage() {
        return coolPointsPercentage;
    }

    public int getCooling() {
        return cooling;
    }
}