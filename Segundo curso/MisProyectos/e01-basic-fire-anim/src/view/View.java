package view;

import config.Config;
import presenter.IPresenter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// La View es la ventana: contiene el Viewer (canvas) y los paneles, escucha los botones
// y tiene un hilo propio que pide los datos al Presenter y los pinta
public class View implements IView, Runnable, ActionListener {
    private final ControlPanel controlPanel;
    private final DataPanel dataPanel;
    private IPresenter presenter;

    private final JFrame frame;
    private final Viewer viewer;

    private final Render render;

    private final int FRAME_MS = 16; // ms entre repintados: unos 60 por segundo

    // actionCommand de cada botón, para distinguirlos en actionPerformed
    public static final String INICIAR = "BTN_INICIAR";
    public static final String PAUSAR = "BTN_PAUSAR";
    public static final String PARAR = "BTN_PARAR";
    public static final String APLICAR = "BTN_APLICAR";

    // Monta la ventana, pero no la muestra: todavía falta el presenter
    public View(Palette palette) {
        viewer = new Viewer();
        controlPanel = new ControlPanel();
        dataPanel = new DataPanel();

        frame = new JFrame("Fire Animation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();

        // Viewer: columna derecha, ocupa las dos filas y todo el espacio sobrante
        gc.gridx = 1;
        gc.gridy = 0;
        gc.gridheight = 2;
        gc.weightx = 1;
        gc.weighty = 1;
        gc.fill = GridBagConstraints.BOTH;
        p.add(viewer, gc);

        // ControlPanel: columna izquierda, arriba
        gc.gridx = 0;
        gc.gridy = 0;
        gc.gridheight = 1;
        gc.weightx = 0;
        gc.weighty = 0;
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.anchor = GridBagConstraints.NORTH;
        p.add(controlPanel, gc);

        // DataPanel: columna izquierda, debajo
        gc.gridy = 1;
        gc.weighty = 1;
        gc.fill = GridBagConstraints.BOTH;
        p.add(dataPanel, gc);

        frame.add(p);

        this.render = new Render(palette);
    }

    // Guarda el presenter y registra la propia View como listener de los botones
    @Override
    public void setPresenter(IPresenter presenter) {
        this.presenter = presenter;
        controlPanel.setActionListener(this);
    }

    // Ajusta el tamaño de la ventana, la muestra y arranca el hilo de pintado
    @Override
    public void start() {
        int[][] temperatures = presenter.getTemperatures();

        // El tamaño de la matriz define el tamaño inicial del lienzo
        viewer.setPreferredSize(new Dimension(temperatures[0].length, temperatures.length));
        // Frame: ventana principal
        frame.pack(); // ajusta la ventana a sus componentes
        frame.setVisible(true);

        // Hilo de la vista
        Thread thread = new Thread(this, "fire-view");
        thread.setDaemon(true);
        thread.start();
    }

    @Override
    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(frame, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // Bucle de pintado: cada vuelta repinta el fuego, cuenta los FPS y actualiza los datos
    @Override
    public void run() {
        int contadorFrames = 0;
        long inicioSegundo = System.currentTimeMillis();
        int fps = 0;
        while (true) {
            // temperaturas -> imagen (Render) -> lienzo (Viewer)
            viewer.setImage(render.getImage(presenter.getTemperatures()));
            contadorFrames++;
            long ahora = System.currentTimeMillis();
            // Cada segundo, los frames contados son los FPS (vale 0 el primer segundo)
            if (ahora - inicioSegundo >= 1000) {
                fps = contadorFrames;
                contadorFrames = 0;
                inicioSegundo = ahora;
            }
            // Los JLabel solo se tocan desde el EDT
            SwingUtilities.invokeLater(new DataTask(this.dataPanel,
                    presenter.getEstado(),
                    presenter.getPasos(),
                    fps,
                    presenter.getConfig()));
            try {
                Thread.sleep(FRAME_MS);
            } catch (InterruptedException e) {
                return; // si interrumpen el hilo, simplemente termina
            }
        }
    }

    // Se ejecuta al pulsar un botón: avisa al presenter según el actionCommand
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case INICIAR -> presenter.iniciar();
            case PAUSAR -> presenter.pausar();
            case PARAR -> presenter.parar();
            case APLICAR -> presenter.aplicarConfig(controlPanel.getConfig());
        }
    }

}
