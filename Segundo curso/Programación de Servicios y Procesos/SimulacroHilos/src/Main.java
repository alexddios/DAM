public class Main {
    public static void main(String[] args) throws InterruptedException {
        int capacidad = 5;
        IAlmacen almacen = new Almacen(capacidad);
        Registro registro = new Registro();

        Thread[] hilos = new Thread[6];
        for (int i = 0; i < 2; i++) {
            hilos[i] = new Thread(new Productor(almacen, registro, 20));
        }
        for (int i = 2; i < 6; i++) {
            hilos[i] = new Thread(new Consumidor(almacen, registro, 10));
        }
        for (Thread hilo : hilos) {
            hilo.start();
        }
        for (Thread hilo : hilos) {
            hilo.join();
        }

        System.out.println("Producidas: " + registro.getProducidas() + " (esperado 40)");
        System.out.println("Consumidas: " + registro.getConsumidas() + " (esperado 40)");
        System.out.println("Stock final: " + almacen.getStock() + " (esperado 0)");
        System.out.println("Máximo alcanzado: " + almacen.getMaximoAlcanzado() + " (como mucho " + capacidad + ")");

        boolean bien = registro.getProducidas() == 40 && registro.getConsumidas() == 40
                && almacen.getStock() == 0 && almacen.getMaximoAlcanzado() >= 1
                && almacen.getMaximoAlcanzado() <= capacidad;
        System.out.println(bien ? "CORRECTO" : "HAY ALGÚN FALLO");
    }
}
