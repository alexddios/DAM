package view.fuego;

import java.awt.image.BufferedImage;

// Convierte la matriz de temperaturas en una imagen
public class Render {
    // volatile: la cambia el hilo de Swing y la lee el hilo de repintado
    private volatile Palette palette;
    private BufferedImage image;

    public Render(Palette palette) {
        this.palette = palette;
    }

    public BufferedImage getImage(int[][] temperatures) {

        if (image == null || image.getWidth() != temperatures[0].length || image.getHeight() != temperatures.length) {
            image = new BufferedImage(temperatures[0].length, temperatures.length, BufferedImage.TYPE_INT_ARGB);
        }
        for (int y = 0; y < temperatures.length; y++) {
            for (int x = 0; x < temperatures[0].length; x++) {
                image.setRGB(x, y, palette.color(temperatures[y][x]));
            }
        }
        return image;
    }

    // Cambia los colores a partir de la siguiente imagen
    public  void setPalette(Palette palette) {
        this.palette = palette;
    }
}