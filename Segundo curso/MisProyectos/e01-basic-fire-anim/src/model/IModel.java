package model;

import config.Config;
import config.Estado;

// Lo que el presentador puede pedirle al modelo
public interface IModel {
    void update();
    void start();
    int[][] getTemperatures();
    void iniciar();
    void pausar();
    void parar();
    Estado getEstado();
    int getPasos();
    void aplicarConfig(Config config);
    Config getConfig();
    int getWidth();
    int getHeight();
    void encender(int x, int y);
}