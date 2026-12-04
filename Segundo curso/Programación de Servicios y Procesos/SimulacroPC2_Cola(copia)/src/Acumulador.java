public class Acumulador {
    private int suma;
    private int cuantos;

    public synchronized void anadir(int valor) {
        suma += valor;
        cuantos++;
    }

    public synchronized int getSuma() {
        return suma;
    }

    public synchronized int getCuantos() {
        return cuantos;
    }
}
