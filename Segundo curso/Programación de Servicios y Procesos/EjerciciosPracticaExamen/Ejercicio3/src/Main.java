//TIP Para <b>ejecutar</b> el código, presione <shortcut actionId="Run"/> o
// haga clic en el icono <icon src="AllIcons.Actions.Execute"/> del margen.
void main() {
    Contador contador = new Contador();

    Thread[] hilos = new Thread[10];
    for (int i = 0; i < hilos.length; i++) {
        hilos[i] = new Thread(new Sumador(contador));
    }
    for (Thread t:hilos){
        t.start();
    }
    for (Thread t:hilos){
        try {
            t.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
    System.out.println(contador.getValor());
}
