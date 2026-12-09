public class SwitchFallThrough {
    public static void main(String[] args) {
        int n = 2;
        int sum = 10;

        switch (n) {
            case 13:
                sum += 5;
            case 2:
                sum += 9;
            case 24:
                sum += 8;
            default:
                sum = sum - 5;
        }

        System.out.println("Sum: " + sum);
    }
}