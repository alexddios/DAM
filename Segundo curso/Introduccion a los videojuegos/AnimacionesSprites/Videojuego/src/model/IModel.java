package model;

import java.util.List;

/** Lo que el Presenter puede pedirle al modelo. */
public interface IModel {
    /** Crea el objeto en la esquina de arriba a la izquierda, con su velocidad, su ángulo (grados) y su tamaño (píxeles). Empieza sin empuje y sin girar. */
    void crearDinamicObject(double vx, double vy, double angle, int size);

    /** El objeto creado (null si todavía no hay). */
    DinamicObject getDinamicObject();

    /**
     * Crea una nave que vuela sola y la añade a la lista. No tiene motor: se mueve por inercia con su velocidad inicial.
     *
     * @param id    id de su imagen en el Catalogo
     * @param x,y   posición inicial en píxeles
     * @param vx,vy velocidad en píxeles por segundo
     */
    void crearAnimacion(String id, double x, double y, double vx, double vy);

    /** Las naves que vuelan solas (sin la del jugador), en orden de creación. */
    List<DinamicObject> getAnimaciones();
}
