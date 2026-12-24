import java.util.*;

public class Main{
  public static void main(String []arg){
    Circle r1=new Rect();
    Rect r2=(Rect)r1;
    r1.get(14);
    r2.getRect(10,20);
    r1.print();
  }
}
class Circle{
  int rad=0;
public void get(int r){
rad=r;
}
public void print(){
  System.out.println(3.14*rad*rad);
}
}
class Rect extends Circle{
  int len=0,br=0;
  public void getRect(int l,int b){
    len=l;
    br=b;
  }
  public void print(){
    super.print();
    System.out.println(len*br);
  }
}
