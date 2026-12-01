package view.fuego;

import java.awt.image.BufferedImage;

// Convierte la matriz de temperaturas en una imagen
public class Render {
    // volatile: la cambia el hilo de Swing y la lee el hilo de repintado
    private volatile Palette palette;

    public Render(Palette palette) {
        this.palette = palette;
    }

    // Crea una imagen nueva con un píxel por celda
    public BufferedImage getImage(int[][] temperatures) {
        BufferedImage image = new BufferedImage(temperatures[0].length, temperatures.length, BufferedImage.TYPE_INT_ARGB);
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