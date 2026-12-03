//TIP Para <b>ejecutar</b> el código, presione <shortcut actionId="Run"/> o
// haga clic en el icono <icon src="AllIcons.Actions.Execute"/> del margen.
void main() {
    Aparcamiento aparcamiento = new Aparcamiento();
    Thread[] hilos = new Thread[8];
    for (int i = 0; i < hilos.length;i++){
        hilos[i] = new Thread(new Coche(aparcamiento,i+1));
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
}
