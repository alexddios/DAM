package presenter;

import model.DinamicObject;
import model.IModel;
import view.IView;

import java.util.ArrayList;
import java.util.List;

/**
 * Presenter: coordina modelo y vista. Es el único que habla con los dos.
 * Del modelo saca números (qué imagen usa el objeto, dónde está y con qué ángulo)
 * y se los pasa a la vista como DinamicObjectDTO; la vista es quien tiene las imágenes y pinta.
 */
public class Presenter implements IPresenter{
    // Estado inicial del objeto
    private static final double VX = 0;        // velocidad inicial en x, en píxeles por segundo
    private static final double VY = 0;        // velocidad inicial en y, en píxeles por segundo
    private static final double ANGULO = 90;   // ángulo inicial en grados (0 = derecha, 90 = abajo)
    private static final double THRUST = 200;   // empuje del motor mientras se pulsa ↑, en píxeles por segundo al cuadrado

    private static final int SIZE = 50;        // tamaño de la nave en pantalla: lado del cuadrado, en píxeles

    // Giro: grados por segundo a los que gira el objeto (positivo = derecha, negativo = izquierda)
    private static final double GIRO = 180;

    private final IModel model;
    private final IView view;

    /** Recibe modelo y vista ya creados (los crea Main): no los crea él. */
    public Presenter(IModel model, IView view) {
        this.model = model;
        this.view = view;
    }

    /** Arranque del programa: conecta la vista, crea la nave y pone todo en marcha. */
    @Override
    public void start(){
        // 1. La vista necesita al presenter para pedirle qué pintar y para avisarle de los botones
        view.setPresenter(this);

        // Objeto: también antes de mostrar la vista, porque su hilo ya lo pide
        model.crearDinamicObject(VX, VY, ANGULO, SIZE);

        // Naves que vuelan solas: id de imagen, x, y, velocidad x, velocidad y
        model.crearAnimacion("Nave 1",777,255,80,90);
        model.crearAnimacion("Nave 2",897,345,14,25);
        model.crearAnimacion("Nave 3",493,347,26,67);

        // 2. Mostrar la ventana y poner la nave en marcha.
        //    Va después de crearla: el hilo de la vista ya la pide.
        view.start();
        play();
    }

    /** Id de la imagen y posición actuales del objeto, para que la vista la pinte. */
    @Override
    public DinamicObjectDTO getDinamicObject() {
        DinamicObject a = model.getDinamicObject();
        return new DinamicObjectDTO(a.getIdImagen(), (int) a.getX(), (int) a.getY(), a.getAngle(), a.getSize());
    }


    /** Botón Iniciar: arranca (o reanuda) la nave del jugador y las demás. */
    @Override
    public void play() {
        model.getDinamicObject().start();
        for (DinamicObject d: model.getAnimaciones()){
            d.start();
        }
    }

    /** Botón Parar: detiene el movimiento (el objeto se queda donde está). */
    @Override
    public void stop() {
        model.getDinamicObject().stop();
        for (DinamicObject d: model.getAnimaciones()){
            d.stop();
        }
    }

    /** Gira a la izquierda: velocidad angular negativa. */
    @Override
    public void girarIzquierda() {
        model.getDinamicObject().girar(-GIRO);
    }

    /** Gira a la derecha: velocidad angular positiva. */
    @Override
    public void girarDerecha() {
        model.getDinamicObject().girar(GIRO);
    }

    /** Deja de girar: velocidad angular 0. */
    @Override
    public void dejarGirar() {
        model.getDinamicObject().girar(0);
    }

    /** Enciende el motor con el empuje THRUST. */
    @Override
    public void encenderMotor() {
        model.getDinamicObject().empujar(THRUST);
    }

    /** Apaga el motor: empuje 0. La velocidad que ya tiene el objeto se mantiene. */
    @Override
    public void apagarMotor() {
        model.getDinamicObject().empujar(0);
    }

    /** Un DTO por cada nave que vuela sola, con su imagen y posición actuales. */
    @Override
    public List<DinamicObjectDTO> getAnimaciones() {
        List<DinamicObjectDTO> dtos = new ArrayList<>();
        for (DinamicObject d: model.getAnimaciones()){
            dtos.add(new DinamicObjectDTO(d.getIdImagen(),(int) d.getX(),(int) d.getY(),d.getAngle(),d.getSize()));
        }
        return dtos;
    }
}
