package queue;
import java .util.*;
import java .util.LinkedList;
public class stackusingq {
    static class stack{
        static Queue<Integer> q1 = new LinkedList<>();
        static Queue<Integer> q2 = new LinkedList<>();
        public static boolean isEmpty(){
            return q1.isEmpty() && q2.isEmpty();
        }
        public static void push(int x){
            if(!q1.isEmpty()){
                q1.add(x);
            }else{
                q2.add(x);
            }
        }
        public static int pop(){
            if(isEmpty()){
                System.out.println("stack is empty");
                return -1;
            }
            if(!q1.isEmpty()){
                while(q1.size()>1){
                    q2.add(q1.remove());
                }
                return q1.remove();
            }else{
                while(q2.size()>1){
                    q1.add(q2.remove());
                }
                return q2.remove();
            }
        }
        public static int peek(){
            if(isEmpty()){
                System.out.println("stack is empty");
                return -1;
            }
            if(!q1.isEmpty()){
                while(q1.size()>1){
                    q2.add(q1.remove());
                }
                int top = q1.remove();
                q2.add(top);
                return top;
            }else{
                while(q2.size()>1){
                    q1.add(q2.remove());
                }
                int top = q2.remove();
                q1.add(top);
                return top;
            }
        }
    }
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
    }
}
