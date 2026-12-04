public class Almacen implements IAlmacen {
    private final int capacidad;
    private int stock;
    private int producido;
    private int consumido;

    public Almacen(int capacidad) {
        this.capacidad = capacidad;
        this.stock = 0;
        this.producido = 0;
        this.consumido = 0;
    }

    @Override
    public synchronized void  poner(int cantidad) throws InterruptedException {
        while (stock+cantidad > capacidad){
            wait();
        }
        stock+=cantidad;
        producido+=cantidad;
        notifyAll();
    }

    @Override
    public synchronized void sacar(int cantidad) throws InterruptedException {
        while (stock-cantidad < 0){
            wait();
        }
        stock -=cantidad;
        consumido +=cantidad;
        notifyAll();
    }

    @Override
    public synchronized int getStock() {
        return stock;
    }

    @Override
    public synchronized int getTotalProducido() {
        return producido;
    }

    @Override
    public synchronized int getTotalConsumido() {
        return consumido;
    }
}
