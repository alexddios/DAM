public class HiloNumeros implements Runnable {

    private final Impresora impresora;
    private final int numero;

    public HiloNumeros(Impresora impresora, int numero) {
        this.impresora = impresora;
        this.numero = numero;
    }

    @Override
    public void run() {
        impresora.imprimir(String.valueOf(numero));
    }
}