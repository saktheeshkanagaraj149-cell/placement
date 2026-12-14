import java.util.*;

public class SShapePattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int mid = (n + 1) / 2;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                // Conditions for S shape:
                // - Top row (i == 1), bottom row (i == n), middle row (i == mid)
                // - Upper part: star on right side (j == n)
                // - Lower part: star on left side (j == 1)
                if (i == 1 || i == n || i == mid || (i < mid && j == n) || (i > mid && j == 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}