package view;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.event.ActionListener;

public class ControlPanel extends JPanel {
    public static final String INICIAR = "iniciar";
    private final JButton iniciar = new JButton("Iniciar simulación");

    public ControlPanel(ActionListener listener) {
        iniciar.setActionCommand(INICIAR);
        iniciar.addActionListener(listener);
        iniciar.setFocusable(false);   // el teclado sigue en el juego
        add(iniciar);
    }

    public void setEnMarcha(boolean enMarcha) {
        iniciar.setEnabled(!enMarcha);
    }
}
