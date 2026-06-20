package Greedy;

import java.util.ArrayList;
import java.util.Arrays;

public class classroom {

    public static void main(String[] args) {

        int[] start = {1, 3, 2, 5, 4};
        int[] end = {2, 4, 3, 6, 5};

        // index, start, end
        int[][] activits =
                new int[start.length][3];

        for (int i = 0;
             i < start.length; i++) {

            activits[i][0] = i;
            activits[i][1] = start[i];
            activits[i][2] = end[i];
        }

        // sort by end time
        Arrays.sort(
            activits,
            (a, b) -> a[2] - b[2]
        );

        int maxact = 1;

        ArrayList<Integer> ans =
                new ArrayList<>();

        ans.add(activits[0][0]);

        int lastend = activits[0][2];

        for (int i = 1;
             i < start.length; i++) {

            if (activits[i][1]
                >= lastend) {

                maxact++;

                ans.add(
                    activits[i][0]
                );

                lastend =
                    activits[i][2];
            }
        }

        System.out.println(
            "Max activities = "
            + maxact
        );

        for (int i : ans) {
            System.out.print(
                i + " "
            );
        }
    }
}