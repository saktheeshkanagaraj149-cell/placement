import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int lucky = sc.nextInt();
        int sum = 0;
        int luckyDigit = lucky % 10;
        System.out.println(lucky + ":");
        for (int i = 0; i < n; i++) {
            int value = arr[i];
            int lastDigit = value % 10;
            while (value >= 10) {
                value /= 10;
            }
            int firstDigit = value;

            if (firstDigit == luckyDigit || lastDigit == luckyDigit) {
                System.out.print(arr[i] + " ");
                sum += arr[i];
            }
        }
        System.out.println("\n"+sum);
        sc.close();
    }
}