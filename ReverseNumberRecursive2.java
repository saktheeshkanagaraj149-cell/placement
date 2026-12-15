import java.util.Scanner;

public class Main {

    static int num;
    static int rev = 0;

    static int rev() {
        if (num == 0) 
        return rev;
        rev = rev * 10 + num % 10;
        num = num / 10;
        return rev();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        num = sc.nextInt();
        System.out.println(rev());
    }
}