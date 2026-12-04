public interface IAlmacen {
    /** Añade una unidad. Si está lleno, espera. */
    void poner() throws InterruptedException;

    /** Retira una unidad. Si está vacío, espera. */
    void sacar() throws InterruptedException;

    int getStock();
}
