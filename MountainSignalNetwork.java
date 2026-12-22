import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i=0;i<n;i++) {
            arr[i]=sc.nextInt();
        }
        int max=arr[n-1];
        int count=1;
        boolean result[]=new boolean[n];
        result[n-1]=true;
        for (int i=n-2;i>=0;i--) {
            if (arr[i]>max) {
                result[i]=true;
                max=arr[i];
                count++;
            }
        }
        for (int i=0;i<n;i++) {
            if (result[i]==true) {
                System.out.print(arr[i]+ " ");
            }
        }
        System.out.println();
        System.out.println(count);
    }
}