import java.util.*;
class Bank{
  int bal;
  public Bank(){
    bal=0;
  }
  public Bank(int b){
    bal=b;
  }
  public void print(){
    System.out.println("Balance :"+bal);
  }
  public static void main(String []ag){
    Scanner sc=new Scanner(System.in);
    int ch=sc.nextInt();
    if(ch==1){
      Bank b1=new Bank();
      b1.print();
    }
    if(ch==2){
      int b=sc.nextInt();
      Bank b2=new Bank(b);
      b2.print();
    }
  }
}