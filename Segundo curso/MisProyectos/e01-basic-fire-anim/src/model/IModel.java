package model;

import config.Config;
import config.Estado;

// Contrato del modelo: lo que el presenter puede pedirle
public interface IModel {
    void update(); // avanza un paso la simulación
    void start(); // arranca el hilo del modelo
    int[][] getTemperatures(); // copia de la matriz de temperaturas
    void iniciar(); // pone la animación en marcha (o la reanuda)
    void pausar(); // congela el fuego
    void parar(); // detiene y apaga el fuego
    Estado getEstado(); // estado actual
    int getPasos(); // pasos simulados desde la última parada
    void aplicarConfig(Config config); // cambia los parámetros del fuego
    Config getConfig(); // parámetros que se están usando
}