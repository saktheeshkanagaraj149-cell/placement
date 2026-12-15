import java.util.Scanner;

public class SecretLockerVerification {

    public static int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    public static int digitProduct(int n) {
        int product = 1;
        while (n > 0) {
            product *= n % 10;
            n /= 10;
        }
        return product;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (sc.hasNextInt()) {
            int n = sc.nextInt();

            if (digitSum(n) == digitProduct(n)) {
                System.out.println("Accepted");
            } else {
                System.out.println("Rejected");
            }
        }

        sc.close();
    }
}