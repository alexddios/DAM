public class Main {
    public static void main(String[] args) throws InterruptedException {
        // máximo de ruedas, máximo de chasis
        IAlmacen almacen = new Almacen(8, 2);

        Thread[] hilos = new Thread[5];
        hilos[0] = new Thread(new Productor(almacen, Pieza.RUEDA, 20));
        hilos[1] = new Thread(new Productor(almacen, Pieza.RUEDA, 20));
        hilos[2] = new Thread(new Productor(almacen, Pieza.CHASIS, 10));
        hilos[3] = new Thread(new Montador(almacen, 5));
        hilos[4] = new Thread(new Montador(almacen, 5));
        for (Thread hilo : hilos) {
            hilo.start();
        }
        for (Thread hilo : hilos) {
            hilo.join();
        }

        System.out.println("Coches: " + almacen.getCoches() + " (esperado 10)");
        System.out.println("Ruedas que sobran: " + almacen.getStock(Pieza.RUEDA) + " (esperado 0)");
        System.out.println("Chasis que sobran: " + almacen.getStock(Pieza.CHASIS) + " (esperado 0)");
        boolean bien = almacen.getCoches() == 10 && almacen.getStock(Pieza.RUEDA) == 0
                && almacen.getStock(Pieza.CHASIS) == 0;
        System.out.println(bien ? "CORRECTO" : "HAY ALGÚN FALLO");
    }
}
