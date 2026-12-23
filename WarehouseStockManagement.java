import java.util.Scanner;

class Warehouse {
    int capacity;
    int currentStock;
    int successfulDeliveries = 0;
    int rejectedDeliveries = 0;
    Warehouse(int capacity, int currentStock) {
        this.capacity = capacity;
        this.currentStock = currentStock;
    }
    boolean addStock(int quantity) {
        if (quantity <= getAvailableSpace()) {
            currentStock += quantity;
            successfulDeliveries++;
            return true;
        }
        rejectedDeliveries++;
        return false;
    }
    boolean addStock(int boxes, int productsPerBox) {
        long total = (long) boxes * productsPerBox;
        if (total <= getAvailableSpace()) {
            currentStock += (int) total;
            successfulDeliveries++;
            return true;
        }
        rejectedDeliveries++;
        return false;
    }
    boolean addStock(int[] quantities) {
        long total = 0;
        for (int i = 0; i < quantities.length; i++) {
            total += quantities[i];
        }
        if (total <= getAvailableSpace()) {
            currentStock += (int) total;
            successfulDeliveries++;
            return true;
        }
        rejectedDeliveries++;
        return false;
    }
    int getAvailableSpace() {
        return capacity - currentStock;
    }
    void displaySummary() {
        System.out.println(currentStock);
        System.out.println(getAvailableSpace());
        System.out.println(successfulDeliveries + " " + rejectedDeliveries);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int capacity = sc.nextInt();
        int stock = sc.nextInt();
        Warehouse w = new Warehouse(capacity, stock);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int type = sc.nextInt();
            boolean result = false;
            if (type == 1) {
                int quantity = sc.nextInt();
                result = w.addStock(quantity);
            }
            else if (type == 2) {
                int boxes = sc.nextInt();
                int products = sc.nextInt();
                result = w.addStock(boxes, products);
            }
            else if (type == 3) {
                int k = sc.nextInt();
                int[] quantities = new int[k];
                for (int j = 0; j < k; j++) {
                    quantities[j] = sc.nextInt();
                }
                result = w.addStock(quantities);
            }
            if (result) {
                System.out.println("Accepted");
            } else {
                System.out.println("Rejected");
            }
        }
        w.displaySummary();
    }
}