public class Consumidor implements Runnable {
    private final IBuffer buffer;
    private final Acumulador total;
    private final int sacar;

    public Consumidor(IBuffer buffer, Acumulador total, int sacar) {
        this.buffer=buffer;
        this.total=total;
        this.sacar=sacar;
    }


}
