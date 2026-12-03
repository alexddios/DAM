public interface IAlmacen {
    /** Añade de golpe esa cantidad. Si no cabe entera, espera. */
    void poner(int cantidad) throws InterruptedException;

    /** Retira de golpe esa cantidad. Si no hay suficiente, espera. */
    void sacar(int cantidad) throws InterruptedException;

    int getStock();

    int getTotalProducido();

    int getTotalConsumido();
}
