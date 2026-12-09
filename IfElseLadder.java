public class IfElseLadder {
    public static void main(String[] args) {
        int n = 2;
        int sum = 10;

        if (n == 13) {
            sum += 5;
        } else if (n == 2) {
            sum += 9;
        } else if (n == 24) {
            sum += 8;
        } else {
            sum = sum - 5;
        }

        System.out.println("Sum: " + sum);
    }
}