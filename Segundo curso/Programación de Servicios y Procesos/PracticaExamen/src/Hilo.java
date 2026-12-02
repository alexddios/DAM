public class Hilo implements Runnable {

    private final int numero;
    private long inicio;
    private long fin;

    public Hilo(int numero) {
        this.numero = numero;
    }

    @Override
    public void run() {
        inicio = System.nanoTime();
        for (int i = 0; i < 10000; i++) {
            System.out.println(Math.sqrt(numero));
        }
        fin = System.nanoTime();
    }
    public double resDuracion(){
        return (fin - inicio) / 1_000_000.0;
    }
}