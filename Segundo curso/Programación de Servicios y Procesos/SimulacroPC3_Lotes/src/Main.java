public class Main {
    public static void main(String[] args) throws InterruptedException {
        IAlmacen almacen = new Almacen(10);

        Thread[] hilos = new Thread[5];
        for (int i = 0; i < 2; i++) {
            // almacén, número de lotes, unidades por lote
            hilos[i] = new Thread(new Productor(almacen, 10, 3));
        }
        for (int i = 2; i < 5; i++) {
            hilos[i] = new Thread(new Consumidor(almacen, 10, 2));
        }
        for (Thread hilo : hilos) {
            hilo.start();
        }
        for (Thread hilo : hilos) {
            hilo.join();
        }

        System.out.println("Producido: " + almacen.getTotalProducido() + " (esperado 60)");
        System.out.println("Consumido: " + almacen.getTotalConsumido() + " (esperado 60)");
        System.out.println("Stock final: " + almacen.getStock() + " (esperado 0)");
        boolean bien = almacen.getTotalProducido() == 60 && almacen.getTotalConsumido() == 60
                && almacen.getStock() == 0;
        System.out.println(bien ? "CORRECTO" : "HAY ALGÚN FALLO");
    }
}
