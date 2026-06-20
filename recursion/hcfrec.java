package recursion;

import java.util.Scanner;

public class hcfrec {
    public static int hcf(int a, int b) {
        if (b == 0) return a;
        return hcf(b, a % b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a :");
        int a = sc.nextInt();
        System.out.println("enter b :");
        int b = sc.nextInt();

        System.out.println("HCF = " + hcf(a, b));
    }
}
