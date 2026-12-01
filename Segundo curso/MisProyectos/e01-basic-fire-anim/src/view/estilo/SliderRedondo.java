package view.estilo;

import javax.swing.*;
import javax.swing.plaf.basic.BasicSliderUI;
import java.awt.*;

// Dibujo propio de la barra de un JSlider: fina, redondeada y rellena hasta el tirador
public class SliderRedondo extends BasicSliderUI {
    private static final int GROSOR_BARRA = 6;
    private final Color color;

    public SliderRedondo(JSlider slider,Color color){
        super(slider);
        this.color=color;
    }

    @Override
    public void paintTrack(Graphics g) {
        // trackRect es la zona reservada a la barra: dibujamos una franja fina centrada en ella
        int y = trackRect.y + (trackRect.height - GROSOR_BARRA) / 2;

        // Barra completa, en un color apagado
        g.setColor(Tema.BORDE);
        g.fillRoundRect(trackRect.x, y, trackRect.width, GROSOR_BARRA, GROSOR_BARRA, GROSOR_BARRA);

        // Encima, el tramo desde el inicio hasta el centro del tirador
        int relleno = thumbRect.x + thumbRect.width / 2 - trackRect.x;
        g.setColor(color);
        g.fillRoundRect(trackRect.x, y, relleno, GROSOR_BARRA, GROSOR_BARRA, GROSOR_BARRA);
    }
}
