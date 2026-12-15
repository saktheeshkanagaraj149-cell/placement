import java.util.Scanner;

public class Main {

    static void process(int n, int sum, int prod) {
        if (n == 0) {
            if (sum == prod)
                System.out.println("Accepted");
            else
                System.out.println("Rejected");
            return;
        }
        int digit = n % 10;
        process(n / 10, sum + digit, prod * digit);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum = 0;
        int prod = 1;
        process(num, sum, prod);
    }
}