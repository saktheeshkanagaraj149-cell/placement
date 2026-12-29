import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Server {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(1234);
        System.out.println("Server started. Waiting for client...");

        Socket socket = server.accept();
        System.out.println("Client connected.");

        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        Scanner sc = new Scanner(System.in);

        while (true) {
            String clientMsg = in.readUTF();
            System.out.println("Client: " + clientMsg);
            if (clientMsg.equalsIgnoreCase("exit")) {
                break;
            }

            System.out.print("Server (type message): ");
            String serverMsg = sc.nextLine();
            out.writeUTF(serverMsg);
            out.flush();
            if (serverMsg.equalsIgnoreCase("exit")) {
                break;
            }
        }

        System.out.println("Chat ended.");
        socket.close();
        server.close();
        sc.close();
    }
}
