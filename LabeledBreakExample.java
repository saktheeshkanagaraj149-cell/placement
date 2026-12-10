import java.util.*;

public class LabeledBreakExample {
    public static void main(String[] args) {

        int i = 0;
        int j = 0;

        l1: while (i < 6) {
            i++;

            while (j < 5) {
                j++;

                if (j == 3)
                    break l1;

                System.out.println(i + " ");
            }
        }
    }
}