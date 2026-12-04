public class Almacen implements IAlmacen {
    private  int ruedas;
    private  int chasis;
    private int stockRuedas;
    private int stockChasis;
    private int coches;

    public Almacen(int maxRuedas, int maxChasis) {
        this.ruedas=maxRuedas;
        this.chasis=maxChasis;
        this.stockRuedas = 0;
        this.stockChasis = 0;
        this.coches=0;
    }

    @Override
    public synchronized void poner(Pieza pieza) throws InterruptedException {
            while ((Pieza.RUEDA == pieza && stockRuedas >= ruedas) || Pieza.CHASIS == pieza && stockChasis>=chasis){
                wait();
            }
            if (pieza == Pieza.RUEDA){
                stockRuedas++;
            }
            if (pieza == Pieza.CHASIS){
                stockChasis++;
            }
        notifyAll();
    }

    @Override
    public synchronized void montarCoche() throws InterruptedException {
        while (stockRuedas<4 || stockChasis<1){
            wait();
        }
        stockRuedas-=4;
        stockChasis-=1;
        coches++;
        notifyAll();
    }

    @Override
    public synchronized int getStock(Pieza pieza) {
        if (pieza==Pieza.RUEDA){
            return stockRuedas;
        }
        if (pieza == Pieza.CHASIS) {
            return stockChasis;
        }
        return 0;
    }

    @Override
    public synchronized int getCoches() {
        return coches;
    }
}
