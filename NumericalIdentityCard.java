import java.util.Scanner;

public class NumericalIdentityCard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int original = n;
        int digitTotal = 0;

        while (n > 0) {
            digitTotal += n % 10; // Add the last digit
            n = n / 10;           // Remove the last digit
        }

        System.out.println("Digit Total: " + digitTotal);

        if (original % digitTotal == 0) {
            System.out.println("Accepted");
        } else {
            System.out.println("Rejected");
        }

        sc.close();
    }
}