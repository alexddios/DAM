public class Consumidor implements Runnable {
    private final IBuffer buffer;
    private final Acumulador total;
    private final int sacar;

    public Consumidor(IBuffer buffer, Acumulador total, int sacar) {
        this.buffer=buffer;
        this.total=total;
        this.sacar=sacar;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < sacar; i++) {
                total.anadir(buffer.sacar());
            }
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
