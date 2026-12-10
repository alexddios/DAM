package view;

import java.awt.*;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;

/**
 * Fuego del motor de la nave. No sale de un archivo: se dibuja una vez al crearse, en varios frames
 * con la llama de distinto largo, y al ir cambiando de frame parece que tiembla.
 * Cada frame es un cuadrado con la base de la llama en el borde derecho y la punta hacia la izquierda:
 * con ángulo 0 la nave mira a la derecha, así que la llama queda detrás de ella.
 */
public class Llama {
    private static final int LADO = 64;   // lado de cada frame en píxeles; al pintarlo se escala al tamaño de la nave
    // Largo de la llama en cada frame, como fracción del lado: al alternarlos la llama crece y encoge
    private static final double[] LARGOS = {0.95, 0.72, 0.88, 0.66, 0.92, 0.78};

    private final BufferedImage[] frames;

    public Llama() {
        frames = new BufferedImage[LARGOS.length];
        for (int i = 0; i < LARGOS.length; i++) {
            frames[i] = dibujarFrame(LARGOS[i]);
        }
    }

    /** Frame número i; si i se pasa del último vuelve a empezar. */
    public BufferedImage getFrame(int i) {
        return frames[i % frames.length];
    }

    public int getNumFrames() {
        return frames.length;
    }

    /** Tres capas, de fuera a dentro: naranja, amarilla y casi blanca, cada una más corta y estrecha. */
    private BufferedImage dibujarFrame(double largo) {
        BufferedImage imagen = new BufferedImage(LADO, LADO, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = imagen.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(new Color(255, 110, 20, 210));
        g.fill(forma(largo, 0.20));
        g.setColor(new Color(255, 200, 50, 230));
        g.fill(forma(largo * 0.70, 0.13));
        g.setColor(new Color(255, 250, 210));
        g.fill(forma(largo * 0.40, 0.07));
        g.dispose();
        return imagen;
    }

    /**
     * Forma de gota tumbada: base recta en el borde derecho y punta hacia la izquierda.
     *
     * @param largo     largo de la llama, como fracción del lado
     * @param medioAlto mitad del alto de la base, como fracción del lado
     */
    private Shape forma(double largo, double medioAlto) {
        double base = LADO;                  // x de la base (borde derecho)
        double punta = LADO - largo * LADO;  // x de la punta
        double centroY = LADO / 2.0;
        double h = medioAlto * LADO;
        Path2D.Double p = new Path2D.Double();
        p.moveTo(base, centroY - h);
        // Las curvas pasan por fuera de la línea recta para que la llama sea más gorda cerca de la base
        p.quadTo(base - largo * LADO * 0.45, centroY - h * 1.15, punta, centroY);
        p.quadTo(base - largo * LADO * 0.45, centroY + h * 1.15, base, centroY + h);
        p.closePath();
        return p;
    }
}
