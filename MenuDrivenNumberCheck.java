import java.util.Scanner;

public class MenuDrivenNumberCheck {
    static int rev(int n) {
        int r = 0;
        while (n != 0) {
            r = r * 10 + (n % 10);
            n /= 10;
        }
        return r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Adam Number");
        System.out.println("2. Happy Number");
        System.out.println("3. Reverse Number");
        System.out.print("Enter your choice (1-3): ");
        int choice = sc.nextInt();

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        switch (choice) {
            case 1: 
                int sq = num * num;
                int revNum = rev(num);
                int revSq = revNum * revNum;
                int revOfRevSq = rev(revSq);
                if (sq == revOfRevSq) {
                    System.out.println(num + " is an Adam Number");
                } else {
                    System.out.println(num + " is NOT an Adam Number");
                }
                break;

            case 2:
                int temp2 = num;
                while (temp2 != 1 && temp2 != 4) {
                    int sum = 0;
                    while (temp2 > 0) {
                        int d = temp2 % 10;
                        sum += d * d;
                        temp2 /= 10;
                    }
                    temp2 = sum;
                }
                if (temp2 == 1) {
                    System.out.println(num + " is a Happy Number");
                } else {
                    System.out.println(num + " is NOT a Happy Number");
                }
                break;

            case 3:
                int temp3 = num, reversed = rev(num);
                System.out.println("Reversed Number: " + reversed);
                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}