public class Sumador implements Runnable{
    private Contador contador;

    public Sumador(Contador contador){
        this.contador=contador;
    }

    @Override
    public void run(){
        for (int i = 0; i < 1000; i++) {
            contador.incrementar();
        }
    }
}
