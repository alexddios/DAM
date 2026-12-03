public interface IAlmacen {
    /** Añade una unidad. Si el almacén está lleno, espera. */
    void poner() throws InterruptedException;

    /** Retira una unidad. Si está vacío, espera. */
    void sacar() throws InterruptedException;

    int getStock();

    /** El stock más alto que ha llegado a haber. */
    int getMaximoAlcanzado();
}
