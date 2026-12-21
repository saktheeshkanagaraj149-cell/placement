import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get input from the user
        System.out.print("Enter first word: ");
        String word1 = scanner.next().toLowerCase();

        System.out.print("Enter second word: ");
        String word2 = scanner.next().toLowerCase();

        // Check if lengths are different
        if (word1.length() != word2.length()) {
            System.out.println("Not anagrams.");
        } else {
            int[] count = new int[26]; // Frequency array for 'a' to 'z'

            // Count characters: add for word1, subtract for word2
            for (int i = 0; i < word1.length(); i++) {
                count[word1.charAt(i) - 'a']++;
                count[word2.charAt(i) - 'a']--;
            }

            // Check if all counts are zero
            boolean isAnagram = true;
            for (int c : count) {
                if (c != 0) {
                    isAnagram = false;
                    break;
                }
            }

            if (isAnagram) {
                System.out.println("Anagrams!");
            } else {
                System.out.println("Not anagrams.");
            }
        }

        scanner.close();
    }
}