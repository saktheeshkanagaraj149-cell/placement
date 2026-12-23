import java.util.*;

public class Bank{
  public static void main(String []arg){
    Rect r1=new Rect(14,10,20);

    r1.print();
  }
}
class Circle{
  int rad=0;
public Circle(int r){
rad=r;
}
public void print(){
  
  System.out.println(3.14*rad*rad);
}
}
class Rect extends Circle{
  int len,br;
  public Rect(int r,int l,int b){
    super(r);
    len=l;
    br=b;
  }
  public void print(){
    super.print();
    System.out.println(len*br);
  }
}