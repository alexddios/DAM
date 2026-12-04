import java.util.ArrayList;
import java.util.List;

public class Buffer implements IBuffer {
    private int capacidad;
    private final  List<Integer> lista = new ArrayList<>();

    public Buffer(int capacidad) {
        this.capacidad=capacidad;
    }

}
