import java.util.*;

class Node {
    int data;
    Node next;

    public Node(int d) {
        data = d;
        next = null;
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node head = null;

        for (int i = 0; i < 5; i++) {
            int d = sc.nextInt();
            head = insertBegin(head, d);
        }

        display(head);
        sc.close();
    }

    public static Node insertBegin(Node head, int d) {
        Node nn = new Node(d);
        if (head == null) {
            head = nn;
            return head;
        }
        nn.next = head;
        head = nn;
        return head;
    }

    public static void display(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null) {
                System.out.print("->");
            }
            temp = temp.next;
        }
    }
}
