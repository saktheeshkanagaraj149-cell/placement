import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String srev = "";

        for (int i = 0; i < s1.length(); i++) {
            srev = s1.charAt(i) + srev;
        }
        System.out.println(srev);

        if (s1.equals(srev)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

        sc.close();
    }
}