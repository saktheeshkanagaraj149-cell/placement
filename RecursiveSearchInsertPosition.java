import java.util.*;
class Main
{
  public static int binary(int arr[],int l,int r,int key){
    if(l>r)
    return l;
    int m=l+(r-l)/2;
    if(arr[m]==key)
    return m;
    else if(arr[m]<key)
    return binary(arr,m+1,r,key);
    else
    return binary(arr,l,m-1,key);
  }

public static void main (String args[]) throws Exception
{
  Scanner sc=new Scanner(System.in);
  int n=sc.nextInt();
  int arr[]=new int[n];
  for(int i=0;i<n;i++)
  arr[i]=sc.nextInt();
  int key=sc.nextInt();
  int l=0,r=n-1;
  System.out.println(binary(arr,l,r,key));
}
}
