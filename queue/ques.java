package queue;

import stack.stack;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ques {
    public static void main(String[] args) {
        Queue<Integer> que = new LinkedList<>();
        System.out.println(que.isEmpty());
        que.add(1);
        que.add(2);
        que.add(3);
        que.add(4);
        que.add(5);
        System.out.println(que);
        Stack<Integer> st = new Stack();
        while(!que.isEmpty()){
            st.push(que.remove());
        }
        while(!st.isEmpty()){
            que.add(st.pop());
        }
        System.out.println(que);
    }
}
