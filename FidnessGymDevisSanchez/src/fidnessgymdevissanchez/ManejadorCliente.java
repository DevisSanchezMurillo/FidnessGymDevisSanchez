package fidnessgymdevissanchez;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;

public class ManejadorCliente extends Thread {
    private Socket socket;
    private Gestor gestor;

    public ManejadorCliente(Socket socket, Gestor gestor) {
        this.socket = socket;
        this.gestor = gestor;
    }

    @Override
    public void run() {
        try (ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            while (true) {
                String comando = (String) in.readObject();
                System.out.println("Petición recibida [" + socket.getInetAddress().getHostAddress() + "]: " + comando);

                switch (comando) {
                    case "LOGIN":
                        String user = (String) in.readObject();
                        String pass = (String) in.readObject();
                        try {
                            Usuario u = gestor.autenticar(user, pass);
                            out.writeObject("OK");
                            out.writeObject(u);
                        } catch (Exception e) {
                            out.writeObject("ERROR");
                            out.writeObject(e.getMessage());
                        }
                        out.flush();
                        break;

                    case "FILTRAR":
                        String categoria = (String) in.readObject();
                        List<Ejercicio> lista = gestor.filtrarPorGrupoMuscular(categoria);
                        out.writeObject(lista);
                        out.flush();
                        break;

                    case "GUARDAR_RUTINA":
                        int idUsuario = in.readInt();
                        Rutina rutina = (Rutina) in.readObject();
                        try {
                            gestor.guardarRutina(idUsuario, rutina);
                            out.writeObject("OK");
                            out.writeObject(rutina);
                        } catch (Exception e) {
                            out.writeObject("ERROR");
                            out.writeObject("Error al guardar en BD: " + e.getMessage());
                        }
                        out.flush();
                        break;

                    case "VER_RUTINAS":
                        int idUser = in.readInt();
                        List<Rutina> rutinas = gestor.obtenerRutinasUsuario(idUser);
                        out.writeObject(rutinas);
                        out.flush();
                        break;

                    case "SALIR":
                        System.out.println("Cliente desconectado: " + socket.getInetAddress().getHostAddress());
                        return;
                }
            }
        } catch (EOFException e) {
            System.out.println("Conexión cerrada por el cliente.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error atendiendo cliente: " + e.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException ignored) {}
        }
    }
}
