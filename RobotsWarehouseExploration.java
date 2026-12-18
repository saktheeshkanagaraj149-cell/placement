import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        int[][] mat = new int[r][c];
        for (int i = 0; i < r; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < c; j++) {
                mat[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int top = 0, bottom = r - 1;
        int left = 0, right = c - 1;
        StringBuilder sb = new StringBuilder();
        boolean first = true;

        while (top <= bottom && left <= right) {
            // Left to Right
            for (int j = left; j <= right; j++) {
                if (!first) sb.append(' ');
                sb.append(mat[top][j]);
                first = false;
            }
            top++;

            // Top to Bottom
            for (int i = top; i <= bottom; i++) {
                sb.append(' ').append(mat[i][right]);
            }
            right--;

            // Right to Left
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    sb.append(' ').append(mat[bottom][j]);
                }
                bottom--;
            }

            // Bottom to Top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    sb.append(' ').append(mat[i][left]);
                }
                left++;
            }
        }

        System.out.println(sb.toString());
    }
}