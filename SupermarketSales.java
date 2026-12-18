import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        int sum=0;
        for (int i=0;i<n;i++) {
            a[i]=sc.nextInt();
            sum=sum+a[i];
        }
        double avg=(double)sum/n;
        int count=0;
        int total=0;
        for (int i=0;i<n;i++) {
            if(a[i]>avg) {
                count++;
                total =total+a[i];
            }
        }
        System.out.printf("%.2f %d %d",avg,count,total);
    }
}