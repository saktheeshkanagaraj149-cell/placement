import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        int freq[] = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            freq[ch - 'a']++;
        }
        int f = 0;
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            if (freq[ch - 'a'] == 1) {
                System.out.print(ch + " ");
                System.out.println(i);
                f = 1;
                break;
            }
        }
        if (f == 0)
            System.out.println(-1);
        sc.close();
    }
}