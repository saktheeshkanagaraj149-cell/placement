import java.util.*;

class DigitalWallet {
    private int walletId;
    private String ownerName;
    private long balance;
    private static int successfulTransactions = 0;
    private static int failedTransactions = 0;
    DigitalWallet(int walletId, String ownerName, long balance) {
        this.walletId = walletId;
        this.ownerName = ownerName;
        this.balance = balance;
    }
    int getWalletId() {
        return walletId;
    }
    String getOwnerName() {
        return ownerName;
    }
    long getBalance() {
        return balance;
    }
    boolean deposit(long amount) {
        if (amount > 0) {
            balance += amount;
            successfulTransactions++;
            return true;
        }
        failedTransactions++;
        return false;
    }
    boolean withdraw(long amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            successfulTransactions++;
            return true;
        }
        failedTransactions++;
        return false;
    }
    boolean transfer(DigitalWallet receiver, long amount) {
        if (amount > 0 && balance >= amount && this != receiver) {
            this.balance -= amount;
            receiver.balance += amount;
            successfulTransactions++;
            return true;
        }
        failedTransactions++;
        return false;
    }
    void displayWallet() {
        System.out.println(walletId + " " + ownerName + " " + balance);
    }
    static void displayTransactionSummary() {
        System.out.println(successfulTransactions + " " + failedTransactions);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();
        HashMap<Integer, DigitalWallet> map = new HashMap<>();
        DigitalWallet[] wallets = new DigitalWallet[n];
        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            String name = sc.next();
            long balance = sc.nextLong();
            wallets[i] = new DigitalWallet(id, name, balance);
            map.put(id, wallets[i]);
        }
        for (int i = 0; i < q; i++) {
            char type = sc.next().charAt(0);
            boolean result = false;
            if (type == 'D') {
                int id = sc.nextInt();
                long amount = sc.nextLong();
                result = map.get(id).deposit(amount);
            }
            else if (type == 'W') {
                int id = sc.nextInt();
                long amount = sc.nextLong();
                result = map.get(id).withdraw(amount);
            }
            else if (type == 'T') {
                int source = sc.nextInt();
                int destination = sc.nextInt();
                long amount = sc.nextLong();
                result = map.get(source).transfer(
                    map.get(destination), amount);
            }
            System.out.println(result ? "Success" : "Failed");
        }
        for (int i = 0; i < n; i++) {
            wallets[i].displayWallet();
        }
        DigitalWallet.displayTransactionSummary();
    }
}
