import java.util.Scanner;

public class ArmstrongNumber {

    // Recursion 1: count the digits in a number
    static int countDigits(int n) {
        if (n < 10) {
            return 1;                       // base case: one digit left
        }
        return 1 + countDigits(n / 10);
    }

    // Recursion 2: calculate base raised to the power exp
    static int power(int base, int exp) {
        if (exp == 0) {
            return 1;                       // base case: anything^0 = 1
        }
        return base * power(base, exp - 1);
    }

    // Recursion 3: sum of (each digit ^ digits)
    static int armstrongSum(int n, int digits) {
        if (n == 0) {
            return 0;                       // base case: no digits left
        }
        int lastDigit = n % 10;
        return power(lastDigit, digits) + armstrongSum(n / 10, digits);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int digits = countDigits(number);
        int sum = armstrongSum(number, digits);

        if (sum == number) {
            System.out.println(number + " is an Armstrong number");
        } else {
            System.out.println(number + " is NOT an Armstrong number");
        }

        sc.close();
    }
}