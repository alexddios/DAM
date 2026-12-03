public class Main {
    public static void main(String[] args) throws InterruptedException {
        IBuffer buffer = new Buffer(5);
        Acumulador total = new Acumulador();

        Thread[] hilos = new Thread[6];
        hilos[0] = new Thread(new Productor(buffer, 1, 50));
        hilos[1] = new Thread(new Productor(buffer, 51, 100));
        for (int i = 2; i < 6; i++) {
            hilos[i] = new Thread(new Consumidor(buffer, total, 25));
        }
        for (Thread hilo : hilos) {
            hilo.start();
        }
        for (Thread hilo : hilos) {
            hilo.join();
        }

        System.out.println("Sacados: " + total.getCuantos() + " (esperado 100)");
        System.out.println("Suma: " + total.getSuma() + " (esperado 5050)");
        System.out.println("Quedan: " + buffer.getTamano() + " (esperado 0)");
        boolean bien = total.getCuantos() == 100 && total.getSuma() == 5050 && buffer.getTamano() == 0;
        System.out.println(bien ? "CORRECTO" : "HAY ALGÚN FALLO");
    }
}
