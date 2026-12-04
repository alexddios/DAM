public class Registro {
    private int producidas;
    private int consumidas;

    public synchronized void apuntarProducida() {
        producidas++;
    }

    public synchronized void apuntarConsumida() {
        consumidas++;
    }

    public synchronized int getProducidas() {
        return producidas;
    }

    public synchronized int getConsumidas() {
        return consumidas;
    }
}
