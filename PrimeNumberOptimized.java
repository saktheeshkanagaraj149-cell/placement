import java.util.*;

public class PrimeNumberOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int count = 0;

        System.out.print("Divisors: ");
        for (int i = 1; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                System.out.print(i + " ");
                count++;
                if (i != num / i) {
                    System.out.print((num / i) + " ");
                    count++;
                }
            }
        }

        System.out.println("\nDivisor count: " + count);

        if (count == 2) {
            System.out.println(num + " is a Prime number");
        } else {
            System.out.println(num + " is a Non-Prime number");
        }

        sc.close();
    }
}