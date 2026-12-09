import java.util.Scanner;

public class NestedIfDivision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (sc.hasNextInt()) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            // Constraint: The second number must not be zero
            if (b != 0 && a % b == 0) {
                System.out.println("Divisible");
                
                int quotient = a / b;
                System.out.println("Quotient: " + quotient);
                
                if (quotient % 2 == 0) {
                    System.out.println("Even Quotient");
                } else {
                    System.out.println("Odd Quotient");
                }
            } else {
                System.out.println("Not Divisible");
            }
        }

        sc.close();
    }
}