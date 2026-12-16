import java.util.Scanner;
public class SecondMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        int secondMax = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] == Integer.MIN_VALUE) {
                continue;   
            }
            if (arr[i] > secondMax) {
                secondMax = arr[i];
            }
        }
        System.out.println(secondMax == Integer.MIN_VALUE ? -1 : secondMax);
    }
}