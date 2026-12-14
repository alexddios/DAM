package view;

import presenter.IPresenter;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferStrategy;

public class View implements IView, ActionListener, Runnable {
    private final Escena escena;
    private double zoom = 1;   // para que quepa en pantallas bajas
    private IPresenter presenter;
    private Canvas canvas;
    private ControlPanel controles;

    public View(Catalogo catalogo) {
        this.escena = new Escena(catalogo);
    }

    @Override
    public void setPresenter(IPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void mostrar() {
        JFrame ventana = new JFrame("Estación de recarga eléctrica");
        canvas = new Canvas();
        int altoLibre = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().height - 90;
        zoom = Math.min(1, altoLibre / (double) Escena.ALTO);
        canvas.setPreferredSize(new Dimension((int) (Escena.ANCHO * zoom), (int) (Escena.ALTO * zoom)));
        canvas.addKeyListener(new Teclado());
        controles = new ControlPanel(this);
        ventana.add(canvas, BorderLayout.CENTER);
        ventana.add(controles, BorderLayout.SOUTH);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.pack();
        ventana.setResizable(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
        canvas.createBufferStrategy(2);
        canvas.requestFocus();

        Thread repintado = new Thread(this);
        repintado.setDaemon(true);
        repintado.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (ControlPanel.INICIAR.equals(e.getActionCommand())) {
            presenter.iniciar();
            controles.setEnMarcha(true);
        }
    }

    /** Enter o espacio hacen lo mismo que el botón. */
    private class Teclado extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER || e.getKeyCode() == KeyEvent.VK_SPACE) {
                actionPerformed(new ActionEvent(canvas, ActionEvent.ACTION_PERFORMED, ControlPanel.INICIAR));
            }
        }
    }

    @Override
    public void run() {
        BufferStrategy buffer = canvas.getBufferStrategy();
        boolean enMarcha = false;
        while (true) {
            var foto = presenter.getFoto();
            Graphics2D g = (Graphics2D) buffer.getDrawGraphics();
            g.scale(zoom, zoom);
            escena.pintar(g, foto, System.currentTimeMillis());
            g.dispose();
            buffer.show();
            Toolkit.getDefaultToolkit().sync();

            if (enMarcha && !foto.enMarcha()) {
                SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        controles.setEnMarcha(false);
                    }
                });
            }
            enMarcha = foto.enMarcha();

            try {
                Thread.sleep(16);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}
