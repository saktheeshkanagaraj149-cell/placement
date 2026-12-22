import java.util.*;
class Sample
{
static double getMaterialRate(int m)
{
if(m==1)
return 5;
if(m==2)
return 8;
return 12;
}
double calculateCost(int side, int m)
{
return side*side*getMaterialRate(m);
}
double calculateCost(int len,int br, int m)
{
return len*br*getMaterialRate(m);
}
double calculateCost(double r, int m)
{
return Math.PI*r*r*getMaterialRate(m);
}
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
    double sqc=0,rc=0,cc=0,tot=0;
    Sample obj=new Sample();
for(int i=0;i<n;i++)
{
int ch=sc.nextInt();
switch(ch){
case 1:
int s=sc.nextInt();
int m1=sc.nextInt();
sqc=obj.calculateCost(s,m1);
        tot+=sqc;
break;
case 2:
int l=sc.nextInt();
int br=sc.nextInt();
int m2=sc.nextInt();
rc=obj.calculateCost(l,br,m2);
        tot+=rc;
break;
case 3:
double r=sc.nextDouble();
int m3=sc.nextInt();
        cc=obj.calculateCost(r,m3);
        tot+=cc;
break;
}
}
    if(sqc!=0)
        System.out.println(sqc);
    if(rc!=0)
        System.out.println(rc);
    if(cc!=0)
        System.out.printf("%.2f\n",cc);

System.out.printf("%.2f\n",tot);
}
}