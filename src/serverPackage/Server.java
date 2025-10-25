package serverPackage;

import java.io.*;

import java.net.*;
import java.util.concurrent.atomic.AtomicInteger;
public class Server {
    private static AtomicInteger compteurClients = new AtomicInteger(0);

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(1234)) {
            System.out.println("Serveur multi-thread démarré...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                int clientNumero = compteurClients.incrementAndGet();
                System.out.println("Client #" + clientNumero + " connecté depuis " +
                        clientSocket.getRemoteSocketAddress());

                new Thread(new Client(clientSocket, clientNumero)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
