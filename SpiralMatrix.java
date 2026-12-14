import java.util.Scanner;

public class SpiralMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < row; j++) {
                int k = Math.min(Math.min(i, j), Math.min(row - 1 - i, row - 1 - j));
                int m = row - 2 * k;
                int start = row * row - m * m + 1;
                int val;

                if (i == k) {
                    val = start + (j - k);
                } else if (j == row - 1 - k) {
                    val = start + (m - 1) + (i - k);
                } else if (i == row - 1 - k) {
                    val = start + 2 * (m - 1) + (row - 1 - k - j);
                } else {
                    val = start + 3 * (m - 1) + (row - 1 - k - i);
                }

                System.out.printf("%2d ", val);
            }
            System.out.println();
        }
        sc.close();
    }
}