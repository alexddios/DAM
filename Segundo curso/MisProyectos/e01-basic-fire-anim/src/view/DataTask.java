package view;

import config.Config;
import config.Estado;

// Tarea que actualiza el DataPanel. Se pasa a SwingUtilities.invokeLater
// para que se ejecute en el EDT (el hilo de Swing). Guarda los datos del momento
// en que se creó.
public class DataTask implements Runnable{
    private final DataPanel dataPanel;
    private final Estado estado;
    private final int pasos;
    private final int fps;
    private final Config config;

    public DataTask(DataPanel dataPanel, Estado estado, int pasos, int fps, Config config) {
        this.dataPanel = dataPanel;
        this.estado = estado;
        this.pasos = pasos;
        this.fps = fps;
        this.config = config;
    }

    @Override
    public void run() {
        dataPanel.actualizar(estado,pasos,fps,config);
    }
}
