import java.util.*;

abstract class PowerPlant {
    String plantName;
    PowerPlant(String plantName) {
        this.plantName = plantName;
    }
    abstract double calculateEnergy();
    double calculateRevenue() {
        return calculateEnergy() * 6;
    }
    void displayReport() {
        System.out.println(plantName);
        System.out.printf(Locale.US, "%.2f%n",
                calculateEnergy());
        System.out.printf(Locale.US, "%.2f%n",
                calculateRevenue());
    }
}
class SolarPlant extends PowerPlant {
    double panels, power, hours;
    SolarPlant(String name, double panels,
               double power, double hours) {
        super(name);
        this.panels = panels;
        this.power = power;
        this.hours = hours;
    }
    @Override
    double calculateEnergy() {
        return panels * power * hours;
    }
}
class WindPlant extends PowerPlant {
    double turbines, power, hours;
    WindPlant(String name, double turbines,
              double power, double hours) {
        super(name);
        this.turbines = turbines;
        this.power = power;
        this.hours = hours;
    }
    @Override
    double calculateEnergy() {
        return turbines * power * hours * 0.40;
    }
}
class HydroPlant extends PowerPlant {
    double flow, height, hours;
    HydroPlant(String name, double flow,
               double height, double hours) {
        super(name);
        this.flow = flow;
        this.height = height;
        this.hours = hours;
    }
    @Override
    double calculateEnergy() {
        return flow * height * 9.81 * 0.85 * hours;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int category = sc.nextInt();
        String name = sc.next();
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        PowerPlant plant;
        if (category == 1) {
            plant = new SolarPlant(name, a, b, c);
        }
        else if (category == 2) {
            plant = new WindPlant(name, a, b, c);
        }
        else {
            plant = new HydroPlant(name, a, b, c);
        }
        plant.displayReport();
    }
}
