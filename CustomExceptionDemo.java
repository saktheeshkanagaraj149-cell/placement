import java.util.*;

class Main{
  public static void main(String []args) throws Add_Excep{

    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    int b=sc.nextInt();
    int c=a+b;
    if(c>500)
    throw new Add_Excep();
    else
    System.out.println(c);
  }
}
class Add_Excep extends Exception{
  public Add_Excep(){
    System.out.println("Exception Occured");
  }
}
