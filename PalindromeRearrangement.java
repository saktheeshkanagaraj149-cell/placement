import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int[] freq = new int[Character.MAX_VALUE + 1];

        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }

        int oddCount = 0;
        for (int count : freq) {
            if (count % 2 != 0) {
                oddCount++;
            }
        }

        if (oddCount > 1) {
            System.out.println("Not Possible");
            return;
        }

        StringBuilder left = new StringBuilder();
        StringBuilder right = new StringBuilder();
        StringBuilder middle = new StringBuilder();

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] % 2 != 0) {
                middle.append((char) i);
            }
            for (int j = 0; j < freq[i] / 2; j++) {
                left.append((char) i);
                right.append((char) i);
            }
        }

        right.reverse();
        System.out.println("Possible");
        System.out.println(left.toString() + middle + right);
    }
}