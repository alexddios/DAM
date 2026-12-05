package view.fuego;

import view.estilo.Tema;

import java.awt.*;
import java.awt.image.BufferedImage;

// El Viewer es el canvas: recibe la imagen desde el hilo de la View y la pinta
public class Viewer extends Canvas{
    private volatile BufferedImage image;
    private BufferedImage buffer;

    public void setImage(BufferedImage image){
        this.image=image;
        repaint(); // Vuelve a dibujar -> Canvas
    }

    // Doble buffer: se dibuja en memoria y se vuelca de una vez
    @Override
    public void paint(Graphics g){
        BufferedImage current = image;
        if (current == null || getWidth() == 0 || getHeight()==0) return;

        if (buffer==null || buffer.getWidth() != getWidth() || buffer.getHeight()!= getHeight()) {
            buffer = new BufferedImage(getWidth(),getHeight(),BufferedImage.TYPE_INT_ARGB);
        }
        Graphics gb = buffer.getGraphics();

        gb.setColor(Tema.FONDO_FUEGO);
        gb.fillRect(0,0,getWidth(),getHeight());

        gb.drawImage(current,0,0,getWidth(),getHeight(),null);

        gb.dispose();

        g.drawImage(buffer, 0, 0, null);
    }

    // Evita que AWT borre el fondo antes de repintar (parpadeo)
    @Override
    public void update(Graphics g){
        paint(g);
    }
}
