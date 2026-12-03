void main() {
    final int PORT = 1234;
    final String host = "localhost";
    try {
        Socket socket = new Socket(host,PORT);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(),true);

        Scanner teclado = new Scanner(System.in);
        System.out.print("Contraseña: ");
        String texto = teclado.nextLine();

        out.println(texto);
        String respuesta = in.readLine();
        System.out.println(respuesta);

        if (respuesta.equals("Contraseña correcta")){
            respuesta = in.readLine();
            System.out.println(respuesta);
            String mensaje = teclado.nextLine();
            while (mensaje != null  && !mensaje.equals("bye")){
                out.println(mensaje);
                respuesta = in.readLine();
                System.out.println(respuesta);
                mensaje = teclado.nextLine();
            }
            out.println("bye");
        }
        socket.close();

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
