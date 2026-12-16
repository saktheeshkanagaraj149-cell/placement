import java.util.Scanner;
public class KiteMaximum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        for (int i = 1; i <= k; i++) {
            int max = Integer.MIN_VALUE;
            int index = -1;
            for (int j = 0; j < n; j++) {
                if (arr[j] > max) {
                    max = arr[j];
                    index = j;
                }
            }
            if (i == k) {
                System.out.println(max);
            }
            arr[index] = Integer.MIN_VALUE;
        }
    }
}