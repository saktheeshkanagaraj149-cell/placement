import java.util.*;

public class AdamNumber {
    static int rev(int n) {
        int r = 0;
        while (n != 0) {
            r = r * 10 + (n % 10);
            n /= 10;
        }
        return r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int sq = n * n;
        int revSq = rev(n) * rev(n);

        if (sq == rev(revSq)) {
            System.out.println("Adam number");
        } else {
            System.out.println("Not an Adam number");
        }
        sc.close();
    }
}