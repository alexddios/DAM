public class Productor implements Runnable {
    private final IBuffer buffer;
    private final int desde;
    private final int hasta;
    public Productor(IBuffer buffer, int desde, int hasta) {
        this.buffer=buffer;
        this.desde=desde;
        this.hasta = hasta;
    }
    
}
