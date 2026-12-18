import java.util.Scanner;

class Main {
    static int r, c;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        r = sc.nextInt();
        c = sc.nextInt();

        int arr[][] = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int count = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (arr[i][j] == 1) {
                    count++;
                    markIsland(arr, i, j);
                }
            }
        }

        System.out.println(count);
        sc.close();
    }

    static void markIsland(int arr[][], int i, int j) {
        if (i < 0 || j < 0 || i >= r || j >= c || arr[i][j] == 0) {
            return;
        }

        arr[i][j] = 0;

        markIsland(arr, i + 1, j);
        markIsland(arr, i - 1, j);
        markIsland(arr, i, j + 1);
        markIsland(arr, i, j - 1);
    }
}