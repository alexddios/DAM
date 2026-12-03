public class Aparcamiento {
    private final int plazas = 3;
    private int ocupadas = 0;

    public synchronized void entrar(int idCoche) throws InterruptedException {
        while (ocupadas >= plazas){
            wait();
        }
        ocupadas++;
        System.out.printf("El coche %d ha entrado, hay ocupadas: %d%n",idCoche,ocupadas);
    }
    public synchronized void salir(int idCoche){
        ocupadas--;
        System.out.printf("El coche %d ha salido, hay ocupadas: %d%n",idCoche,ocupadas);
        notifyAll();
    }
}
