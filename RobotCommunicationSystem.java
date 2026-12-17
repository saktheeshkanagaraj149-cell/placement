import java.util.Scanner;

public class RobotCommunicationSystem {

    public static void convertToBinary(int n) {
        if (n > 1) {
            convertToBinary(n / 2);
        }
        System.out.print(n % 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            convertToBinary(n);
            System.out.println();
        }
        scanner.close();
    }
}