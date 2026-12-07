package view.fuego;

import view.estilo.Tema;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// Tabla que traduce cada temperatura (0-255) a un color ARGB
public class Palette {
    private final int [] colors = new int[256];
    private final Color acento;
    private final String nombre;

    public Palette(List<ColorTargetDTO> targets,Color acento,String nombre) {
        this.acento = acento;
        this.nombre = nombre;
        // Recorre los puntos de control de dos en dos y rellena el tramo entre ambos
        for(int i=0; i<targets.size()-1;i++){
            ColorTargetDTO from = targets.get(i);
            ColorTargetDTO to  = targets.get(i+1);

            // Rango = temperatura final - temperatura inicial
            // (hablamos de temperaturas)
            int range = to.temperatura() - from.temperatura();
            for (int t = from.temperatura(); t <= to.temperatura(); t++) {
                double ratio = (double) (t - from.temperatura()) / range; // valor entre 0 y 1

                int alpha = mix(from.alpha(), to.alpha(), ratio);
                int red = mix(from.red(), to.red(),ratio);
                int green = mix(from.green(),to.green(),ratio);
                int blue = mix(from.blue(),to.blue(),ratio) ;

                colors[t] = new Color(red,green,blue,alpha).getRGB();
            }
        }
    }
    // Color ya calculado para una temperatura
    public int color(int temperatura){
        return colors[temperatura];
    }
    // Interpolación lineal de un canal de color
    private int mix(int v1, int v2, double ratio){
        return (int) Math.round(v1 + (v2-v1) * ratio);
    }

    public static Palette crear(Color bajo, Color medio, Color alto,
                                Color acento, String nombre) {
        List<ColorTargetDTO> targets = new ArrayList<>();
        targets.add(new ColorTargetDTO(0,0,0,0,0));
        targets.add(new ColorTargetDTO(20, 255, bajo.getRed(), bajo.getGreen(), bajo.getBlue()));
        targets.add(new ColorTargetDTO(80, 255, medio.getRed(), medio.getGreen(), medio.getBlue()));
        targets.add(new ColorTargetDTO(255, 255, alto.getRed(), alto.getGreen(), alto.getBlue()));

        return new Palette(targets,acento,nombre);
    }

    // Paleta del fuego clásico
    public static  Palette createPaletteClasica(){
        List<ColorTargetDTO> targets = new ArrayList<>();
        targets.add(new ColorTargetDTO(0,0,0,0,0));// transparente
        targets.add(new ColorTargetDTO(20,255,224,58,0));// rojo anaranjado
        targets.add(new ColorTargetDTO(80,255,255,208,32));// amarillo
        targets.add(new ColorTargetDTO(255,255,255,255,255));// blanco

        return new Palette(targets, Tema.ACENTO,"Clásica");
    }
    // Fuego azul
    public static  Palette createPaletteAzul(){
        List<ColorTargetDTO> targets = new ArrayList<>();
        targets.add(new ColorTargetDTO(0,0,0,0,0));
        targets.add(new ColorTargetDTO(20,255,0, 40, 180));
        targets.add(new ColorTargetDTO(80,255,0, 170, 255));
        targets.add(new ColorTargetDTO(255,255,255,255,255));

        return new Palette(targets,new Color(0,170,255),"Azul");
    }
    // Fuego verde
    public static  Palette createPaletteVerde(){
        List<ColorTargetDTO> targets = new ArrayList<>();
        targets.add(new ColorTargetDTO(0,0,0,0,0));
        targets.add(new ColorTargetDTO(20,255,0, 90, 20));
        targets.add(new ColorTargetDTO(80,255,60, 220, 40));
        targets.add(new ColorTargetDTO(255,255,255,255,255));

        return new Palette(targets,new Color(60,220,40),"Verde");
    }

    // Color de la interfaz que acompaña a esta paleta
    public Color getAcento() {
        return acento;
    }
    @Override
    public String toString(){
        // Texto que muestra el selector de paletas
        return nombre;
    }
}