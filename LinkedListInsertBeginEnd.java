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
               if (sc.hasNextInt()) {
            int d = sc.nextInt();
            head = insertEnd(head, d);
        }
        display(head);
        System.out.println();
        sc.close();
    }
    public static Node insertEnd(Node head, int d) {
     Node nn = new Node(d);
        if (head == null) {
            head = nn;
            return head;
    }
    Node temp=head;
    while(temp.next!=null)
    temp=temp.next;
    temp.next=nn;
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
