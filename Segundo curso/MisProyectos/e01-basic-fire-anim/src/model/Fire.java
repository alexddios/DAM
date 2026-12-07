package model;

import config.Config;

import java.util.Random;

// Matriz de temperaturas (0 = frío, 255 = máximo calor) y algoritmo del fuego
public class Fire {
    // Valores por defecto: probabilidad (%) de chispa y de punto frío, y enfriamiento máximo
    private  int sparksPercentage = 40;
    private  int coolPointsPercentage = 30;
    private  int cooling = 1;

    private final int width;
    private final int height;
    private final int [][] temperatures;

    private final Random random = new Random();

    public Fire(int width, int height) {
        this.width = width;
        this.height = height;
        temperatures = new int[height][width];
    }

    // Enciende al azar celdas de la última fila (la base del fuego)
    public void sparksGeneration(){
        int base = height -1;
        for (int x = 0; x < width; x++) {
            if (random.nextInt(100)<sparksPercentage){
                temperatures[base][x] = 255;
            }
        }
    }
    // Apaga al azar celdas de la base para que las llamas sean irregulares
    public void coolPointsGeneration(){
        int base = height -1;
        for (int x = 0; x < width; x++) {
            if (random.nextInt(100)< coolPointsPercentage){
                temperatures[base][x] = 0;
            }
        }
    }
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
    // Apaga el fuego
    public void restartTemperatures(){
        for (int i = 0; i < temperatures.length; i++) {
            for (int j = 0; j < temperatures[0].length; j++) {
                temperatures[i][j]=0;
            }
        }
    }

    public int[][] getTemperatures() {
        return temperatures;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
    // Cambia los tres parámetros del fuego
    public void setAtributos(Config config){
        this.sparksPercentage = config.chispas();
        this.coolPointsPercentage = config.puntosFrios();
        this.cooling = config.enfriamiento();
    }

    public void encender(int x, int y) {
        int radio = 3;
        for (int fila = y-radio; fila <= y+radio; fila++) {
            for (int col = x-radio; col <= x+radio; col++) {
                if (fila >= 0 && col >= 0 && fila<height && col < width) {
                    temperatures[fila][col] = 255;
                }
            }
        }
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