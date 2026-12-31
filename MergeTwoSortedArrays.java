import java.util.Scanner;
public class MergeTwoSortedArrays {
    public static int[] merge(int[] first, int[] second) {
        int[] merged = new int[first.length + second.length];
        int i = 0;
        int j = 0;
        int k = 0;
        while (i < first.length && j < second.length) {
            if (first[i] <= second[j]) {
                merged[k++] = first[i++];
            } else {
                merged[k++] = second[j++];
            }
        }
        while (i < first.length) {
            merged[k++] = first[i++];
        }
        while (j < second.length) {
            merged[k++] = second[j++];
        }
        return merged;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int firstSize = scanner.nextInt();
        int[] first = new int[firstSize];
        for (int i = 0; i < firstSize; i++) {
            first[i] = scanner.nextInt();
        }
        int secondSize = scanner.nextInt();
        int[] second = new int[secondSize];
        for (int i = 0; i < secondSize; i++) {
            second[i] = scanner.nextInt();
        }
        int[] merged = merge(first, second);
        for (int value : merged) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
