import java.util.*;


class Sample
{
int no,u;
String n;
public Sample(int no1,String n1,int u1)
{
no=no1;
n=n1;
u=u1;
}
public double calculateBill()
{
double tot=0;
if(u>200)
{
u=u-200;
tot=tot+(u*5)+550;
}
else if(u<=200 && u>=101)
{
u=u-100;
tot=tot+(u*3)+250;
}
else
{
tot=tot+(u*2)+50;
}
return tot;
}

public static void main(String arg[])
{


Sample1.displayBill();
}}
class Sample1
    {
        public static void displayBill()
{
    Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
String name=sc.next();
int unit=sc.nextInt();
Sample s1=new Sample(num,name,unit);
System.out.println(s1.no+" "+s1.n);
System.out.printf("%.2f",s1.calculateBill());
}
    }