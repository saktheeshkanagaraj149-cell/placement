import java.util.Scanner;

public class LuckyNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = scanner.nextInt();
            }
            int lucky = scanner.nextInt();
            int sum = 0;
            int luckyDigit = lucky % 10;
            System.out.println("Numbers ending with " + luckyDigit);
            for (int i = 0; i < n; i++) {
                if (arr[i] % 10 == luckyDigit) {
                    System.out.print(arr[i] + " ");
                    sum += arr[i];
                }
            }
            System.out.println("\nSum = " + sum);
            sc.close();
        }
    }
}