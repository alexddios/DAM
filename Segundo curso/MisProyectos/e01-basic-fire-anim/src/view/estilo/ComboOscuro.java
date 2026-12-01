package view.estilo;

import javax.swing.*;
import javax.swing.plaf.basic.BasicArrowButton;
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.awt.*;

// Dibujo propio de un JComboBox: flecha oscura, sin resaltado claro y selección con el color de acento
public class ComboOscuro extends BasicComboBoxUI {

    @Override
    public void installUI(JComponent c) {
        super.installUI(c);
        // Colores de la lista desplegable
        listBox.setBackground(Tema.BOTON);
        listBox.setForeground(Tema.TEXTO);
        listBox.setSelectionForeground(Tema.FONDO);
        setAcento(Tema.ACENTO);
    }

    // Color de la opción señalada en la lista
    public void setAcento(Color color) {
        listBox.setSelectionBackground(color);
    }

    // Los colores son: fondo, sombra, flecha y brillo
    @Override
    protected JButton createArrowButton() {
        return new BasicArrowButton(BasicArrowButton.SOUTH, Tema.BOTON, Tema.BOTON, Tema.TEXTO, Tema.BOTON);
    }

    // Se pinta siempre como si no tuviera el foco, para que no aparezca el resaltado claro
    @Override
    public void paintCurrentValue(Graphics g, Rectangle bounds, boolean hasFocus) {
        super.paintCurrentValue(g, bounds, false);
    }

    @Override
    public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
        super.paintCurrentValueBackground(g, bounds, false);
    }
}
