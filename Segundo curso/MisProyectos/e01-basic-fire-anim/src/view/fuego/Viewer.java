package view.fuego;

import view.estilo.Tema;

import java.awt.*;
import java.awt.image.BufferedImage;

// El Viewer es el canvas: recibe la imagen desde el hilo de la View y la pinta
public class Viewer extends Canvas{
    private volatile BufferedImage image;
    private BufferedImage buffer;
    private double escala;
    private double margenIzq;
    private double margenSup;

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
        // max en vez de min: la imagen llena todo el canvas y lo que sobra se recorta (sin barras)
        escala = Math.max((double) getWidth()/current.getWidth(),(double) getHeight()/current.getHeight());
        double ancho = current.getWidth() * escala;
        double alto = current.getHeight() * escala;
        margenIzq = (getWidth() - ancho) / 2;
        margenSup = (getHeight() - alto) / 2;

        gb.setColor(Tema.FONDO_FUEGO);
        gb.fillRect(0,0,getWidth(),getHeight());

        gb.drawImage(current,(int) margenIzq,(int) margenSup,(int) ancho,(int) alto, null);
        gb.dispose();

        g.drawImage(buffer, 0, 0, null);
    }
    public int celdaX(int pixelX) {
        return (int) ((pixelX-margenIzq)/escala);    // los dos pasos del ejemplo
    }

    public int celdaY(int pixelY) {
        return (int) ((pixelY-margenSup)/escala);
    }

    // Evita que AWT borre el fondo antes de repintar (parpadeo)
    @Override
    public void update(Graphics g){
        paint(g);
    }
}
