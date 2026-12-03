import java.util.ArrayList;
import java.util.List;

public class Buffer implements IBuffer {
    private int capacidad;
    private final  List<Integer> lista = new ArrayList<>();

    public Buffer(int capacidad) {
        this.capacidad=capacidad;
    }

    @Override
    public synchronized void poner(int valor) throws InterruptedException {
        while (lista.size()>=capacidad){
            wait();
        }
        lista.add(valor);
        notifyAll();
    }

    @Override
    public synchronized int sacar() throws InterruptedException {
        while (lista.size()<=0){
            wait();
        }
        int num = lista.removeFirst();
        notifyAll();
        return num;
    }

    @Override
    public synchronized int getTamano() {
        return lista.size();
    }
}
