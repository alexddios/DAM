package view;

import java.awt.image.BufferedImage;

// Convierte la matriz de temperaturas en una imagen: cada celda es un píxel
public class Render {
    private final Palette palette;

    public Render(Palette palette) {
        this.palette = palette;
    }

    // Crea una imagen nueva en cada llamada, del mismo tamaño que la matriz
    public BufferedImage getImage(int[][] temperatures) {
        BufferedImage image = new BufferedImage(temperatures[0].length, temperatures.length, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < temperatures.length; y++) {
            for (int x = 0; x < temperatures[0].length; x++) {
                // temperatura -> color de la paleta -> píxel (x, y)
                image.setRGB(x, y, palette.color(temperatures[y][x]));
            }
        }
        return image;
    }
}