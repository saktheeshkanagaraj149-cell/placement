import java.util.Scanner;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i=0;i<n;i++) {
            arr[i]=sc.nextInt();
        }
        HashMap<Long,Integer> map=new HashMap<>();
        long sum=0;
        int maxLength=0;
        int start=-1;
        int end=-1;
        for (int i=0;i<n;i++) {
            sum=sum+arr[i];
            if (sum==0) {
                if (i+1>maxLength) {
                    maxLength=i+1;
                    start=0;
                    end=i;
                }
            }
            if (map.containsKey(sum)) {
                int index=map.get(sum);
                int length=i-index;
                if (length>maxLength || (length==maxLength && (start==-1 || index+1<start))) {
                    maxLength=length;
                    start=index+1;
                    end=i;
                }
            }
            else {
                map.put(sum, i);
            }
        }
        System.out.println(maxLength);
        System.out.println(start + " " + end);
    }
}