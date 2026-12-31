import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int m=sc.nextInt();
      int arr[]=new int[n];
      int arr2[]=new int[m];
      for(int i=0;i<n;i++)
      arr[i]=sc.nextInt();
      for(int i=0;i<m;i++)
      arr2[i]=sc.nextInt();
      int mer[]=new int[n+m];
      int i=0;
      int j=0;
      int k=0;
      for(i=0;i<n+m;i++){
        if(k<n && (j>=m||arr[k]<=arr2[j])){
        mer[i]=arr[k];
        k++; 
        }
        else{
        mer[i]=arr2[j];
        j++;
        }
      }
      System.out.println(Arrays.toString(mer));
    }
}
