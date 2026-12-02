void main() throws InterruptedException {
    Hilo[] tareas = new Hilo[10];
    Thread[] hilos = new Thread[10];

    for (int i = 0; i < hilos.length; i++) {
        tareas[i] = new Hilo(i + 1);
        hilos[i] = new Thread(tareas[i]);
        hilos[i].start();
    }
    for (Thread h : hilos) {
        h.join();
    }
    for (int i = 0; i < tareas.length; i++) {
        System.out.println("El hilo " + (i + 1) + " tardó: " + tareas[i].resDuracion() + " ms");
    }
}