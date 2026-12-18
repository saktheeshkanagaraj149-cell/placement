import java.util.*;

public class Main {
  static int row, col;

  public static boolean process(int arr[][], int i, int j, int n, int m) {
    boolean changed = false;
    
    if (i + 1 < n && arr[i + 1][j] == 1) {
      arr[i + 1][j] = 4;
      changed = true;
    }
    
    if (i - 1 >= 0 && arr[i - 1][j] == 1) {
      arr[i - 1][j] = 4;
      changed = true;
    }
    
    if (j + 1 < m && arr[i][j + 1] == 1) {
      arr[i][j + 1] = 4;
      changed = true;
    }
    
    if (j - 1 >= 0 && arr[i][j - 1] == 1) {
      arr[i][j - 1] = 4;
      changed = true;
    }

    return changed;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int fresh = 0, min = 0;
    int n = sc.nextInt();
    int m = sc.nextInt();
    int arr[][] = new int[n][m];

    for (int i = 0; i < n; i++) {
      for (int j = 0; j < m; j++) {
        arr[i][j] = sc.nextInt();
        if (arr[i][j] == 1) {
          fresh++;
        }
      }
    }

    if (fresh == 0) {
      System.out.println(min);
    } else {
      boolean rotten = true;
      while (rotten) {
        rotten = false;
        for (int i = 0; i < n; i++) {
          for (int j = 0; j < m; j++) {
            if (arr[i][j] == 2) {
              if (process(arr, i, j, n, m)) {
                rotten = true;
              }
            }
          }
        }

        if (rotten) {
          for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
              if (arr[i][j] == 4) {
                arr[i][j] = 2;
                fresh--;
              }
            }
          }
          min++;
        }
      }

      if (fresh == 0) {
        System.out.println(min);
      } else {
        System.out.println(-1);
      }
    }
  }
}