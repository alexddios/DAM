package presenter;

/**
 * Constantes de la nave del jugador, todas juntas para poder ajustarlas desde un solo sitio.
 * Unidades: píxeles, segundos y grados.
 */
public final class Constantes {
    // Estado inicial
    public static final double VX = 0;        // velocidad inicial en x, en píxeles por segundo
    public static final double VY = 0;        // velocidad inicial en y, en píxeles por segundo
    public static final double ANGULO = 90;   // ángulo inicial en grados (0 = derecha, 90 = abajo)

    // Motor
    public static final double THRUST = 200;  // empuje del motor mientras se pulsa ↑, en píxeles por segundo al cuadrado

    // Giro
    public static final double GIRO = 180;    // grados por segundo (positivo = derecha, negativo = izquierda)

    // Aspecto
    public static final int SIZE = 50;        // lado del cuadrado de la nave en pantalla, en píxeles

    // Torpedo
    public static final int SIZE_TORPEDO = 20;

    public static final int VELOCIDAD_DISPARO = 300;   // velocidad de salida respecto a la nave, en píxeles por segundo
    public static final int DISTANCIA_DISPARO = SIZE;  // a qué distancia del centro de la nave nace, hacia donde apunta, en píxeles
    public static final double VIDA_TORPEDO = 2.5;     // segundos que vive antes de desaparecer
    public static final double CADENCIA_DISPARO = 0.25;  // segundos mínimos entre un disparo y el siguiente
    private Constantes() {
        // Clase de constantes: no se instancia
    }
}
