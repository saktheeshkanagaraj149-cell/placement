import java.util.Scanner;

public class MonthlySavingsChallenge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int initialAmt = sc.nextInt(), inc = sc.nextInt(), days = sc.nextInt();
        int tot = 0, i = 0;

        while (i < days) {
            tot = tot + initialAmt;
            initialAmt = initialAmt + inc;
            i++;
        }

        System.out.println("Total Savings: " + tot);
        System.out.println("Last Day Savings: " + (initialAmt - inc));
        sc.close();
    }
}