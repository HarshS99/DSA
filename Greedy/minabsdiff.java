package Greedy;

public class minabsdiff {
    public static void main(String[] args) {
        int[] A = {2,3,1};
        int[] B = {1,2,3};

        java.util.Arrays.sort(A);
        java.util.Arrays.sort(B);

        int mindiff = 0; 
        int i = 0, j = 0;
        while (i < A.length && j < B.length) {
            int diff = Math.abs(A[i] - B[j]);
            if (diff < mindiff || (i == 0 && j == 0))
                mindiff = diff;
            if (A[i] < B[j])
                i++;
            else
                j++;
        }
        System.out.println("Minimum absolute difference: " + mindiff);
    }
}
