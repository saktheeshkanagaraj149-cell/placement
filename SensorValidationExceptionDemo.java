import java.util.*;
class Main
{
static int suc=0,fail=0;
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
for(int i=0;i<n;i++)
{
int t=sc.nextInt();
int p=sc.nextInt();
int v=sc.nextInt();
System.out.println("Cycle closed");
try{
if(t>100){
fail++;
throw new Temp_valid();
}
if(p>200){
fail++;
throw new Press_valid();
}
if(v<180 || v>250){
fail++;
throw new Volt_valid();
}
suc++;
System.out.println("Production successful");
}
catch(Temp_valid e)
{
System.out.println(e.get());
}
catch(Press_valid e)
{
System.out.println(e.get());
}
catch(Volt_valid e)
{
System.out.println(e.get());
}
}
System.out.println(suc+" "+fail+" "+suc*50);


}
}
class Temp_valid extends Exception
{
public String get()
{
return "Temparature alert";
}
}
class Press_valid extends Exception
{
public String get()
{
return "Presssure alert";
}
}
class Volt_valid extends Exception
{
public String get()
{
return "Voltage alert";
}
}
