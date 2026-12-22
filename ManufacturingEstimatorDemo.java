import java.util.*;
class ManufacturingEstimator {
  double getMaterialRate(int material) {
          if (material == 1) return 5.0;
        if (material == 2) return 8.0;
        if (material == 3) return 12.0;
        return 0.0;
}
    double calculateCost(int side, int material) {
          return (double) side * side * getMaterialRate(material);
}
    double calculateCost(int length, int breadth, int material) {
          return (double) length * breadth * getMaterialRate(material);
}
    double calculateCost(double radius, int material) {
            return Math.PI * radius * radius * getMaterialRate(material);
}
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        sc.useDelimiter("[\\s\\u00A0\\u200B\\uFEFF,]+");
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        ManufacturingEstimator est = new ManufacturingEstimator();
        double total = 0.0;
       for (int i = 0; i < n; i++) {
            int shape = sc.nextInt();
            double cost = 0.0;
            if (shape == 1)
                cost = est.calculateCost(sc.nextInt(), sc.nextInt());
            else if (shape == 2)
                cost = est.calculateCost(sc.nextInt(), sc.nextInt(), sc.nextInt());
            else if (shape == 3)
                cost = est.calculateCost(sc.nextDouble(), sc.nextInt());
            total += cost;
            System.out.printf("%.2f%n", cost);
        }
        System.out.printf("%.2f%n", total);
        sc.close();
    }
}