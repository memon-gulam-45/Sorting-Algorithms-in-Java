
import java.util.Arrays;

public class SelectionSort2 {

    public static void main(String[] args) {
        int arr[] = {5, 4, 3, 1, 2};
        selectionSort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));
    }

    public static void selectionSort(int[] arr) {
        int n = arr.length;

        for (int i = n-1; i > 0; i--) {
            int max = i;
            for (int j = i - 1; j >= 0; j--) {
                if (arr[j] > arr[max]) {
                    max = j;
                }
            }
            if (max != i) {
                int temp = arr[i];
                arr[i] = arr[max];
                arr[max] = temp;
            }
            System.out.println(Arrays.toString(arr));
        }
    }
}
