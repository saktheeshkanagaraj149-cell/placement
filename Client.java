import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 1234);
        System.out.println("Connected to server. Type 'exit' to end chat.");

        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Client (type message): ");
            String clientMsg = sc.nextLine();
            out.writeUTF(clientMsg);
            out.flush();
            if (clientMsg.equalsIgnoreCase("exit")) {
                break;
            }

            String serverMsg = in.readUTF();
            System.out.println("Server: " + serverMsg);
            if (serverMsg.equalsIgnoreCase("exit")) {
                break;
            }
        }

        System.out.println("Chat ended.");
        socket.close();
        sc.close();
    }
}
