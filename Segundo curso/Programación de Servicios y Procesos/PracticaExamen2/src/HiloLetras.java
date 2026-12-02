public class HiloLetras implements Runnable {

    private final Impresora impresora;
    private final char letra;

    public HiloLetras(Impresora impresora, char letra) {
        this.impresora = impresora;
        this.letra = letra;
    }

    @Override
    public void run() {
        impresora.imprimir(String.valueOf(letra));
    }
}