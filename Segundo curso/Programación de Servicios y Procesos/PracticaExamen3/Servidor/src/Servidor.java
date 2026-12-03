import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    private final int PORT = 1234;

    public Servidor(){
        try {
            ServerSocket socket = new ServerSocket(PORT);
            Socket cliente;
            while (true){
                System.out.println("Esperando al cliente...");
                cliente = socket.accept();
                new Thread(new Manejador(cliente)).start();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
