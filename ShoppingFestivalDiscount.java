import java.util.Scanner;

public class ShoppingFestivalDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
        int discount = 0;

        if (amount < 1000) {
            discount = 0;
        } else if (amount <= 4999) {
            discount = (amount * 10) / 100;
        } else if (amount <= 9999) {
            discount = (amount * 20) / 100;
        } else {
            discount = (amount * 30) / 100;
        }

        int finalAmount = amount - discount;

        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);

        sc.close();
    }
}