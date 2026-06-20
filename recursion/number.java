// package recursion;

// import java.util.Scanner;

// public class number {
//     public static void print(int n) {
//         if(n==0) return;
//         print(n-1);
//         System.out.println(n);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter number of n = ");
//         int n = sc.nextInt();
//         print(n);
//     }
// }

// package recursion;

// import java.util.Scanner;

// public class number {
//     public static void print(int n) {
//         if(n==0) return;
//         System.out.println(n);
//         print(n-1);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter number of n = ");
//         int n = sc.nextInt();
//         print(n);
//     }
// }
package recursion;

import java.util.Scanner;

public class number {
    public static void sum(int n , int s) {
        if(n==0){
            System.out.println(s);
            return ;
        }
        sum(n-1,s+n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of n = ");
        int n = sc.nextInt();
        sum(n,0);
    }
}

