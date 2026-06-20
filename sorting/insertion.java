package sorting;

import java.util.Arrays;

public class insertion {
    public static void main(String[] args) {
        int[] arr = {9, 34, 5, 67, 3, 2, 1};
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            // shift elements greater than key to one position ahead
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            // insert key at correct position
            arr[j + 1] = key;
        }

        System.out.println(Arrays.toString(arr));
    }
}
