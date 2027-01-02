import java.util.Scanner;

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
        int choice = sc.nextInt();
        switch (choice) {
            case 0:
                break;
            case 1:
                int endVal = sc.nextInt();
                head = insertEnd(head, endVal);
                break;
            case 2:
                int p = sc.nextInt();
                int d = sc.nextInt();
                head = insertMid(head, d, p);
                break;
            case 3:
                int val1 = sc.nextInt();
                head = insertEnd(head, val1);
                int pos = sc.nextInt();
                int val2 = sc.nextInt();
                head = insertMid(head, val2, pos);
                break;
        }
        display(head);
        System.out.println();
        sc.close();
    }
    public static int getSize(Node head) {
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }
    public static Node insertMid(Node head, int d, int p) {
        int size = getSize(head);
        if (p < 1 || p > size + 1) {
            System.out.println("Position not possible");
            return head;
        }
        if (p == 1) {
            return insertBegin(head, d);
        }
        if (p == size + 1) {
            return insertEnd(head, d);
        }
        Node nn = new Node(d);
        Node temp = head;
        for (int i = 1; i < p - 1; i++) {
            temp = temp.next;
        }
        nn.next = temp.next;
        temp.next = nn;
        return head;
    }
    public static Node insertEnd(Node head, int d) {
        Node nn = new Node(d);
        if (head == null) {
            return nn;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = nn;
        return head;
    }
    public static Node insertBegin(Node head, int d) {
        Node nn = new Node(d);
        nn.next = head;
        return nn;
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
