import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int c1=0,c2=0,c3=0;
        int total=0;
        for (int i=0;i<n;i++) {
            arr[i]=sc.nextInt();
        }
        for (int i=0;i<n;i++) {
            if (arr[i]<=2) {
                c1++;
                total=total+30;
            } 
            else if (arr[i]<=5) {
                c2++;
                total=total+50;
            }
            else {
                c3++;
                total=total+100;
            }
        }
        System.out.println(c1+" "+c2+" "+ c3);
        System.out.println(total);
    }
}