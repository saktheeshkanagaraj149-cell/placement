import java.util.Scanner;

public class Main {

    static int fact(int c,int n){
        if(n==0){
            System.out.println(c);
            return 1;
        }
        System.out.print(n+" ");
        
        return n*fact(c+1,n-1);
    }
    
public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
    int count=0;
    int num=sc.nextInt();
    System.out.println(fact(count,num));
    
    }
}