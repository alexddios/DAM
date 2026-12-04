public class Consumidor implements Runnable {
    private final IAlmacen almacen;
    private final Registro registro;

    public Consumidor(IAlmacen almacen, Registro registro) {
        this.almacen=almacen;
        this.registro=registro;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()){
                Thread.sleep(10);
                almacen.sacar();
                registro.apuntarConsumida();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
