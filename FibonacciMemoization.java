import java.util.Scanner;

class Main {
    static int arr[] = new int[10];

    static int fibb(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        if (arr[n] != -1)
            return arr[n];
        return arr[n] = fibb(n - 1) + fibb(n - 2);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Arrays.fill(arr, -1);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++)
            System.out.print(fibb(i) + " ");
    }
}