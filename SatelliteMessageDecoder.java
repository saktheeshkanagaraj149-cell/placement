import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int i=0;
        int j=0;
        int len=s.length();
        String res="",temp="";
        while(j<len){
          char ch=s.charAt(j);
          if(ch>='0' && ch<='9'){
           int lt=temp.length();
            if(lt==0 && j<len)
            temp=temp+s.substring(i,j);
            else{
              int n=0;
              int ch1=s.charAt(j);
              while(j<len && ch1>='0' && ch1<='9'){              
                n=n*10+(ch1-'0');
                j++;
                if(j<len)
                ch1=s.charAt(j);
              }
              while(n>0){
                res=res+temp;
                n--;
              }
              i=j;
              temp="";       
            }
          }
          else
          j++;
        }
        System.out.println(res);
    }
}