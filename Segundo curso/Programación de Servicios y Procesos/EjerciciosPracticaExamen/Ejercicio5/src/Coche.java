public class Coche implements Runnable{
    private Aparcamiento aparcamiento;
    private int idCoche;

    public Coche(Aparcamiento aparcamiento,int idCoche){
        this.aparcamiento=aparcamiento;
        this.idCoche=idCoche;
    }

    @Override
    public void run() {
        try {
            aparcamiento.entrar(idCoche);
            Thread.sleep(500 + (int) (Math.random() * 1001));
            aparcamiento.salir(idCoche);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
