import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        int max = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] > max)
                max = arr[i];
        }

        int freq[] = new int[max + 1];
        for (int i = 0; i < n; i++)
            freq[arr[i]]++;

        int fm = 0, mc = 0, mi = 0;
        for (int i = 0; i < max + 1; i++) {
            if (freq[i] > fm) {
                fm = freq[i];
                mi = i;
                mc = 1;
            } else if (freq[i] == fm && fm > 0) {
                mc++;
            }
        }

        if (mc == 1 && fm > 1)
            System.out.println(mi);
        else
            System.out.println("No Majority");
    }
}