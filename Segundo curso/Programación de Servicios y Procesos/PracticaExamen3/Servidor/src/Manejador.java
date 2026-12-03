import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Manejador implements Runnable{
    private final Socket socket;
    private final String CONTRA = "1007";

    public Manejador(Socket socket){
        this.socket=socket;
    }

    @Override
    public void run() {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);

            String contra = in.readLine();

            if (contra==null || !contra.equals(CONTRA)){
                out.println("Contraseña incorrecta");
            }else{
                out.println("Contraseña correcta");
                out.println("Escribe 'bye' para irte");
                String mensaje = in.readLine();
                while (mensaje != null && !mensaje.equals("bye")){
                    out.println("Escribe 'bye' para irte");
                    mensaje = in.readLine();
                }
            }
            socket.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }
}
