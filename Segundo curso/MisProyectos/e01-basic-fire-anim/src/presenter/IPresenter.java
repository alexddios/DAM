package presenter;

import config.Config;
import config.Estado;

// Lo que la vista puede pedirle al presentador
public interface IPresenter {
    void start();
    void iniciar();
    void pausar();
    void parar();
    int [][] getTemperatures();
    void aplicarConfig(Config config);
    Estado getEstado();
    int getPasos();
    Config getConfig();
    int getWidth();
    int getHeight();
    void encender(int x, int y);
}