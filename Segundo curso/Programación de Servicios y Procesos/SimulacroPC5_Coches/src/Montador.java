public class Montador implements Runnable {
    private final IAlmacen almacen;
    private final int cantidad;

    public Montador(IAlmacen almacen, int cantidad) {
        this.almacen=almacen;
        this.cantidad=cantidad;
    }


    @Override
    public void run() {
        try {
            for (int i = 0; i < cantidad; i++) {
                almacen.montarCoche();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
