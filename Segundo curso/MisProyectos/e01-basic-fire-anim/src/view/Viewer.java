package view;

import java.awt.*;
import java.awt.image.BufferedImage;

// El Viewer es el canvas: recibe la imagen desde el hilo de la View y la pinta
public class Viewer extends Canvas{
    // volatile: la escribe el hilo de la View y la lee el EDT al pintar
    private volatile BufferedImage image;

    public void setImage(BufferedImage image){
        this.image=image;
        repaint(); // Vuelve a dibujar -> Canvas
    }

    // Pinta la imagen estirada al tamaño del lienzo usando doble buffer
    @Override
    public void paint(Graphics g){
        BufferedImage current = image; // copia local: la imagen no cambia a mitad del pintado
        if (current == null || getWidth() == 0 || getHeight()==0) return; // todavía no hay nada que pintar

        // 1. Se dibuja primero en una imagen en memoria (el buffer)
        BufferedImage buffer = new BufferedImage(getWidth(),getHeight(),BufferedImage.TYPE_INT_ARGB);
        Graphics gb = buffer.getGraphics();

        // 2. Fondo blanco, visible donde la imagen es transparente
        gb.setColor(Color.WHITE);
        gb.fillRect(0,0,getWidth(),getHeight());

        // 3. El fuego encima, escalado
        gb.drawImage(current,0,0,getWidth(),getHeight(),null);

        gb.dispose();

        // 4. El resultado se copia a pantalla de una sola vez: sin parpadeo
        g.drawImage(buffer, 0, 0, null);
    }

    // Por defecto Canvas borra el fondo antes de pintar (parpadea): se evita
    @Override
    public void update(Graphics g){
        paint(g);
    }
}
