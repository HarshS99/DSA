package sorting;
// //     public static void main(String[] args) {
// //         int arr[] = {1,7,24,5,7,8};
// //         int n = arr.length;
// //         for(int i = 0 ; i < n ; i++){
// //             System.out.print(arr[i]+ " ");
// //             Arrays.sort(arr);
// //         }
// //     }
// // }
// public class  bubble{
//     public static void main(String[] args) {
//         int arr[] = {1,7,24,5,7,8};
//         System.out.println(arr);
//         int n = arr.length;
//         for(int x= 0 ; x < n-1 ; x++){
//             for(int i = 0 ; i < n-1-x;i++){
//                 int temp = arr[i];
//                 arr[i] = arr[i+1];
//                 arr[i+1] = temp ; 
//             }
//         }
//         boolean flag = true;
//         for(int i = 0 ; i < n-1-x ;i++){
//             if(arr[i] < arr[i+1]){
//                 flag = false;
//             }
//         }
//         if(flag==true) break;
import java.util.Arrays;  

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {1, 7, 24, 5, 7, 8};
        int n = arr.length;
        
         
        for (int x = 0; x < n - 1; x++) {
            boolean swapped = false;   
            for (int i = 0; i < n - 1 - x; i++) {
                if (arr[i] > arr[i + 1]) { 
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {  
                break;
            }
        }
        
      
        System.out.println(Arrays.toString(arr));  
    }
}

