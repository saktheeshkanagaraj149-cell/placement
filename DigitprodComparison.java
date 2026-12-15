import java.util.Scanner;

public class Main {

  static int Digitprod(int a){
    int sum = 0,pro=1,b=a;
    while(a>0 && b>0){
      sum = sum + (a%10);
      pro = pro * (b%10);
      a/=10;
      b/=10;
    }
    if(sum==pro)
      return 1;
    else
      return 0;
  }
public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int num = sc.nextInt();
      if (Digitprod(num) == 1)
        System.out.println("Accepted");
      else
        System.out.println("Rejected");
    }
}