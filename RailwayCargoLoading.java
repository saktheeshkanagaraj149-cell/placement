import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());

        long[] weights = new long[n];
        st = new StringTokenizer(br.readLine());
        long low = 0, high = 0;
        for (int i = 0; i < n; i++) {
            weights[i] = Long.parseLong(st.nextToken());
            if (weights[i] > low) low = weights[i];
            high += weights[i];
        }

        long ans = high;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (canShip(weights, d, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        System.out.println(ans);
    }

    private static boolean canShip(long[] weights, int d, long capacity) {
        int days = 1;
        long currentLoad = 0;
        for (long w : weights) {
            if (currentLoad + w > capacity) {
                days++;
                currentLoad = w;
                if (days > d) return false;
            } else {
                currentLoad += w;
            }
        }
        return true;
    }
}