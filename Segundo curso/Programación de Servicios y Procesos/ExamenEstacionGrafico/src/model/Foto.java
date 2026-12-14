package model;

import java.util.List;

/** Copia del estado de la estación en un instante, para pintarlo sin tocar los hilos. */
public record Foto(VehiculoFoto[] plazas, List<VehiculoFoto> cola, List<VehiculoFoto> fuera,
                   int energia, boolean reabasteciendo, long inicioReabastecimiento,
                   long ultimaCarga, int suministrada, int reabastecimientos,
                   boolean cerrada, boolean terminada, boolean enMarcha) {
}
