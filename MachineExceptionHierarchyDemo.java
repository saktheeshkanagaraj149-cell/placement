import java.util.Scanner;

class MachineException extends Exception {
    public MachineException(String message) {
        super(message);
    }
}

class TemperatureException extends MachineException {
    public TemperatureException(String message) {
        super(message);
    }
}

class PressureException extends MachineException {
    public PressureException(String message) {
        super(message);
    }
}

class VoltageException extends MachineException {
    public VoltageException(String message) {
        super(message);
    }
}

class SensorValidator {
    void validateTemperature(int temperature) throws TemperatureException {
        if (temperature > 100) {
            throw new TemperatureException("Temperature Alert");
        }
    }

    void validatePressure(int pressure) throws PressureException {
        if (pressure > 200) {
            throw new PressureException("Pressure Alert");
        }
    }

    void validateVoltage(int voltage) throws VoltageException {
        if (voltage < 180 || voltage > 250) {
            throw new VoltageException("Voltage Alert");
        }
    }
}

class MachineController {
    private final SensorValidator validator = new SensorValidator();

    void validateSensors(int temperature, int pressure, int voltage)
            throws MachineException {
        validator.validateTemperature(temperature);
        validator.validatePressure(pressure);
        validator.validateVoltage(voltage);
    }

    void executeCycle(int temperature, int pressure, int voltage)
            throws MachineException {
        try {
            validateSensors(temperature, pressure, voltage);
        } finally {
            System.out.println("Cycle Closed");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        MachineController controller = new MachineController();
        int successCount = 0;
        int failedCount = 0;
        int totalProducts = 0;

        for (int i = 0; i < n; i++) {
            int temperature = sc.nextInt();
            int pressure = sc.nextInt();
            int voltage = sc.nextInt();

            try {
                controller.executeCycle(temperature, pressure, voltage);
                System.out.println("Production Successful");
                successCount++;
                totalProducts += 50;
            } catch (TemperatureException | PressureException | VoltageException e) {
                System.out.println(e.getMessage());
                failedCount++;
            } catch (MachineException e) {
                System.out.println(e.getMessage());
                failedCount++;
            }
        }

        System.out.println(successCount + " " + failedCount + " " + totalProducts);
        sc.close();
    }
}
