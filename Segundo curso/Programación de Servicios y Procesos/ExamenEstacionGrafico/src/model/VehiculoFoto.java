package model;

/** Datos de un vehículo en un instante. El tipo es un id que la vista busca en su Catalogo. */
public record VehiculoFoto(int id, String tipo, int pedida, int cargada) {
}
