package view;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.HashMap;
import java.util.Map;

/** Carga cada imagen una sola vez. */
public class Imagenes {
    private final Map<String, BufferedImage> cargadas = new HashMap<>();

    public BufferedImage get(String archivo) {
        BufferedImage imagen = cargadas.get(archivo);
        if (imagen == null) {
            try {
                imagen = ImageIO.read(Imagenes.class.getResourceAsStream("/recursos/" + archivo));
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
            cargadas.put(archivo, imagen);
        }
        return imagen;
    }
}
