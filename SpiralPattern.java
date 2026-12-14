import java.util.*;

public class SpiralPattern {
    public static void main(String[] args) {
        int row = 6;
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= row; j++) {
                int top = i;
                int left = j;
                int bot = row - i + 1;
                int right = row - j + 1;
                int min = Math.min(Math.min(top, bot), Math.min(left, right));
                System.out.print(min);
            }
            System.out.println();
        }
    }
}