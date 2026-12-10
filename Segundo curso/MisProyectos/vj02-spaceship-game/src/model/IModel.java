package model;

import java.util.List;

/** Lo que el Presenter puede pedirle al modelo. */
public interface IModel {
    /** Crea la nave del jugador en la esquina de arriba a la izquierda, con su velocidad, su ángulo (grados) y su tamaño (píxeles). Empieza sin empuje y sin girar. */
    void crearNave(double vx, double vy, double angle, int size);

    /** La nave del jugador (null si todavía no se ha creado). */
    Nave getNave();

    /**
     * Crea una nave que vuela sola y la añade a la lista. No tiene motor: se mueve por inercia con su velocidad inicial.
     *
     * @param id    id de su imagen en el Catalogo
     * @param x,y   posición inicial en píxeles
     * @param vx,vy velocidad en píxeles por segundo
     */
    void crearMeteorito(String id, double x, double y, double vx, double vy);

    /** Los meteoritos (lo que vuela solo), en orden de creación. */
    List<DinamicObject> getMeteoritos();

    /**
     * Crea un torpedo y lo pone en marcha. Vuela por inercia con la velocidad con la que sale.
     *
     * @param id    id de su imagen en el Catalogo
     * @param x,y   posición donde nace, en píxeles
     * @param vx,vy velocidad con la que sale, en píxeles por segundo
     * @param angle ángulo en grados (el de la nave en el momento del disparo)
     * @param size  tamaño en píxeles
     * @param vida  segundos que vive el torpedo antes de desaparecer
     */
    void crearTorpedo(String id,double x,double y, double vx, double vy, double angle,int size,double vida);

    /** Los torpedos que hay en vuelo, en orden de creación. */
    List<DinamicObject> getTorpedos();
}
