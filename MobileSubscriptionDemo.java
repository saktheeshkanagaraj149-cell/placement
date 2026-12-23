import java.util.Scanner;

class MobileSubscription {
    String customerName;
    int dataAllowance;
    int callingAllowance;
    MobileSubscription() {
        this("Guest", 20, 100);
    }
    MobileSubscription(String customerName) {
        this(customerName, 20, 100);
    }
    MobileSubscription(String customerName, int dataAllowance) {
        this(customerName, dataAllowance, 100);
    }
    MobileSubscription(String customerName, int dataAllowance,
                       int callingAllowance) {
        this.customerName = customerName;
        this.dataAllowance = dataAllowance;
        this.callingAllowance = callingAllowance;
    }
    double calculateSubscriptionCharge() {
        return 99 + (dataAllowance * 10)
                + (callingAllowance * 0.50);
    }
    double calculateExtraCharge(int dataUsed, int minutesUsed) {
        double extra = 0;
        if (dataUsed > dataAllowance) {
            extra += (dataUsed - dataAllowance) * 15;
        }
        if (minutesUsed > callingAllowance) {
            extra += (minutesUsed - callingAllowance);
        }
        return extra;
    }
    double calculateFinalBill(int dataUsed, int minutesUsed) {
        return calculateSubscriptionCharge()
                + calculateExtraCharge(dataUsed, minutesUsed);
    }
    void displaySubscription() {
        System.out.println(customerName);
        System.out.println(dataAllowance + " " + callingAllowance);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        MobileSubscription obj;
        if (t == 1) {
            obj = new MobileSubscription();
        }
        else if (t == 2) {
            String name = sc.next();
            obj = new MobileSubscription(name);
        }
        else if (t == 3) {
            String name = sc.next();
            int data = sc.nextInt();
            obj = new MobileSubscription(name, data);
        }
        else {
            String name = sc.next();
            int data = sc.nextInt();
            int calling = sc.nextInt();
            obj = new MobileSubscription(name, data, calling);
        }
        int dataUsed = sc.nextInt();
        int minutesUsed = sc.nextInt();
        obj.displaySubscription();
        System.out.printf("%.2f%n", obj.calculateSubscriptionCharge());
        System.out.printf("%.2f%n",
                obj.calculateExtraCharge(dataUsed, minutesUsed));
        System.out.printf("%.2f%n",
                obj.calculateFinalBill(dataUsed, minutesUsed));
        sc.close();
    }
}