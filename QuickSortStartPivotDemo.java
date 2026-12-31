import java.util.Arrays;
class QuickSort
{
    static int partition(int[] arr, int low, int high) {
    int pivot = arr[low];
    int i = low;
    for (int j = low + 1; j <= high; j++) {
        if (arr[j] <= pivot) {
            i++;
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
    int temp = arr[low];
    arr[low] = arr[i];
    arr[i] = temp;
    return i;
}

    public static void quicksort(int[] a, int start, int end)
    {
        if (start >= end) {
            return;
        }

        int pivot = partition(a, start, end);
        quicksort(a, start, pivot - 1);
        quicksort(a, pivot + 1, end);
    }
    public static void main(String[] args)
    {
        int[] a = { 9, -3, 5, 2, 6, 8, -6, 1, 3 };
        quicksort(a, 0, a.length - 1);
        System.out.println(Arrays.toString(a));
    }
}
