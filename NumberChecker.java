import java.util.Scanner;

public class NumberChecker {
    static Scanner sc = new Scanner(System.in);

    // 1. With Argument, Without Return Type (Adam Number)
    public static void checkAdam(int num) {
        int sq = num * num;
        int rev = reverseNumber(num);
        int revSq = rev * rev;

        if (sq == reverseNumber(revSq)) {
            System.out.println(num + " is an Adam Number.");
        } else {
            System.out.println(num + " is NOT an Adam Number.");
        }
    }

    // 2. With Argument, With Return Type (Reverse Number)
    public static int reverseNumber(int num) {
        int rev = 0;
        while (num > 0) {
            rev = rev * 10 + (num % 10);
            num /= 10;
        }
        return rev;
    }

    // 3. Without Argument, Without Return Type (Prime Number)
    public static void checkPrime() {
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num <= 1) {
            System.out.println(num + " is NOT a Prime Number.");
            return;
        }

        boolean isPrime = true;
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            System.out.println(num + " is a Prime Number.");
        } else {
            System.out.println(num + " is NOT a Prime Number.");
        }
    }

    // 4. Without Argument, With Return Type (Happy Number)
    public static boolean checkHappy() {
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int temp = num;

        while (temp != 1 && temp != 4) {
            int sum = 0;
            while (temp > 0) {
                int d = temp % 10;
                sum += d * d;
                temp /= 10;
            }
            temp = sum;
        }
        return temp == 1;
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n1. Adam Number");
            System.out.println("2. Reverse Number");
            System.out.println("3. Prime Number");
            System.out.println("4. Happy Number");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter a number: ");
                    int adamNum = sc.nextInt();
                    checkAdam(adamNum);
                    break;

                case 2:
                    System.out.print("Enter a number: ");
                    int revNum = sc.nextInt();
                    int result = reverseNumber(revNum);
                    System.out.println("Reversed Number: " + result);
                    break;

                case 3:
                    checkPrime();
                    break;

                case 4:
                    boolean isHappy = checkHappy();
                    if (isHappy) {
                        System.out.println("It is a Happy Number.");
                    } else {
                        System.out.println("It is NOT a Happy Number.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1 to 5.");
            }
        } while (choice != 5);

        sc.close();
    }
}