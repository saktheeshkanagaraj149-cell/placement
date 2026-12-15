import java.util.Scanner;

public class PalindromeNumber {

    // Recursive method to reverse a number
    static int reverse(int n, int rev) {
        if (n == 0) {
            return rev;                     // base case: all digits used
        }
        int lastDigit = n % 10;
        return reverse(n / 10, rev * 10 + lastDigit);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int reversed = reverse(number, 0);

        if (number == reversed) {
            System.out.println(number + " is a Palindrome number");
        } else {
            System.out.println(number + " is NOT a Palindrome number");
        }

        sc.close();
    }
}