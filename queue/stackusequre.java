package queue;
import java.util.*;
import java.util.LinkedList;

public class stackusequre {
    static class Stack{
        Deque<Integer> q1 = new LinkedList<>();
        
        public void push(int x){
            q1.addLast(x);
        }
        public int pop(){
            return q1.removeLast();
        }
        public int peek(){
            return q1.peekLast();
        }
    }
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        System.out.println(s.peek());
        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.pop());
    }
}
