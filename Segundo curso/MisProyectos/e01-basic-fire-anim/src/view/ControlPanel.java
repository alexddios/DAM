package view;

import config.Config;

import javax.swing.*;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionListener;

public class ControlPanel extends JPanel {
    private int fila;
    private final JButton iniciar;
    private final JButton pausar;
    private final JButton parar;

    private final JSlider chispas;
    private final JSlider puntosFrios;
    private final JSlider enfriamiento;
    public ControlPanel(){
        setBorder(BorderFactory.createTitledBorder("Panel de Control"));
        setLayout(new GridBagLayout());
        this.fila =0;

        iniciar = new JButton("▶ Iniciar");
        pausar = new JButton("⏸ Pausar");
        parar = new JButton("⏹ Parar");

        addBotones();

        chispas = new JSlider(Config.CHISPAS_MIN,Config.CHISPAS_MAX);
        puntosFrios = new JSlider(Config.PUNTO_FRIO_MIN,Config.PUNTO_FRIO_MAX);
        enfriamiento = new JSlider(Config.ENFRIAMIENTO_MIN,Config.ENFRIAMIENTO_MAX);

        chispas.setMajorTickSpacing(10);
        puntosFrios.setMajorTickSpacing(10);
        enfriamiento.setMajorTickSpacing(2);

        chispas.setPaintTicks(true);
        puntosFrios.setPaintTicks(true);
        enfriamiento.setPaintTicks(true);

        chispas.setPaintLabels(true);
        puntosFrios.setPaintLabels(true);
        enfriamiento.setPaintLabels(true);

        addFila("Chispas (%)",chispas);
        addFila("Puntos fríos",puntosFrios);
        addFila("Enfriamiento",enfriamiento);
    }
    private void addBotones() {
        JPanel panelBotones = new JPanel(new GridBagLayout());
        GridBagConstraints cb = new GridBagConstraints();
        cb.gridy = 0;
        cb.insets = new Insets(2, 2, 2, 2);

        cb.gridx = 0;
        panelBotones.add(iniciar, cb);
        cb.gridx = 1;
        panelBotones.add(pausar, cb);
        cb.gridx = 2;
        panelBotones.add(parar, cb);


        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = fila;
        c.gridwidth = 2;
        add(panelBotones, c);
        fila++;
    }
    private void addFila(String texto, JComponent componente) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = fila;
        c.insets = new Insets(2, 4, 2, 4);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        add(new JLabel(texto), c);

        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        add(componente, c);

        fila++;
    }

    public void setActionListener(ActionListener listener) {
        // 1. Etiquetar cada botón con su comando, para que el listener sepa cuál se pulsó
        iniciar.setActionCommand(View.INICIAR);
        pausar.setActionCommand(View.PAUSAR);
        parar.setActionCommand(View.PARAR);

        // 2. El mismo listener escucha a los cuatro botones
        iniciar.addActionListener(listener);
        pausar.addActionListener(listener);
        parar.addActionListener(listener);
    }

    public void setChangeListener(ChangeListener listener){
        chispas.addChangeListener(listener);
        puntosFrios.addChangeListener(listener);
        enfriamiento.addChangeListener(listener);
    }
    public Config getConfig(){
        return new Config(chispas.getValue(),puntosFrios.getValue(),enfriamiento.getValue());
    }

    public void setConfig(Config config){
        chispas.setValue(config.chispas());
        puntosFrios.setValue(config.puntosFrios());
        enfriamiento.setValue(config.enfriamiento());
    }
}
