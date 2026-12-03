public class Productor implements Runnable {
    private final IAlmacen almacen;
    private final Registro registro;
    private final int cantidad;

    public Productor(IAlmacen almacen, Registro registro, int cantidad) {
        this.almacen = almacen;
        this.registro = registro;
        this.cantidad = cantidad;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < cantidad; i++) {
                almacen.poner();
                registro.apuntarProducida();
            }
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}