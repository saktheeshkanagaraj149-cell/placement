import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        for (int i=1;i<n;i++) {
            int a=sc.nextInt();
            sum=sum+a;
        }
        int total=n*(n+1)/2;
        int missing=total-sum;
        System.out.println(missing);
    }
}