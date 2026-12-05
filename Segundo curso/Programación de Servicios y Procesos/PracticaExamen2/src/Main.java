void main() throws InterruptedException {
    Impresora impresora = new Impresora();

    for (int i = 0; i < 10; i++) {
        Thread numeros = new Thread(new HiloNumeros(impresora, i + 1));
        Thread letras = new Thread(new HiloLetras(impresora, (char) ('A' + i)));

        numeros.start();
        letras.start();

        numeros.join();
        letras.join();
    }
}