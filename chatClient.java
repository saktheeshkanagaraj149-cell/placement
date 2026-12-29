import java.net.*;
import java.io.*;

class chatClient {
    public static void main(String args[]) throws Exception {
        Socket s;
        DataInputStream dis;
        PrintStream p;
        InetAddress i = InetAddress.getLocalHost();
        String msg;
        s = new Socket(i, 1711);
        dis = new DataInputStream(s.getInputStream());
        p = new PrintStream(s.getOutputStream());
        DataInputStream uin = new DataInputStream(System.in);
        String str;
        System.out.print("Enter the message : ");
        str = uin.readLine();
        while (str != null && !(str.equalsIgnoreCase("end"))) {
            p.println(str);
            msg = dis.readLine();
            if (msg == null) {
                break;
            }
            System.out.println("Message from Server : " + msg);
            if (msg.equalsIgnoreCase("end")) {
                break; // FIX: server sent "end" -> stop client (this check was missing)
            }
            System.out.print("Enter the message : ");
            str = uin.readLine();
        }
        if (str != null && str.equalsIgnoreCase("end")) {
            p.println(str); // FIX: send "end" to server so server also stops
        }
        System.out.println("Chat ended.");
        p.close();
        dis.close();
        s.close();
    }
}
