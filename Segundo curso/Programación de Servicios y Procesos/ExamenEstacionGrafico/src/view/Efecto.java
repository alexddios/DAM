package view;

import java.awt.Color;

/** Texto o chispa que aparece, se mueve y desaparece. */
class Efecto {
    final String texto;   // null = chispa
    final Color color;
    double x;
    double y;
    final double vx;
    final double vy;
    final double duracion;
    double edad;

    Efecto(String texto, Color color, double x, double y, double vx, double vy, double duracion) {
        this.texto = texto;
        this.color = color;
        this.x = x;
        this.y = y;
        this.vx = vx;
        this.vy = vy;
        this.duracion = duracion;
    }

    boolean avanzar(double segundos) {
        edad += segundos;
        x += vx * segundos;
        y += vy * segundos;
        return edad < duracion;
    }
}
