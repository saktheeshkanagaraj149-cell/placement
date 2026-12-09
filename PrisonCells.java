import java.util.Scanner;

public class PrisonCells {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int count = 0;
        for (long i = 1; i * i <= n; i++) {
            if (i > 1) {
                System.out.print(" ");
            }
            System.out.print(i * i);
            count++;
        }

        System.out.println();
        System.out.println("Count: " + count);
        sc.close();
    }
}