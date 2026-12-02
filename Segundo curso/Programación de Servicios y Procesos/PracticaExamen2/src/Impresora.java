public class Impresora {

    public synchronized void imprimir(String valor) {
        for (int i = 0;i<1000; i++){
            System.out.println(valor);
        }
    }
}
