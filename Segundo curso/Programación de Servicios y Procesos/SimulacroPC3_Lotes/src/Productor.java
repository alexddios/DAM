public class Productor implements Runnable {
    private final IAlmacen almacen;
    private final int lotes;
    private final int unidades;

    public Productor(IAlmacen almacen, int lotes, int unidades) {
        this.almacen = almacen;
        this.lotes=lotes;
        this.unidades=unidades;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < lotes; i++) {
                almacen.poner(unidades);
            }
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}
