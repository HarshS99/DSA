package Greedy;

public class maximumlen {
    public static void main(String[] args) {
        int pair[][] = {{1, 2}, {3, 4}, {5, 6}, {7, 8}, {9, 10}};
        java.util.Arrays.sort(pair, (a, b) -> a[1] - b[1]);
        int maxlen = 1;
        int lastend = pair[0][1];
        for (int i = 1; i < pair.length; i++) {
            if (pair[i][0] >= lastend) {
                maxlen++;
                lastend = pair[i][1];
            }
        }
        System.out.println("Maximum length: " + maxlen);
    }
}
