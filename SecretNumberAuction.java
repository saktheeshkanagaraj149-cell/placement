import java.util.Scanner;

public class SecretNumberAuction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt(), e = sc.nextInt();
        int win = s, max = -1;

        for (int i = s; i <= e; i++) {
            int n = i, sum = 0;
            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }
            if (sum > max) {
                max = sum;
                win = i;
            }
        }

        System.out.println("Winning Ticket: " + win);
        System.out.println("Digit Total: " + max);
        sc.close();
    }
}