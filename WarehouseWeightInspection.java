import java.util.*;

public class Main {
    static int count = 0;
    static int sum = 0;
    static void inspect(int arr[], int index, int w) {
        if (index == arr.length) {
            return;
        }
        if (arr[index] > w) {
            count++;
            sum = sum + arr[index];
        }
        inspect(arr, index + 1, w);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i=0;i<n;i++) {
            arr[i]=sc.nextInt();
        }
        int w=sc.nextInt();
        inspect(arr,0,w);
        System.out.println(count);
        System.out.println(sum);
    }
}