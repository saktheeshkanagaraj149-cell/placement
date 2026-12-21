import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine().toLowerCase();
        boolean[] found = new boolean[26];
        int letterCount = 0;

        for (char ch : input.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                int index = ch - 'a';
                if (!found[index]) {
                    found[index] = true;
                    letterCount++;
                }
            }
        }

        if (letterCount == 26) {
            System.out.println("Pangram");
        } else {
            System.out.println("Not a pangram");
        }
    }
}