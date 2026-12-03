public class Almacen implements IAlmacen {
    private int capacidad;
    private int stock;
    private int maximo;

    public Almacen(int capacidad) {
        this.capacidad = capacidad;
        this.stock = 0;
    }

    @Override
    public synchronized void poner() throws InterruptedException {
        while (stock >= capacidad) {
            wait();
        }
        stock++;
        if (stock > maximo) {
            maximo = stock;
        }
        notifyAll();
    }

    @Override
    public synchronized void sacar() throws InterruptedException {
        while (stock <= 0) {
            wait();
        }
        stock--;
        notifyAll();
    }

    @Override
    public synchronized int getStock() {
        return stock;
    }

    @Override
    public synchronized int getMaximoAlcanzado() {
        return maximo;
    }
}
