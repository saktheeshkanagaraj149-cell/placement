import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int ans = 0;
       for (int i = 1; i < n - 1; i++) {
       int lMax = 0; int rMax = 0;
       for (int j = 0; j <= i; j++) {
       lMax = Math.max(lMax, arr[j]);
       }
       for (int j = i; j < n; j++) {
       rMax = Math.max(rMax, arr[j]);
       }
       int min = Math.min(lMax, rMax);
       int water = min - arr[i];
        if (water > 0) {
        ans = ans + water;
         System.out.println(water);
        }
        }
        System.out.println(ans);
        sc.close();
    }
}