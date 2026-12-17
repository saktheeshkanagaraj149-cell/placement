import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i=0;i<n;i++)
            arr[i]=sc.nextInt();
        int i=0,j=0;
        while(j<n){
          if(arr[j]!=0){
            int t=arr[i];
            arr[i]=arr[j];
            arr[j]=t;
            i++;
          }
          j++;
        }
        System.out.println(Arrays.toString(arr));
    }
}