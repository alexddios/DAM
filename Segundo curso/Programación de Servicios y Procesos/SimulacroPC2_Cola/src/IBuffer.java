public interface IBuffer {
    /** Mete un número al final. Si está lleno, espera. */
    void poner(int valor) throws InterruptedException;

    /** Saca y devuelve el número más antiguo. Si está vacío, espera. */
    int sacar() throws InterruptedException;

    int getTamano();
}
