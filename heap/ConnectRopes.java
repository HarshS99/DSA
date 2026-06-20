package heap;

import java.util.PriorityQueue;

public class ConnectRopes{

    public static int getMinimumCost(int[] costs) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // Add all ropes to min heap
        for (int num : costs) {
            pq.add(num);
        }

        int totalCost = 0;

        // Keep connecting until one rope remains
        while (pq.size() > 1) {
            int first = pq.poll();
            int second = pq.poll();

            int sum = first + second;
            totalCost += sum;

            pq.add(sum);
        }

        return totalCost;
    }

    public static void main(String[] args) {
        int[] costs = {4, 3, 2, 6};
        System.out.println(getMinimumCost(costs));
    }
}