import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        mergeSort(arr, 0, n - 1);
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    static void mergeSort(int[] arr, int L, int R) {
        if (L < R) {
            int mid = L +(R-L) / 2;
            mergeSort(arr, L,mid);
            mergeSort(arr,mid+ 1, R);
            merge(arr, L,mid, R);
        }
    }
static void merge(int[] arr, int L, int mid, int R) {
    int[] res = new int[R - L + 1];
    int I = L, J = mid + 1, K = 0;
    while (I <= mid && J <= R) {
        if (arr[I] < arr[J]) {
            res[K++] = arr[I++];
        } else {
            res[K++] = arr[J++];
        }
    }
    while (I <= mid) {
        res[K++] = arr[I++];
    }
    while (J <= R) {
        res[K++] = arr[J++];
    }
    for (int i = 0; i < res.length; i++) {
        arr[L + i] = res[i];
    }
}
}
