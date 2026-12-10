import java.util.Scanner;

public class LockerCombination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int largest = 0;
        int smallest = 9;

        while (n > 0) {
            int digit = n % 10; 

            if (digit > largest) {
                largest = digit;
            }
            if (digit < smallest) {
                smallest = digit;
            }

            n = n / 10; 
        }

        int combination = largest - smallest;

        System.out.println("Largest Digit: " + largest);
        System.out.println("Smallest Digit: " + smallest);
        System.out.println("Combination: " + combination);

        sc.close();
    }
}