package view;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// Convierte una temperatura (0 a 255) en un color ARGB
public class Palette {
    private final int [] colors = new int[256]; // un color por temperatura, calculado una sola vez

    // Calcula todos los colores intermedios entre los puntos de referencia.
    // Los puntos deben ir ordenados, empezar en 0 y terminar en 255.
    public Palette(List<ColorTargetDTO> targets) {
        // 1. Recorrer los puntos por parejas (from, to): cada pareja es un tramo
        for(int i=0; i<targets.size()-1;i++){
            ColorTargetDTO from = targets.get(i);
            ColorTargetDTO to  = targets.get(i+1);

            // 2. Rango del tramo: cuántas temperaturas hay entre los dos puntos
            int range = to.temperatura() - from.temperatura();
            // 3. Calcular el color de cada temperatura del tramo
            for (int t = from.temperatura(); t <= to.temperatura(); t++) {
                double ratio = (double) (t - from.temperatura()) / range; // de 0 a 1; el (double) evita la división entera

                int alpha = mix(from.alpha(), to.alpha(), ratio);
                int red = mix(from.red(), to.red(),ratio);
                int green = mix(from.green(),to.green(),ratio);
                int blue = mix(from.blue(),to.blue(),ratio) ;

                // Color recibe (r, g, b, a) y getRGB() lo empaqueta en un int ARGB
                colors[t] = new Color(red,green,blue,alpha).getRGB();
            }
        }
    }
    // Color ya calculado para una temperatura: solo lee el array
    public int color(int temperatura){
        return colors[temperatura];
    }
    // Interpolación lineal: con ratio 0 da v1 y con ratio 1 da v2
    private int mix(int v1, int v2, double ratio){
        return (int) Math.round(v1 + (v2-v1) * ratio);
    }

    // Crea la paleta del fuego. La temperatura 0 tiene alfa 0 (transparente)
    public static  Palette createPalette(){
        List<ColorTargetDTO> targets = new ArrayList<>();
        targets.add(new ColorTargetDTO(0,0,0,0,0)); // negro transparente
        targets.add(new ColorTargetDTO(20,255,224,58,0)); // rojo anaranjado
        targets.add(new ColorTargetDTO(80,255,255,208,32)); // amarillo
        targets.add(new ColorTargetDTO(255,255,255,255,255)); // blanco

        return new Palette(targets);
    }
}