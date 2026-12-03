public class Consumidor implements Runnable {
    private final IAlmacen almacen;
    private final Registro registro;
    private final int cantidad;


    public Consumidor(IAlmacen almacen, Registro registro, int cantidad) {
        this.almacen=almacen;
        this.registro=registro;
        this.cantidad=cantidad;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < cantidad; i++) {
                almacen.sacar();
                registro.apuntarConsumida();
            }
        }catch (InterruptedException e){
            System.out.println(e.getMessage());
        }
    }
}
