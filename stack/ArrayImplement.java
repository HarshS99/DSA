package stack;

public class ArrayImplement {

    public static class Stack {
        private int[] arr = new int[5];
        private int idx = 0;
        void push(int x) {
            if (isFull()) {
                System.out.println("Stack is full");
                return;
            }
            arr[idx++] = x;
        }
        void pop() {
            if (isEmpty()) {
                System.out.println("Stack is empty");
                return;
            }
            idx--;
        }
        int peek() {
            if (isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }
            return arr[idx - 1];
        }
        void display() {
            for (int i = 0; i < idx; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
        int size() {
            return idx;
        }
        boolean isEmpty() {
            return idx == 0;
        }
        boolean isFull() {
            return idx == arr.length;
        }
    }
    public static void main(String[] args) {
        Stack st = new Stack();

        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(23);
        System.out.println("Size: " + st.size());
        System.out.println("Peek: " + st.peek());
        st.pop();
        st.display();
    }
}