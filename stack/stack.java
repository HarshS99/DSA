package stack;
import java.util.Stack;
// public class stack {
//    public static void main(String[] args) {
//        Stack<Integer> st = new Stack<>();
//        st.push(1);
//        st.push(2);
//        st.push(3);
//        st.push(5);
//        System.out.println(st);
//        System.out.println(st.isEmpty());
//        System.out.println(st.peek());
//        System.out.println((st.pop()));
//        System.out.println(st.pop());
//        System.out.println(st.peek());
//        st.push(3);
//        st.push(5);
//        System.out.println(st);
//        System.out.println(st.isEmpty());
//        System.out.println(st.size());
//        while(st.size()>1){
//         st.pop();
//        }
//        System.out.println(st);
//        System.out.println(st.peek());
//        System.out.println(st.isEmpty());
//     }
// }


// revrese a stack


// public class stack {
//    public static void main(String[] args) {
//        Stack<Integer> st = new Stack<>();
//        st.push(1);
//        st.push(2);
//        st.push(3);
//        st.push(5);
//        System.out.println(st);

//        Stack<Integer> st_orignal= new Stack<>();
//        while(!st.isEmpty()){
//         st_orignal.push(st.pop());
//        }
//        System.out.println(st_orignal);
// }


// copy a stack 


// public class stack {
//    public static void main(String[] args) {
//        Stack<Integer> st = new Stack<>();
//        st.push(10);
//        st.push(20);
//        st.push(30);
//        st.push(40);
//        System.out.println(st);

//        Stack<Integer> st_orignal= new Stack<>();
//        while(!st.isEmpty()){
//         st_orignal.push(st.pop());
//         System.out.println(st_orignal);
//        }
//        Stack<Integer> temp= new Stack<>();
//        while(!st_orignal.isEmpty()){
//         temp.push(st_orignal.pop());
//        }
//        System.out.println(temp);
//     }
// }


// insert elemnet at bottom


// public class stack {
//    public static void main(String[] args) {
//        Stack<Integer> st = new Stack<>();
//        st.push(10);
//        st.push(20);
//        st.push(30);
//        st.push(40);
//        int new_element = 50;
//        int position = 2;
//        System.out.println(st);
//        Stack<Integer> st_temp = new Stack<>();
//        while(st.size()>=position){
//         st_temp.push(st.pop());
//        }

//        st.push(new_element);
//        while(st_temp.size()>0){
//         st.push(st_temp.pop());
//        }
//        System.out.println(st);
//    }
// }


// reverse stack recursively 



public class stack {
    public static void display_reverse(Stack<Integer> st){
        if(st.isEmpty())
            return;

        int top = st.pop();
            display_reverse(st);
            System.out.println(top);
            st.push(top);
    }
   public static void main(String[] args) {
       Stack<Integer> st = new Stack<>();
       st.push(10);
       st.push(20);
       st.push(30);
       st.push(40);
       int new_element = 50;
       int position = 2;
       System.out.println(st);
       display_reverse(st);
       System.out.println(st);
   }
}