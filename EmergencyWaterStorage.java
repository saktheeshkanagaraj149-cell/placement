import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        long[] h = new long[n];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            h[i] = Long.parseLong(st.nextToken());
        }

        int left = 0, right = n - 1;
        long maxArea = 0;

        while (left < right) {
            long height = Math.min(h[left], h[right]);
            long area = height * (right - left);
            if (area > maxArea) {
                maxArea = area;
            }
            if (h[left] < h[right]) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println(maxArea);
    }
}