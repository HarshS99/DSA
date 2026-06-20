package quicksort;

// public class quick {
//     public static void print(int[] arr){
//         for(int ele : arr){
//             System.out.print(ele + " ");
//         }
//         System.out.println();
//     }
//     public static void swap(int []arr , int i , int j){
//         int temp = arr[i];
//         arr[i] = arr[j];
//         arr[j] = temp;
//     }
//     public static int partation(int []arr , int hi , int lo){
//         int piviot  = arr[lo] , piviotindx = lo;
//         int smallercount  = 0;
//         for(int i = lo+1;i<=hi;i++){
//             if(arr[i]<=piviot) smallercount++;        
//         }
//         int correctidx = piviotindx+smallercount;
//         swap(arr, piviotindx, correctidx);
//         // partitations 
//         int i = lo ,j = hi;
//         while(i<correctidx && j>correctidx){
//             if(arr[i]<=piviot) i++;
//             else if(arr[j]>piviot)j--;
//             else if(arr[i]>piviot && arr[j]<=piviot){
//                 swap(arr,i,j);

//             } 
//         }
//         return correctidx;
//     }
//     public static void quicksort(int []arr , int lo , int hi){
//         // we will find the piviot elemnet
//         if(lo>=hi) return ;
//         int idx = partation(arr,hi,lo);
//         quicksort(arr,lo,idx-1);
//         quicksort(arr,idx+1,hi);
//     }
//     public static void main(String[] args) {
//         int[] arr = {4,9,7,1,2,3,6,5,8};
//         print(arr);
//         int n = arr.length;
//         quicksort(arr,0,n-1);
//         print(arr);
//     }
// }



public class quick {
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }

    public static void swap(int []arr , int i , int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static int partation(int []arr , int hi , int lo){
        int mid  = (hi+lo)/2;
        int piviot  = arr[mid];
        int smallercount  = 0;

        for(int i = lo;i<=hi;i++){
            if(i==mid) continue;
            if(arr[i]<=piviot) smallercount++;        
        }

        int correctidx = lo + smallercount;
        swap(arr, mid, correctidx);

        int i = lo ,j = hi;
        while(i<correctidx && j>correctidx){
            if(arr[i]<=piviot) i++;
            else if(arr[j]>piviot) j--;
            else{
                swap(arr,i,j);
                i++;
                j--;
            } 
        }
        return correctidx;
    }

    public static void quicksort(int []arr , int lo , int hi){
        if(lo>=hi) return ;
        int idx = partation(arr,hi,lo);
        quicksort(arr,lo,idx-1);
        quicksort(arr,idx+1,hi);
    }

    public static void main(String[] args) {
        int[] arr = {4,9,7,1,2,3,6,5,8};
        print(arr);
        int n = arr.length;
        quicksort(arr,0,n-1);
        print(arr);
    }
}
