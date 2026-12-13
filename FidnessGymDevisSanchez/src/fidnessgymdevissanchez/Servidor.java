package fidnessgymdevissanchez;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static final int PUERTO = 5000;

    public static void main(String[] args) {
        System.out.println("=== SERVIDOR FIDNESS GYM ===");
        System.out.println("Inicializando base de datos Apache Derby...");
        Gestor gestor = new Gestor();
        System.out.println("Base de datos lista.");

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("Servidor escuchando conexiones en el puerto " + PUERTO + "...");

            while (true) {
                Socket socketCliente = serverSocket.accept();
                System.out.println("Cliente conectado desde: " + socketCliente.getInetAddress().getHostAddress());
                ManejadorCliente hilo = new ManejadorCliente(socketCliente, gestor);
                hilo.start();
            }
        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
        }
    }
}