void main() throws InterruptedException {
    Impresora impresora = new Impresora();
    Thread[] hilos = new Thread[20];

    for (int i = 0; i < hilos.length; i++) {
        if (i % 2 == 0) {
            hilos[i] = new Thread(new HiloNumeros(impresora, i / 2 + 1));
        } else {
            hilos[i] = new Thread(new HiloLetras(impresora, (char) ('A' + i / 2)));
        }
        hilos[i].start();
    }
    for (Thread h : hilos) {
        h.join();
    }
}