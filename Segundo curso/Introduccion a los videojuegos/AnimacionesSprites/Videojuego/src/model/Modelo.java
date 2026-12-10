package model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Modelo: guarda los objetos del juego y su estado (posición, velocidad, ángulo, tamaño).
 * No carga ni guarda imágenes: de cada objeto solo sabe el id de la suya.
 */
public class Modelo implements IModel{
    private Nave nave;      // la nave del jugador
    private List<DinamicObject> meteoritos = new ArrayList<>();   // los objetos que vuelan solos
    // Los torpedos en vuelo. Se añaden desde el hilo del teclado mientras el hilo de repintado
    // recorre la lista, por eso es CopyOnWriteArrayList: un ArrayList lanzaría ConcurrentModificationException.
    private List<DinamicObject> torpedos = new CopyOnWriteArrayList<>();

    private final int anchoMundo;
    private final int altoMundo;

    public Modelo(int anchoMundo,int altoMundo){
        this.anchoMundo = anchoMundo;
        this.altoMundo = altoMundo;
    }
    /** Crea el objeto arriba a la izquierda (0, 0), con su velocidad, su ángulo (grados) y su tamaño (píxeles). Empieza sin empuje y sin girar. */
    @Override
    public void crearNave(double vx, double vy, double angle, int size){
        nave = new Nave("Nave", 0, 0, vx, vy, angle, size,anchoMundo,altoMundo);
    }

    @Override
    public Nave getNave(){
        return nave;
    }

    @Override
    public void crearMeteorito(String id, double x, double y, double vx, double vy) {
        DinamicObject meteorito = new Meteorito(id,x,y,vx,vy,90,50,anchoMundo,altoMundo);
        meteoritos.add(meteorito);
    }

    @Override
    public List<DinamicObject> getMeteoritos() {
        return meteoritos;
    }

    /** Crea el torpedo con los datos que le da el Presenter y lo añade a la lista. */
    @Override
    public void crearTorpedo(String id,double x,double y, double vx, double vy, double angle,int size,double vida){
        DinamicObject torpedo = new Torpedo(id,x,y,vx,vy,angle,size,anchoMundo,altoMundo,vida);
        // Primero start() y luego add(): así, al entrar en la lista ya está vivo y getTorpedos() no lo quita por error.
        torpedo.start();
        torpedos.add(torpedo);
    }

    /** Los torpedos en vuelo. Antes de devolver la lista quita los que ya han muerto (se les acabó la vida). */
    @Override
    public List<DinamicObject> getTorpedos() {
        // En una CopyOnWriteArrayList se puede quitar mientras se recorre: el for trabaja sobre una copia
        for (DinamicObject t: torpedos){
            if (!t.estaVivo()){
                torpedos.remove(t);
            }
        }
        return torpedos;
    }
}
