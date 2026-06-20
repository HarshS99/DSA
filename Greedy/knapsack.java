package Greedy;


public class knapsack {

    public static void main(String[] args) {

        int[] wt = {10, 20, 30};
        int[] val = {60, 100, 120};
        int W = 50;

        double ratio[][] = new double[wt.length][2];
        for (int i = 0; i < wt.length; i++) {

            ratio[i][0] = i;
            ratio[i][1] = val[i] / (double) wt[i];
        }
        // sort by ratio
        java.util.Arrays.sort(ratio, (a, b) -> Double.compare(b[1], a[1]));
        int finalval = 0;
        for (int i = 0; i < wt.length; i++) {
            int idx = (int) ratio[i][0];
            if (wt[idx] <= W) {
                finalval += val[idx];
                W -= wt[idx];
            } else {
                finalval += ratio[i][1] * W;
                break;
            }
        }
        System.out.println("Maximum value in Knapsack = " + finalval); 
    }
}
