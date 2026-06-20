package Greedy;

import java.util.ArrayList;
import java.util.Collections;

public class jobsewuenceproblem {
    static class Job {
        int id;
        int deadline;
        int profit;
        public Job(int id, int deadline, int profit){
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }
    public static void main(String[] args) {
    int jobsinfo[][] = {{4,20}, {1,10}, {1,40}, {1,30}};
       ArrayList<Job> job = new ArrayList<>();
        for (int i = 0; i < jobsinfo.length; i++) {
            job.add(new Job(i, jobsinfo[i][0], jobsinfo[i][1]));
        }
        Collections.sort(job, (a, b) -> b.profit - a.profit);
        int time = 0;
        int maxprofit = 0;
        ArrayList<Integer> selected = new ArrayList<>();
        for (int i = 0; i < job.size(); i++) {
            if (time < job.get(i).deadline) {
                time++;
                maxprofit += job.get(i).profit;
                selected.add(job.get(i).id);
            }
        }
        System.out.println("Maximum profit: " + maxprofit);
        System.out.print("Selected jobs: ");
        for (int id : selected) {
            System.out.print(id + " ");
        }
        System.out.println();
    }
}
