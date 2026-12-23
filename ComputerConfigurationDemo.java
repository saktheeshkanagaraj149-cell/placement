import java.util.Scanner;

class Computer {
    private String modelName;
    private int ram;
    private int storage;
    private int graphics;
    Computer(String modelName) {
        this(modelName, 8, 256, 0);
    }
    Computer(String modelName, int ram, int storage) {
        this(modelName, ram, storage, 0);
    }
    Computer(String modelName, int ram, int storage, int graphics) {
        this.modelName = modelName;
        this.ram = ram;
        this.storage = storage;
        this.graphics = graphics;
    }
    Computer(Computer other, String newModelName) {
        this.modelName = newModelName;
        this.ram = other.ram;
        this.storage = other.storage;
        this.graphics = other.graphics;
    }
    void upgradeRAM(int additionalRAM) {
        ram += additionalRAM;
    }
    void upgradeStorage(int additionalStorage) {
        storage += additionalStorage;
    }
    void upgradeGraphics(int additionalGraphics) {
        graphics += additionalGraphics;
    }
    long calculateCost() {
        return 10000L + (ram * 500L)
                + (storage * 20L)
                + (graphics * 2000L);
    }
    void displayConfiguration() {
        System.out.println(modelName + " "
                + ram + " "
                + storage + " "
                + graphics + " "
                + calculateCost());
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        Computer original;
        if (t == 1) {
            String name = sc.next();
            original = new Computer(name);
        }
        else if (t == 2) {
            String name = sc.next();
            int ram = sc.nextInt();
            int storage = sc.nextInt();
            original = new Computer(name, ram, storage);
        }
        else {
            String name = sc.next();
            int ram = sc.nextInt();
            int storage = sc.nextInt();
            int graphics = sc.nextInt();
            original = new Computer(name, ram, storage, graphics);
        }
        String newName = sc.next();
        int additionalRAM = sc.nextInt();
        int additionalStorage = sc.nextInt();
        int additionalGraphics = sc.nextInt();
        Computer upgraded = new Computer(original, newName);
        upgraded.upgradeRAM(additionalRAM);
        upgraded.upgradeStorage(additionalStorage);
        upgraded.upgradeGraphics(additionalGraphics);
        original.displayConfiguration();
        upgraded.displayConfiguration();
        System.out.println(
                upgraded.calculateCost() - original.calculateCost());
        sc.close();
    }
}