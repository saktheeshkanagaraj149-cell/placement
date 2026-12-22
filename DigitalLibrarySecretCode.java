import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        boolean visited[]=new boolean[26];
        StringBuilder sb=new StringBuilder();
        int removed=0;
        for (int i=0;i<s.length();i++) {
            char ch=s.charAt(i);
            if(visited[ch-'a']==false) {
                visited[ch-'a']=true;
                sb.append(ch);
            }
            else {
                removed++;
            }
        }

        System.out.println(sb);
        System.out.println(removed);
    }
}