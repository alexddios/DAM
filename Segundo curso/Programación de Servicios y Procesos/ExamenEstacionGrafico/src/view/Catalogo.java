package view;

import java.util.Map;

/** Id de recurso -> archivos de imagen (en src/recursos) y tamaño con el que se dibuja. */
public class Catalogo {
    /** atras: visto en la plaza. cola: de lado. plaza: desde arriba. */
    public record Aspecto(String atras, String cola, String plaza, double escalaAtras) {
    }

    public final String estacion = "estacion.png";
    public final String aerea = "aerea.png";
    public final String deposito = "deposito.png";

    private final Map<String, Aspecto> aspectos = Map.of(
            "blanco", aspecto("blanco", 1.0),
            "azul", aspecto("azul", 1.0),
            "rojo", aspecto("rojo", 1.0),
            "gris", aspecto("gris", 1.0),
            "batmovil", aspecto("batmovil", 2.05),
            "moto93", aspecto("moto93", 2.05));

    private Aspecto aspecto(String id, double escala) {
        return new Aspecto("atras_" + id + ".png", "cola_" + id + ".png", "plaza_" + id + ".png", escala);
    }

    public Aspecto get(String id) {
        return aspectos.get(id);
    }
}
