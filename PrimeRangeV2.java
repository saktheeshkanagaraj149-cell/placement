import java.util.*;

public class PrimeRangeV2 {
    static void print() {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();

        for (int n = start; n <= end; n++) {
            if (n <= 1) continue;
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
    }

    public static void main(String[] args) {
        print();
    }
}