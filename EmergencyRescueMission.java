import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double v = sc.nextDouble();
        double angle = sc.nextDouble();
        double h = sc.nextDouble();
        double g = 9.8;
        double rad = Math.toRadians(angle);
        double vx = v * Math.cos(rad);
        double vy = v * Math.sin(rad);
        double maxHeight = h + (vy * vy) / (2 * g);
        double time = (vy + Math.sqrt(vy * vy + 2 * g * h)) / g;
        double range = vx * time;
        System.out.printf("Maximum Height: %.2f%n", maxHeight);
        System.out.printf("Flight Time: %.2f%n", time);
        System.out.printf("Horizontal Distance: %.2f%n", range);
    }
}