import java.net.*;
import java.io.*;

class chatServer {
    public static void main(String args[]) throws Exception {
        ServerSocket ss;
        DataInputStream uin;
        DataInputStream din;
        PrintStream p;
        Socket s;
        try {
            ss = new ServerSocket(1711);
            s = ss.accept();
            din = new DataInputStream(s.getInputStream());
            uin = new DataInputStream(System.in);
            p = new PrintStream(s.getOutputStream());
            String str;
            String str1;
            while (true) {
                str = din.readLine();
                if (str == null || str.equalsIgnoreCase("end")) {
                    break; // FIX: client sent "end" (or disconnected) -> stop server
                }
                System.out.println("Message from Client : " + str);
                System.out.print("Enter the message : ");
                str1 = uin.readLine();
                if (str1 == null) {
                    break;
                }
                p.println(str1);
                if (str1.equalsIgnoreCase("end")) {
                    break; // FIX: server typed "end" -> stop after sending it
                }
            }
            System.out.println("Chat ended.");
            p.close();
            din.close();
            s.close();
            ss.close();
        } catch (IOException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}
