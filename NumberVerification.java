import java.util.*;

public class NumberVerification {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int a1 = a;
        int b = a * a;

        int d = 1;
        while (a > 0) {
            d = d * 10;
            a = a / 10;
        }

        int c = b % d;
        int e = b / d;
        int sum = c + e;

        if (sum == a1)
            System.out.println("Verified");
        else
            System.out.println("Not Verified");
    }
}