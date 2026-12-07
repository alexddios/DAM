package view.panel;

import config.Config;
import config.Estado;
import view.estilo.Tema;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

// Panel que muestra el estado, los pasos, los FPS y los parámetros actuales
public class DataPanel extends JPanel {
    // Siguiente fila libre del GridBagLayout
    private int fila;
    private final JLabel estadoLabel;
    private final JLabel pasosLabel;
    private final JLabel fpsLabel;
    private final JLabel chispasLabel;
    private final JLabel puntosFriosLabel;
    private final JLabel enfriamientoLabel;
    private final JLabel velocidadLabel;
    private final TitledBorder titledBorder;

    public DataPanel(){
        setBackground(Tema.PANEL);
        titledBorder = new TitledBorder("Panel de Datos");
        titledBorder.setTitleColor(Tema.ACENTO);
        setBorder(titledBorder);
        setLayout(new GridBagLayout());
        this.fila = 0;

        estadoLabel = new JLabel();
        pasosLabel = new JLabel();
        fpsLabel = new JLabel();
        chispasLabel = new JLabel();
        puntosFriosLabel = new JLabel();
        enfriamientoLabel = new JLabel();
        velocidadLabel = new JLabel();
        addFila("Estado: ", estadoLabel);
        addFila("Pasos: ", pasosLabel);
        addFila("FPS: ", fpsLabel);
        addFila("Chispas: ", chispasLabel);
        addFila("Puntos fríos: ", puntosFriosLabel);
        addFila("Enfriamiento: ", enfriamientoLabel);
        addFila("Velocidad: ", velocidadLabel);

    }
    // Añade una fila con el nombre del dato y la etiqueta de su valor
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
        add(componente, c);

        fila++;
    }
    // Refresca los valores; solo se debe llamar desde el hilo de Swing (EDT)
    public void actualizar(Estado estado, int pasos, int fps, Config config){
        estadoLabel.setText(nombreEstado(estado));
        pasosLabel.setText(String.valueOf(pasos));
        fpsLabel.setText(String.valueOf(fps));
        chispasLabel.setText(String.format("%d%%",config.chispas()));
        puntosFriosLabel.setText(String.format("%d%%",config.puntosFrios()));
        enfriamientoLabel.setText(String.valueOf(config.enfriamiento()));
        velocidadLabel.setText(String.valueOf(config.velocidad()));
    }
    // Texto legible de cada estado
    private String nombreEstado(Estado estado){
        return switch (estado){
            case PARADO -> "Parado";
            case EN_MARCHA -> "En marcha";
            case EN_PAUSA -> "En pausa";
        };
    }
    // Cambia el color del título por el acento de la paleta
    public void setAcento(Color color){
        titledBorder.setTitleColor(color);
        repaint();
    }
}
