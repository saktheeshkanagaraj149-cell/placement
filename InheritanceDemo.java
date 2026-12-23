import java.util.*;

public class Bank{
  public static void main(String []arg){
    Rect r1=new Rect();
    r1.get(14);
    r1.print();
    r1.getRect(10,20);
    r1.display();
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
  int len,br;
  public void getRect(int l,int b){
    len=l;
    br=b;
  }
  public void display(){
    System.out.println(len*br);
  }
}