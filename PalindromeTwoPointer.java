import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        int left = 0;
        int right = s1.length() - 1;
        boolean isPalindrome = true;

        while (left < right) {
            if (s1.charAt(left) != s1.charAt(right)) {
            isPalindrome = false;
            break;
            }
            left++;
            right--;
        }
        if (isPalindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

        sc.close();
    }
}