package queue;

import java.util.LinkedList;
import java.util.Queue;

public class ques2 {
    public static void main(String[] args) {
        Queue<Integer> que = new LinkedList<>();
        System.out.println(que.isEmpty());
        que.add(1);
        que.add(2);
        que.add(3);
        que.add(4);
        que.add(5);
        Queue<Integer> que2 = new LinkedList<>();
        while(que.size()>0){
            System.out.print(que.peek() + ",");
            que2.add(que.remove());
        }
        while(que2.size()>0){
            que.add(que2.remove());
        }
    }
}
