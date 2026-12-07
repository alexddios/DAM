package view.panel;

import config.Config;
import view.estilo.BotonRedondo;
import view.estilo.ComboOscuro;
import view.estilo.SliderRedondo;
import view.estilo.Tema;
import view.fuego.Palette;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

// Panel con los botones de la animación, los deslizadores de los parámetros y el selector de paleta
public class ControlPanel extends JPanel {
    // Siguiente fila libre del GridBagLayout
    private int fila;
    private final JButton iniciar;
    private final JButton pausar;
    private final JButton parar;

    private final JSlider chispas;
    private final JSlider puntosFrios;
    private final JSlider enfriamiento;
    private final JSlider velocidad;
    private final TitledBorder titledBorder;
    private final JComboBox<Palette> paletteJComboBox;
    private final ComboOscuro comboUI;
    private final List<JButton> colores = new ArrayList<>();
    private final JCheckBox modoPintar;

    public ControlPanel(List<Palette> palettes){
        setBackground(Tema.PANEL);
        titledBorder = new TitledBorder("Panel de Control");
        titledBorder.setTitleColor(Tema.ACENTO);
        setBorder(titledBorder);
        setLayout(new GridBagLayout());
        this.fila =0;

        iniciar = new BotonRedondo("▶ Iniciar");
        pausar = new BotonRedondo("⏸ Pausar");
        parar = new BotonRedondo("⏹ Parar");

        estilarBoton(iniciar);
        estilarBoton(pausar);
        estilarBoton(parar);


        addBotones();

        // Solo se fijan los límites: los valores iniciales llegan del modelo con setConfig()
        chispas = new JSlider(Config.CHISPAS_MIN,Config.CHISPAS_MAX);
        puntosFrios = new JSlider(Config.PUNTO_FRIO_MIN,Config.PUNTO_FRIO_MAX);
        enfriamiento = new JSlider(Config.ENFRIAMIENTO_MIN,Config.ENFRIAMIENTO_MAX);
        velocidad = new JSlider(Config.VELOCIDAD_MIN,Config.VELOCIDAD_MAX);

        chispas.setMajorTickSpacing(10);
        puntosFrios.setMajorTickSpacing(10);
        enfriamiento.setMajorTickSpacing(2);
        velocidad.setMajorTickSpacing(33);

        chispas.setPaintTicks(true);
        puntosFrios.setPaintTicks(true);
        enfriamiento.setPaintTicks(true);
        velocidad.setPaintTicks(true);

        chispas.setPaintLabels(true);
        puntosFrios.setPaintLabels(true);
        enfriamiento.setPaintLabels(true);
        velocidad.setPaintLabels(true);

        // Más anchos para que los números no queden juntos (la altura no cambia)
        chispas.setPreferredSize(new Dimension(300,chispas.getPreferredSize().height));
        puntosFrios.setPreferredSize(new Dimension(300,puntosFrios.getPreferredSize().height));

        addFila("Chispas (%)",chispas);
        addFila("Puntos fríos (%)",puntosFrios);
        addFila("Enfriamiento",enfriamiento);
        addFila("Velocidad",velocidad);

        // Selector de paleta: cada opción muestra el toString() de la Palette
        paletteJComboBox = new JComboBox<>();
        for (Palette p:palettes){
            paletteJComboBox.addItem(p);
        }
        addFila("Paleta",paletteJComboBox);

        JPanel rejilla = new JPanel(new GridLayout(2, 8, 4, 4));   // 2 filas, 8 columnas, 4 px de hueco
        for (int i = 0; i < 16; i++) {
            JButton boton = new BotonRedondo("");
            boton.setPreferredSize(new Dimension(32, 32));
            boton.setBackground(Color.getHSBColor(i/16f, 1f, 1f));
            colores.add(boton);
            rejilla.add(boton);
        }
        addFila("Colores", rejilla);

        // Después de addFila, que también cambia el color de fondo
        comboUI = new ComboOscuro();
        estilarCombo();

        paletteJComboBox.setFocusable(false);

        modoPintar = new JCheckBox();
        modoPintar.setFocusable(false);
        addFila("Modo pintar",modoPintar);
    }
    // Coloca los tres botones en línea dentro de su propio panel
    private void addBotones() {
        JPanel panelBotones = new JPanel(new GridBagLayout());
        panelBotones.setBackground(Tema.PANEL);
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
    // Añade una fila con una etiqueta a la izquierda y el componente a la derecha
    private void addFila(String texto, JComponent componente) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = fila;
        c.insets = new Insets(2, 4, 2, 4);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        JLabel label = new JLabel(texto);
        label.setForeground(Tema.TEXTO_SUAVE);
        add(label, c);

        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        componente.setForeground(Tema.TEXTO);
        componente.setBackground(Tema.PANEL);
        add(componente, c);

        fila++;
    }

    public void setActionListener(ActionListener listener) {
        // 1. Etiquetar cada botón con su comando, para que el listener sepa cuál se pulsó
        iniciar.setActionCommand(Acciones.INICIAR);
        pausar.setActionCommand(Acciones.PAUSAR);
        parar.setActionCommand(Acciones.PARAR);
        paletteJComboBox.setActionCommand(Acciones.PALETA);
        modoPintar.setActionCommand(Acciones.PINTAR);

        // 2. El mismo listener escucha a los botones y al selector de paleta
        iniciar.addActionListener(listener);
        pausar.addActionListener(listener);
        parar.addActionListener(listener);
        paletteJComboBox.addActionListener(listener);
        for (JButton boton : colores){
            boton.setActionCommand(Acciones.COLOR);
            boton.addActionListener(listener);
        }
        modoPintar.addActionListener(listener);
    }

    // Registra el listener en todos los deslizadores
    public void setChangeListener(ChangeListener listener){
        chispas.addChangeListener(listener);
        puntosFrios.addChangeListener(listener);
        enfriamiento.addChangeListener(listener);
        velocidad.addChangeListener(listener);
    }
    // Lee los valores actuales de los deslizadores
    public Config getConfig(){
        return new Config(chispas.getValue(),puntosFrios.getValue(),enfriamiento.getValue(),velocidad.getValue());
    }

    // Coloca los deslizadores en los valores indicados
    public void setConfig(Config config){
        chispas.setValue(config.chispas());
        puntosFrios.setValue(config.puntosFrios());
        enfriamiento.setValue(config.enfriamiento());
        velocidad.setValue(config.velocidad());
    }
    // Colores del tema para un botón
    private void estilarBoton(JButton boton){
        boton.setForeground(Tema.TEXTO);
        boton.setBackground(Tema.BOTON);
    }
    // Cambia la clase que dibuja el deslizador
    private void estilarSlider(JSlider slider,Color color){
        slider.setUI(new SliderRedondo(slider,color));
    }
    // Cambia la clase que dibuja el selector y le pone los colores del tema
    private void estilarCombo(){
        paletteJComboBox.setUI(comboUI);
        paletteJComboBox.setForeground(Tema.TEXTO);
        paletteJComboBox.setBackground(Tema.BOTON);
    }
    // Aplica el color de acento de la paleta al título, los deslizadores y el selector
    public void setAcento(Color color){
        titledBorder.setTitleColor(color);
        comboUI.setAcento(color);
        estilarSlider(chispas,color);
        estilarSlider(puntosFrios,color);
        estilarSlider(enfriamiento,color);
        estilarSlider(velocidad,color);
        repaint();
    }
    public boolean isModoPintar() {
        return modoPintar.isSelected();
    }
    // Paleta elegida en el selector
    public Palette getPalette(){
        return paletteJComboBox.getItemAt(paletteJComboBox.getSelectedIndex());
    }
}
