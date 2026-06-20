package heap;

public class Main {

    public static boolean isMinHeap(int[] arr) {
        int n = arr.length;

        // Check all parent nodes
        for (int i = 0; i <= (n - 2) / 2; i++) {

            int left = 2 * i + 1;
            int right = 2 * i + 2;

            // Check left child
            if (left < n && arr[i] > arr[left]) {
                return false;
            }

            // Check right child
            if (right < n && arr[i] > arr[right]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[] arr1 = {1, 3, 5, 7, 9, 8};
        int[] arr2 = {10, 5, 6, 2};

        System.out.println(isMinHeap(arr1)); // true
        System.out.println(isMinHeap(arr2)); // false
    }
}