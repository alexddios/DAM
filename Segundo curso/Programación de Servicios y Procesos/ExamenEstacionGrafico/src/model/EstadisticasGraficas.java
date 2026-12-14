package model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * La Estacion avisa de todo lo que pasa a Estadisticas. Esta subclase imprime lo mismo
 * (super) y además apunta el estado, así las clases del examen no cambian.
 */
public class EstadisticasGraficas extends Estadisticas {
    private final Map<Integer, Integer> pedidas = new LinkedHashMap<>();
    private final Map<Integer, Integer> cargadas = new LinkedHashMap<>();
    private final List<Integer> cola = new ArrayList<>();
    private final List<Integer> fuera = new ArrayList<>();
    private final int[] plazas = new int[4];   // 0 = libre
    private int energia = 100;
    private int suministrada;
    private int reabastecimientos;
    private long inicioReabastecimiento;
    private long ultimaCarga;
    private boolean reabasteciendo;
    private boolean cerrada;
    private boolean terminada;

    @Override
    public synchronized void llegada(int id, int cantidad) {
        super.llegada(id, cantidad);
        pedidas.put(id, cantidad);
        cargadas.put(id, 0);
        cola.add(id);
    }

    @Override
    public synchronized void plazaOcupada(int id) {
        super.plazaOcupada(id);
        cola.remove(Integer.valueOf(id));
        for (int i = 0; i < plazas.length; i++) {
            if (plazas[i] == 0) {
                plazas[i] = id;
                return;
            }
        }
    }

    @Override
    public synchronized void consumo(int id, int restante) {
        super.consumo(id, restante);
        cargadas.put(id, cargadas.get(id) + 1);
        energia = restante;
        suministrada++;
    }

    @Override
    public synchronized void finVehiculo(int id) {
        super.finVehiculo(id);
        for (int i = 0; i < plazas.length; i++) {
            if (plazas[i] == id) {
                plazas[i] = 0;
            }
        }
        fuera.add(id);
    }

    @Override
    public synchronized void inicioReabastecimiento() {
        super.inicioReabastecimiento();
        reabasteciendo = true;
        inicioReabastecimiento = System.currentTimeMillis();
    }

    @Override
    public synchronized void finReabastecimiento(boolean incorporada, int restante) {
        super.finReabastecimiento(incorporada, restante);
        reabasteciendo = false;
        energia = restante;
        if (incorporada) {
            reabastecimientos++;
            ultimaCarga = System.currentTimeMillis();
        }
    }

    @Override
    public synchronized void cierre() {
        super.cierre();
        cerrada = true;
    }

    @Override
    public synchronized void mostrar(int restante) {
        super.mostrar(restante);
        terminada = true;
    }

    public synchronized Foto foto() {
        VehiculoFoto[] enPlaza = new VehiculoFoto[plazas.length];
        for (int i = 0; i < plazas.length; i++) {
            if (plazas[i] != 0) {
                enPlaza[i] = vehiculo(plazas[i]);
            }
        }
        return new Foto(enPlaza, lista(cola), lista(fuera), energia, reabasteciendo,
                inicioReabastecimiento, ultimaCarga, suministrada, reabastecimientos,
                cerrada, terminada, !terminada);
    }

    private List<VehiculoFoto> lista(List<Integer> ids) {
        List<VehiculoFoto> res = new ArrayList<>();
        for (int id : ids) {
            res.add(vehiculo(id));
        }
        return res;
    }

    private VehiculoFoto vehiculo(int id) {
        return new VehiculoFoto(id, tipo(id), pedidas.get(id), cargadas.get(id));
    }

    // Como en la figura 2: un batmóvil y una moto, con las mismas reglas que los demás.
    private String tipo(int id) {
        if (id == 7) {
            return "batmovil";
        }
        if (id == 13) {
            return "moto93";
        }
        String[] coches = {"blanco", "azul", "rojo", "gris"};
        return coches[id % coches.length];
    }
}
