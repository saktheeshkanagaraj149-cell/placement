import java.util.*;
class Main{
  public static int binary(int arr[],int l,int r,int key,boolean f,int res){
    if(l>r)
      return res;
    int m=l+(r-l)/2;
    if(arr[m]==key){
      if(f)
        return binary(arr,m+1,r,key,f,m);
      else
        return binary(arr,l,m-1,key,f,m);
    }else if(arr[m]<key)
      return binary(arr,m+1,r,key,f,res);
    else
      return binary(arr,l,m-1,key,f,res);
  }
  public static void main (String args[]){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int arr[]=new int[n];
    for(int i=0;i<n;i++)
      arr[i]=sc.nextInt();
    int key=sc.nextInt();
    int l=0,r=n-1;
    int first=binary(arr,l,r,key,false,-1);
    int last=binary(arr,l,r,key,true,-1);
    if(first!=-1 || last!=-1){
      System.out.println(first+" "+last+" "+(last-first+1));
    }else{
      System.out.println("-1 -1 0");
    }
  }
}
