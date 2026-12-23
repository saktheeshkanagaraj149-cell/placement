import java.util.Scanner;

class TravelExpense {
    double calculateExpense(int distance) {
        return distance * 12;
    }
    double calculateExpense(int distance, int days) {
        return (distance * 12) + (days * 1500);
    }
    double calculateExpense(int distance, int days, int persons) {
        return (distance * 12) + (days * 1500)
                + (days * persons * 500);
    }
    double calculateDiscount(double amount) {
        if (amount >= 10000) {
            return amount * 0.10;
        }
        return 0;
    }
    double calculateFinalAmount(double amount) {
        return amount - calculateDiscount(amount);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        TravelExpense obj = new TravelExpense();
        double amount = 0;
        if (t == 1) {
            int distance = sc.nextInt();
            amount = obj.calculateExpense(distance);
        }
        else if (t == 2) {
            int distance = sc.nextInt();
            int days = sc.nextInt();
            amount = obj.calculateExpense(distance, days);
        }
        else if (t == 3) {
            int distance = sc.nextInt();
            int days = sc.nextInt();
            int persons = sc.nextInt();
            amount = obj.calculateExpense(distance, days, persons);
        }
        double discount = obj.calculateDiscount(amount);
        double total = obj.calculateFinalAmount(amount);
        System.out.printf("%.2f%n", amount);
        System.out.printf("%.2f%n", discount);
        System.out.printf("%.2f%n", total);
        sc.close();
    }
}