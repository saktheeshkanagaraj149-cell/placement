import java.util.Arrays;
import java.util.Scanner;

public class MountainClimbingChallenge {

    private static long[] memo;

    public static long countWays(int n) {
        if (n < 0) {
            return 0;
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        if (memo[n] != -1) {
            return memo[n];
        }
        memo[n] = countWays(n - 1) + countWays(n - 2);
        return memo[n];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            memo = new long[n + 1];
            Arrays.fill(memo, -1);
            System.out.println(countWays(n));
        }
        scanner.close();
    }
}