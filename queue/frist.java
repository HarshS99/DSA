package queue;

public class frist {

    static class Node {
        int val;
        Node next;
        Node prev;

        public Node(int val) {
            this.val = val;
        }
    }

    static class Deque {
        Node front, rear;
        int size;

        public Deque() {
            front = rear = null;
            size = 0;
        }

        boolean isEmpty() {
            return size == 0;
        }

        int size() {
            return size;
        }

        void insertFront(int data) {
            Node newNode = new Node(data);

            if (isEmpty()) {
                front = rear = newNode;
            } else {
                newNode.next = front;
                front.prev = newNode;
                front = newNode;
            }
            size++;
        }

        void insertRear(int data) {
            Node newNode = new Node(data);

            if (isEmpty()) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                newNode.prev = rear;
                rear = newNode;
            }
            size++;
        }

        void deleteFront() {
            if (isEmpty()) {
                System.out.println("Deque is empty");
                return;
            }

            if (front == rear) {
                front = rear = null;
            } else {
                front = front.next;
                front.prev = null;
            }
            size--;
        }

        void deleteRear() {
            if (isEmpty()) {
                System.out.println("Deque is empty");
                return;
            }

            if (front == rear) {
                front = rear = null;
            } else {
                rear = rear.prev;
                rear.next = null;
            }
            size--;
        }

        int getFront() {
            if (isEmpty()) {
                System.out.println("Deque is empty");
                return -1;
            }
            return front.val;
        }

        int getRear() {
            if (isEmpty()) {
                System.out.println("Deque is empty");
                return -1;
            }
            return rear.val;
        }

        void display() {
            Node temp = front;
            while (temp != null) {
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Deque dq = new Deque();

        dq.insertRear(1);
        dq.insertRear(2);
        dq.insertRear(3);
        dq.insertFront(0);

        dq.display(); 

        System.out.println(dq.getFront());  
        System.out.println(dq.getRear());   

        dq.deleteFront();
        dq.deleteRear();

        dq.display();
    }
}