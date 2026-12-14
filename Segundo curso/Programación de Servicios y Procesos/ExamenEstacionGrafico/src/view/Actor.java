package view;

import java.util.ArrayDeque;
import java.util.Deque;

/** Un vehículo tal como se ve en pantalla: se mueve poco a poco hacia donde le toca. */
class Actor {
    static final int COLA = 0;
    static final int ENTRANDO = 1;
    static final int APARCADO = 2;
    static final int SALIENDO = 3;

    final int id;
    final String tipo;

    // vista aérea
    double x = -90;
    double y = Escena.CARRIL_COLA;
    final Deque<double[]> ruta = new ArrayDeque<>();
    boolean vertical;
    int destino = -100;   // hueco de la cola al que va

    // vista de la estación
    int plaza = -1;
    double entrada;       // 0 = fuera, 1 = aparcado
    int fase = COLA;
    boolean terminado;    // el modelo ya le ha dado salida
    int turnoSalida;

    int cargada;

    Actor(int id, String tipo) {
        this.id = id;
        this.tipo = tipo;
    }

    void ir(double[]... puntos) {
        ruta.clear();
        for (double[] p : puntos) {
            ruta.add(p);
        }
    }
}
