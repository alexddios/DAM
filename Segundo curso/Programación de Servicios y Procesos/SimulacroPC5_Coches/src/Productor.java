public class Productor implements Runnable {
    private final IAlmacen almacen;
    private Pieza pieza;
    private final int cantidad;
    public Productor(IAlmacen almacen, Pieza pieza, int cantidad) {
        this.almacen=almacen;
        this.pieza=pieza;
        this.cantidad=cantidad;
    }


    @Override
    public void run() {
        try {
            for (int i = 0; i < cantidad; i++) {
                almacen.poner(pieza);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
