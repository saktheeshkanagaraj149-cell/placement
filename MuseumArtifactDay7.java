import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int sum = 0;
       for (int i = 1; i < n; i++) {
        arr[i] = sc.nextInt();
         sum = sum + arr[i];
        }
        int formula = n * (n + 1) / 2;
        int result = formula - sum;
        System.out.println(result);
    }
}