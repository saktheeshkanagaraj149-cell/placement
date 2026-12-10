import java.util.Scanner;

public class MysteriousExhibitionCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int transformations = 0;

        while (n >= 10) {
            int sum = 0;
            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }
            n = sum;
            transformations++;
        }

        System.out.println("Final Value: " + n);
        System.out.println("Transformations: " + transformations);
        sc.close();
    }
}