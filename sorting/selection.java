// // package sorting;

// // public class selcetion {
// //         int[] arr = {2,6,-2,7,24,7} ;
// //         int min = Integer.MAX_VALUE;
// //         int mindex = -1;
// //         for(int i = 0 ; i < arr.length ; i++){
// //             if(arr[i]<min){
// //                 min  = arr[i];
// //                 mddex = i;
// //             }
// //         }
// //         System.out.println(min+" "+mindex);
// //     }
    
// // }

// package sorting;
// import java.util.Arrays;
// public class Selection{
//     public static void main(String[] args) {
//         int[] arr = {9, 34, 5, 67, 3, 2, 1};
//         int n = arr.length;

//         for (int i = 0; i < n - 1; i++) {
//             int min = arr[i];
//             int mindex = i;

//             for (int j = i + 1; j < n; j++) {
//                 if (arr[j] < min) {
//                     min = arr[j];
//                     mindex = j;
//                 }
//             }

//             // swap
//             int temp = arr[i];
//             arr[i] = arr[mindex];
//             arr[mindex] = temp;
//         }

//         System.out.println(Arrays.toString(arr));
//     }
// }





















