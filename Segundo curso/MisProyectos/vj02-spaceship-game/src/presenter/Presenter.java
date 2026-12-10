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
    private final IModel model;
    private final IView view;
    // Hora (System.nanoTime) del último disparo. Empieza "hace 10 segundos" para que el primer disparo salga siempre.
    // Solo la usa el hilo del teclado, así que no necesita volatile.
    private long ultimoDisparo = System.nanoTime() - 1_000_000_000L * 10;
    /** Recibe modelo y vista ya creados (los crea Main): no los crea él. */
    public Presenter(IModel model, IView view) {
        this.model = model;
        this.view = view;
    }

    /** Arranque del programa: conecta la vista, crea la nave y pone todo en marcha. */
    @Override
    public void start(){
        // 1. La vista necesita al presenter para pedirle qué pintar y para avisarle de las teclas
        view.setPresenter(this);

        // Nave del jugador: también antes de mostrar la vista, porque su hilo ya la pide
        model.crearNave(Constantes.VX, Constantes.VY, Constantes.ANGULO, Constantes.SIZE);

        // Meteoritos (vuelan solos): id de imagen, x, y, velocidad x, velocidad y
        model.crearMeteorito("Nave 1",777,255,80,90);
        model.crearMeteorito("Nave 2",897,345,14,25);
        model.crearMeteorito("Nave 3",493,347,26,67);

        // 2. Mostrar la ventana y poner la nave en marcha.
        //    Va después de crearla: el hilo de la vista ya la pide.
        view.start();
        play();
    }

    /** Id de la imagen y posición actuales de la nave del jugador, para que la vista la pinte. */
    @Override
    public DinamicObjectDTO getNave() {
        DinamicObject a = model.getNave();
        return new DinamicObjectDTO(a.getIdImagen(), (int) a.getX(), (int) a.getY(), a.getAngle(), a.getSize());
    }

    /** Pone en marcha la nave del jugador y los meteoritos. Los torpedos se arrancan solos al crearse. */
    private void play() {
        model.getNave().start();
        for (DinamicObject d: model.getMeteoritos()){
            d.start();
        }
    }


    /** Gira a la izquierda: velocidad angular negativa. */
    @Override
    public void girarIzquierda() {
        model.getNave().girar(-Constantes.GIRO);
    }

    /** Gira a la derecha: velocidad angular positiva. */
    @Override
    public void girarDerecha() {
        model.getNave().girar(Constantes.GIRO);
    }

    /** Deja de girar: velocidad angular 0. */
    @Override
    public void dejarGirar() {
        model.getNave().girar(0);
    }

    /** Enciende el motor con el empuje Constantes.THRUST. */
    @Override
    public void encenderMotor() {
        model.getNave().empujar(Constantes.THRUST);
    }

    /** Apaga el motor: empuje 0. La velocidad que ya tiene el objeto se mantiene. */
    @Override
    public void apagarMotor() {
        model.getNave().empujar(0);
    }

    /** Si la nave del jugador lleva el motor encendido. */
    @Override
    public boolean motorEncendido() {
        return model.getNave().motorEncendido();
    }

    /** Un DTO por cada meteorito, con su imagen y posición actuales. */
    @Override
    public List<DinamicObjectDTO> getMeteoritos() {
        List<DinamicObjectDTO> dtos = new ArrayList<>();
        for (DinamicObject d: model.getMeteoritos()){
            dtos.add(new DinamicObjectDTO(d.getIdImagen(),(int) d.getX(),(int) d.getY(),d.getAngle(),d.getSize()));
        }
        return dtos;
    }

    /** Crea un torpedo por delante de la nave: sale hacia donde apunta, con la velocidad de la nave más la de disparo. No dispara si no ha pasado CADENCIA_DISPARO desde el anterior. */
    @Override
    public void disparar() {
        // Cadencia: si no ha pasado el tiempo mínimo desde el último disparo, no se dispara
        long ahora = System.nanoTime();
        if ((ahora - ultimoDisparo) / 1_000_000_000.0 < Constantes.CADENCIA_DISPARO) {
            return;
        }
        ultimoDisparo = ahora;
        DinamicObject nave = model.getNave();
        double angulo = nave.getAngle();
        double rad = Math.toRadians(angulo);

        double vx = Constantes.VELOCIDAD_DISPARO * Math.cos(rad) + nave.getSpeedX();
        double vy = Constantes.VELOCIDAD_DISPARO * Math.sin(rad) + nave.getSpeedY();

        double centroX = nave.getX() + Constantes.SIZE/2.0;
        double centroY = nave.getY() + Constantes.SIZE/2.0;

        double salidaX = centroX + Constantes.DISTANCIA_DISPARO * Math.cos(rad);
        double salidaY = centroY + Constantes.DISTANCIA_DISPARO * Math.sin(rad);

        double x = salidaX-Constantes.SIZE_TORPEDO/2.0;
        double y = salidaY-Constantes.SIZE_TORPEDO/2.0;

        model.crearTorpedo("Torpedo", x,y, vx,vy,angulo,Constantes.SIZE_TORPEDO,Constantes.VIDA_TORPEDO);
    }

    /** Un DTO por cada torpedo en vuelo, con su imagen y posición actuales. */
    @Override
    public List<DinamicObjectDTO> getTorpedos() {
        List<DinamicObjectDTO> dtos = new ArrayList<>();
        for (DinamicObject d: model.getTorpedos()){
            dtos.add(new DinamicObjectDTO(d.getIdImagen(),(int) d.getX(),(int) d.getY(),d.getAngle(),d.getSize()));
        }
        return dtos;
    }
}
