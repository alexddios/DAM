package presenter;

import java.util.List;

/** Lo que la vista puede pedirle al Presenter. */
public interface IPresenter {
    /** Crea la nave, muestra la ventana y la pone en marcha. */
    void start();

    /** Id de la imagen y posición de la nave del jugador. La vista lo pide en cada repintado. */
    DinamicObjectDTO getNave();


    /** Tecla ←: el objeto gira a la izquierda hasta que se llame a dejarGirar. La vista lo llama al pulsar la tecla. */
    void girarIzquierda();

    /** Tecla →: el objeto gira a la derecha hasta que se llame a dejarGirar. La vista lo llama al pulsar la tecla. */
    void girarDerecha();

    /** Soltar ← o →: el objeto deja de girar. La vista lo llama al soltar la tecla. */
    void dejarGirar();

    /** Tecla ↑: enciende el motor; el objeto acelera hacia donde mira hasta que se llame a apagarMotor. */
    void encenderMotor();

    /** true mientras el motor está encendido. La vista lo pide en cada repintado para pintar el fuego de la cola. */
    boolean motorEncendido();

    /** Soltar ↑: apaga el motor; el objeto no frena, sigue con la velocidad que llevaba (inercia). */
    void apagarMotor();

    /** Imagen y posición de cada meteorito. La vista lo pide en cada repintado. */
    List<DinamicObjectDTO> getMeteoritos();

    /** Tecla Espacio: la nave dispara un torpedo hacia donde mira. La vista lo llama al pulsar la tecla. */
    void disparar();

    /** Imagen y posición de cada torpedo en vuelo. La vista lo pide en cada repintado. */
    List<DinamicObjectDTO> getTorpedos();
}

