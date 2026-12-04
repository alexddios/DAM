public interface IAlmacen {
    /** Añade una pieza de ese tipo. Si no caben más de ese tipo, espera. */
    void poner(Pieza pieza) throws InterruptedException;

    /** Coge 4 ruedas y 1 chasis de golpe. Si falta algo, espera. */
    void montarCoche() throws InterruptedException;

    int getStock(Pieza pieza);

    int getCoches();
}
