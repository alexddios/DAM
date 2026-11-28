package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Modelo: guarda los objetos del juego y su estado (posición, velocidad, ángulo, tamaño).
 * No carga ni guarda imágenes: de cada objeto solo sabe el id de la suya.
 */
public class Modelo implements IModel{
    private DinamicObject dinamicObject;      // la nave del jugador
    private List<DinamicObject> naves = new ArrayList<>();   // las naves que vuelan solas

    private final int anchoMundo;
    private final int altoMundo;

    public Modelo(int anchoMundo,int altoMundo){
        this.anchoMundo = anchoMundo;
        this.altoMundo = altoMundo;
    }
    /** Crea el objeto arriba a la izquierda (0, 0), con su velocidad, su ángulo (grados) y su tamaño (píxeles). Empieza sin empuje y sin girar. */
    @Override
    public void crearDinamicObject(double vx, double vy, double angle, int size){
        dinamicObject = new DinamicObject("Nave", 0, 0, vx, vy, angle, size,anchoMundo,altoMundo);
    }

    @Override
    public DinamicObject getDinamicObject(){
        return dinamicObject;
    }

    @Override
    public void crearAnimacion(String id, double x, double y, double vx, double vy) {
        DinamicObject nave = new DinamicObject(id,x,y,vx,vy,90,50,anchoMundo,altoMundo);
        naves.add(nave);
    }

    @Override
    public List<DinamicObject> getAnimaciones() {
        return naves;
    }
}
