package bst;

public class printtherange {
    static class Node {
        int data;
        Node left;
        Node right;
        public Node(int val) {
            this.data = val;
            this.left = null;
            this.right = null;
        }
    }
    public static Node insert(Node root, int val) {
        if(root == null){
            return new Node(val);
        }
        if(val < root.data){
            root.left = insert(root.left, val);
        } else {                
            root.right = insert(root.right, val);
        }
        return root;
    }
    public static void printInRange(Node root, int x, int y) {
        if (root == null) {
            return; // Base case: empty tree
        }
        // If the current node's value is greater than x, then only we can find values in the left subtree
        if (root.data > x) {
            printInRange(root.left, x, y);
        }
        // If the current node's value is within the range [x, y], print it
        if (root.data >= x && root.data <= y) {
            System.out.print(root.data + " ");
        }
        // If the current node's value is less than y, then only we can find values in the right subtree
        if (root.data < y) {
            printInRange(root.right, x, y);
        }
    }
    public static void main(String[] args) {
        Node root = null;
        int[] values = {20, 10, 30, 5, 15, 25, 35};
        for (int val : values) {
            root = insert(root, val);
        }
        int x = 12;
        int y = 28;
        System.out.println("Values in the range [" + x + ", " + y + "]:");
        printInRange(root, x, y);
    }
}
