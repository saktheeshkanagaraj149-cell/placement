import java.util.*;

public class Main {
    static int row, col;

    public static void process(int arr[][], int i, int j) {
        if (i < 0 || j < 0 || i >= row || j >= col || arr[i][j] == 0) {
            return;
        }
        arr[i][j] = 0;

        process(arr, i + 1, j);
        process(arr, i - 1, j);
        process(arr, i, j + 1);
        process(arr, i, j - 1);
        process(arr, i + 1, j + 1);
        process(arr, i + 1, j - 1);
        process(arr, i - 1, j + 1);
        process(arr, i - 1, j - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        row = sc.nextInt();
        col = sc.nextInt();
        int arr[][] = new int[row][col];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (arr[i][j] == 1) {
                    count++;
                    process(arr, i, j);
                }
            }
        }

        System.out.println(count);
    }
}