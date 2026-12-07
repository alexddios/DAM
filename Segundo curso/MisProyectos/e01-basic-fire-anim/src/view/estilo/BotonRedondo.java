package view.estilo;

import javax.swing.*;
import java.awt.*;

// Botón con las esquinas redondeadas; usa el color de fondo que se le asigne
public class BotonRedondo extends JButton {
    public BotonRedondo(String texto){
        super(texto);
        // Quita el relleno, el borde y el recuadro de foco que pinta Swing
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setFocusable(false);
    }
    @Override
    protected void paintComponent(Graphics g) {
        // Primero el fondo redondeado y después super, para que el texto quede encima
        g.setColor(getBackground());
        g.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
        super.paintComponent(g);
    }
}
