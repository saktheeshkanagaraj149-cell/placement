import java.util.*;

public class PrimeRange {
    static void print(int n) {
        if (n <= 1) return;
        int c = 0;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                c++;
            }
        }
        if (c == 0) {
            System.out.print(n + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();

        for (int n = start; n <= end; n++) {
            print(n);
        }
        sc.close();
    }
}