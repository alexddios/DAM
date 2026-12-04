public class Productor implements Runnable {
    private final IAlmacen almacen;
    private final Registro registro;

    public Productor(IAlmacen almacen, Registro registro) {
        this.almacen=almacen;
        this.registro=registro;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()){
                Thread.sleep(5);
                almacen.poner();
                registro.apuntarProducida();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
