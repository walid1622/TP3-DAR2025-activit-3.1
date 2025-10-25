package serverPackage;
import java.io.*;
import java.net.Socket;

public class Client implements Runnable {
    private Socket socket;
    private int clientNumero;

    public Client(Socket socket, int clientNumero) {
        this.socket = socket;
        this.clientNumero = clientNumero;
    }

    public void run() {
        try (DataInputStream in = new DataInputStream(socket.getInputStream());
             DataOutputStream out = new DataOutputStream(socket.getOutputStream())) {

            out.writeUTF("Bienvenue, vous êtes le client n°" + clientNumero);

            while (true) {
                int op1 = in.readInt();
                char operateur = in.readChar();
                int op2 = in.readInt();

                if (op1 == 0 && op2 == 0 && operateur == '0') {
                    System.out.println("Client #" + clientNumero + " a quitté.");
                    break;
                }

                double resultat = 0;
                boolean valide = true;

                switch (operateur) {
                    case '+': resultat = op1 + op2; break;
                    case '-': resultat = op1 - op2; break;
                    case '*': resultat = op1 * op2; break;
                    case '/':
                        if (op2 != 0) resultat = (double) op1 / op2;
                        else {
                            out.writeUTF("Erreur : division par zéro !");
                            valide = false;
                        }
                        break;
                    default:
                        out.writeUTF("Erreur : opérateur invalide !");
                        valide = false;
                }

                if (valide)
                    out.writeUTF("Résultat = " + resultat);

                System.out.println("Client #" + clientNumero + " : " + op1 + " " + operateur + " " + op2);
            }

        } catch (IOException e) {
            System.out.println("Client #" + clientNumero + " déconnecté.");
        }
    }
}
