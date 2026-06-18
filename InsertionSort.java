import java.util.*;

public class InsertionSort {
    public static void main(String[] args) {
        int arr[] = {5, 4, 3, 2, 1};
        insertionSort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));
    }

    public static void insertionSort(int[] arr){
        int n = arr.length;

        for(int i = 1; i < n; i++){
            int prev = i-1;
            int key = arr[i];

            while(prev >= 0 && arr[prev] > key){
                arr[prev+1] = arr[prev];
                prev--;
            }
            arr[prev+1] = key;
            System.out.println(Arrays.toString(arr));
        }
    }
}
