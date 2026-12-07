package view;

import config.Estado;
import presenter.IPresenter;
import view.estilo.Tema;
import view.fuego.Palette;
import view.fuego.Render;
import view.fuego.Viewer;
import view.panel.ControlPanel;
import view.panel.DataPanel;
import view.panel.DataTask;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

import static view.panel.Acciones.*;

// Ventana principal: monta los paneles y el Viewer, escucha los controles y avisa al Presenter
public class View extends MouseAdapter implements IView, Runnable, ActionListener, ChangeListener {
    private final ControlPanel controlPanel;
    private final DataPanel dataPanel;
    private IPresenter presenter;

    private final JFrame frame;
    private final Viewer viewer;

    private final Render render;

    // Milisegundos de espera entre repintados
    private final int FRAME_MS = 16;

    // Aviso para redibujar aunque los pasos no cambien (al cambiar de paleta)
    // volatile: la escribe el hilo de Swing y la lee el hilo de repintado
    private volatile boolean repintar;

    public View(List<Palette> palettes) {

        viewer = new Viewer();
        controlPanel = new ControlPanel(palettes);
        dataPanel = new DataPanel();
        dataPanel.setAcento(palettes.getFirst().getAcento());
        controlPanel.setAcento(palettes.getFirst().getAcento());

        frame = new JFrame("Fire Animation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel contenedor: controles y datos a la izquierda, fuego a la derecha
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Tema.FONDO);
        GridBagConstraints gc = new GridBagConstraints();

        gc.gridx = 1;
        gc.gridy = 0;
        gc.gridheight = 2;
        gc.weightx = 1;
        gc.weighty = 1;
        gc.fill = GridBagConstraints.BOTH;
        p.add(viewer, gc);

        gc.gridx = 0;
        gc.gridy = 0;
        gc.gridheight = 1;
        gc.weightx = 0;
        gc.weighty = 0;
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.anchor = GridBagConstraints.NORTH;
        p.add(controlPanel, gc);

        gc.gridy = 1;
        gc.weighty = 1;
        gc.fill = GridBagConstraints.BOTH;
        p.add(dataPanel, gc);

        frame.add(p);

        this.render = new Render(palettes.getFirst());

        frame.getRootPane().registerKeyboardAction(
                this,
                PARAR,
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );
        frame.getRootPane().registerKeyboardAction(
                this,
                ALTERNAR,
                KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );
    }

    // Los valores se colocan antes de escuchar los deslizadores, para no aplicar valores a medias
    @Override
    public void setPresenter(IPresenter presenter) {
        this.presenter = presenter;
        controlPanel.setActionListener(this);
        controlPanel.setConfig(this.presenter.getConfig());
        controlPanel.setChangeListener(this);
        viewer.addMouseListener(this);
        viewer.addMouseMotionListener(this);
    }

    @Override
    public void start() {
        // Las primeras temperaturas dan el tamaño del canvas
        viewer.setPreferredSize(new Dimension(presenter.getWidth(), presenter.getHeight()));
        // Ajusta la ventana a sus componentes y la muestra
        frame.pack();
        frame.setVisible(true);

        // Hilo de repintado
        Thread thread = new Thread(this, "fire-view");
        thread.setDaemon(true);
        thread.start();
    }

    @Override
    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(frame, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // Bucle de repintado: pinta el fuego, cuenta los FPS y actualiza los datos
    @Override
    public void run() {
        int contadorFrames = 0;
        long inicioSegundo = System.currentTimeMillis();
        int fps = 0;
        int ultimosPasosDibujados = -1;
        while (true) {
            int pasoActual = presenter.getPasos();
            if (pasoActual != ultimosPasosDibujados || repintar) {
                // Se baja antes de dibujar, para no perder un aviso que llegue mientras tanto
                repintar = false;
                viewer.setImage(render.getImage(presenter.getTemperatures()));
                ultimosPasosDibujados = pasoActual;
            }
            contadorFrames++;
            long ahora = System.currentTimeMillis();
            if (ahora - inicioSegundo >= 1000) {
                fps = contadorFrames;
                contadorFrames = 0;
                inicioSegundo = ahora;
            }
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

    // Botones y selector de paleta
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case INICIAR -> presenter.iniciar();
            case PAUSAR -> presenter.pausar();
            case PARAR -> presenter.parar();
            // El color es solo visual, así que no pasa por el presentador
            case PALETA -> {
                render.setPalette(controlPanel.getPalette());
                repintar = true;
                controlPanel.setAcento(controlPanel.getPalette().getAcento());
                dataPanel.setAcento(controlPanel.getPalette().getAcento());
            }
            case ALTERNAR -> alternarMarcha();
            case COLOR -> aplicarColor((JButton) e.getSource());
            case PINTAR -> cambiarModo();
        }
    }

    private void aplicarColor(JButton boton) {
        Color color = boton.getBackground();
        Palette nueva = Palette.crear(color.darker(), color, Color.WHITE, color, "Personalizada");
        render.setPalette(nueva);
        repintar = true;
        controlPanel.setAcento(nueva.getAcento());
        dataPanel.setAcento(nueva.getAcento());
    }

    private void alternarMarcha() {
        if (presenter.getEstado() == Estado.EN_MARCHA) {
            presenter.pausar();
        } else {
            presenter.iniciar();
        }
    }

    // Deslizadores: cualquiera de ellos aplica la configuración completa
    @Override
    public void stateChanged(ChangeEvent e) {
        presenter.aplicarConfig(controlPanel.getConfig());
    }

    @Override
    public void mousePressed(MouseEvent e) {
        prender(e);
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        prender(e);
    }

    private void prender(MouseEvent e) {
        if (!controlPanel.isModoPintar()) {
            return;      // salir sin hacer nada
        }
        presenter.encender(viewer.celdaX(e.getX()), viewer.celdaY(e.getY()));
        repintar=true;
    }
    private void cambiarModo() {
        if (controlPanel.isModoPintar()) {
            presenter.parar();
        } else {
            presenter.iniciar();
        }
        repintar =true;
    }
}
