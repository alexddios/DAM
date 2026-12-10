package model;

/**
 * La nave del jugador: un DinamicObject con motor y giro que manda el jugador.
 * Guarda el empuje y el giro que pide con empujar() y girar(); el DinamicObject los lee en cada paso
 * a través de getEmpuje() y getGiro(), que aquí devuelven esos valores (en la base devuelven 0).
 */
public class Nave extends DinamicObject{
    // volatile: lo escribe girar() desde el hilo de la ventana y lo lee integrar() en el hilo del objeto.
    // Es la velocidad angular que pide el jugador, en grados por segundo (negativa = izquierda, 0 = no gira).
    // Va aparte de "datos" para que solo el hilo del objeto escriba "datos" y no se pierda ninguna orden.
    private volatile double giro;
    // volatile: lo escribe empujar() desde el hilo de la ventana y lo lee integrar() en el hilo del objeto.
    // Es el empuje del motor en píxeles por segundo al cuadrado (0 = motor apagado). Va aparte de "datos" por lo mismo que giro.
    private volatile double empuje;


    public Nave(String idImagen, double x, double y, double vx, double vy, double angle, int size, int anchoMundo, int altoMundo){
        super(idImagen, x, y, vx, vy, angle, size, anchoMundo, altoMundo);
    }
    /**
     * Pide al objeto que gire a esa velocidad hasta que se le diga otra cosa.
     * Se llama desde otro hilo (el de la ventana): solo guarda la orden, la aplica el hilo del objeto en el siguiente paso.
     *
     * @param gradosPorSegundo velocidad angular: negativa gira a la izquierda, positiva a la derecha, 0 deja de girar
     */
    public void girar(double gradosPorSegundo) {
        this.giro = gradosPorSegundo;
    }

    /**
     * Pide al objeto que empuje con esa fuerza hasta que se le diga otra cosa.
     * Se llama desde otro hilo (el de la ventana): solo guarda la orden, la aplica el hilo del objeto en el siguiente paso.
     * El empuje va en la dirección a la que mira el objeto (ver integrar).
     *
     * @param empuje fuerza en píxeles por segundo al cuadrado; 0 apaga el motor
     */
    public void empujar(double empuje){
        this.empuje = empuje;
    }
    /** true mientras el jugador tiene el motor encendido (empuje mayor que 0). La vista lo usa para pintar el fuego de la cola. */
    public boolean motorEncendido() {
        return empuje > 0;
    }

    /** Empuje actual del motor, que lee integrar() en cada paso. */
    @Override
    protected double getEmpuje() { return empuje; }

    /** Velocidad angular actual, que lee integrar() en cada paso. */
    @Override
    protected double getGiro()   { return giro; }
}
