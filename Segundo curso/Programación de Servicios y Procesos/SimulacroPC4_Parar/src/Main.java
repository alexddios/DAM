public class Main {
    public static void main(String[] args) throws InterruptedException {
        IAlmacen almacen = new Almacen(5);
        Registro registro = new Registro();

        Thread[] hilos = new Thread[5];
        for (int i = 0; i < 3; i++) {
            hilos[i] = new Thread(new Productor(almacen, registro));
        }
        for (int i = 3; i < 5; i++) {
            hilos[i] = new Thread(new Consumidor(almacen, registro));
        }
        for (Thread hilo : hilos) {
            hilo.setDaemon(true);
            hilo.start();
        }

        Thread.sleep(500);
        for (Thread hilo : hilos) {
            hilo.interrupt();
        }
        int vivos = 0;
        for (Thread hilo : hilos) {
            hilo.join(1000);
            if (hilo.isAlive()) {
                vivos++;
            }
        }

        int producidas = registro.getProducidas();
        int consumidas = registro.getConsumidas();
        int stock = almacen.getStock();
        System.out.println("Producidas: " + producidas + ", consumidas: " + consumidas + ", stock: " + stock);
        System.out.println("Hilos que siguen vivos: " + vivos + " (esperado 0)");
        boolean bien = vivos == 0 && consumidas > 0 && stock >= 0 && stock <= 5
                && producidas - consumidas == stock;
        System.out.println(bien ? "CORRECTO" : "HAY ALGÚN FALLO");
    }
}
