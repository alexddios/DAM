public class Almacen implements IAlmacen {
    private final int cantidad;
    private int stock;

    public Almacen(int cantidad) {
        this.cantidad=cantidad;
        this.stock=0;
    }

    @Override
    public synchronized void poner() throws InterruptedException {
            while (stock>=cantidad){
                wait();
            }
            stock++;
            notifyAll();
    }

    @Override
    public synchronized void sacar() throws InterruptedException {
            while (stock<=0){
                wait();
            }
            stock--;
            notifyAll();
    }

    @Override
    public int getStock() {
        return stock;
    }
}
