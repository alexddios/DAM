package presenter;

import config.Config;
import config.Estado;

// Contrato del presenter: lo que la vista y Main pueden pedirle
public interface IPresenter {
    void start(); // conecta las piezas y arranca la aplicación
    void iniciar(); // botón Iniciar
    void pausar(); // botón Pausar
    void parar(); // botón Parar
    int [][] getTemperatures(); // datos que la vista pinta en cada frame
    void aplicarConfig(Config config); // botón Aplicar
    Estado getEstado(); // para el panel de datos
    int getPasos(); // para el panel de datos
    Config getConfig(); // para el panel de datos
}