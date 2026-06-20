package bst;

public class sizeoflgbstinbt {

    // Node class
    static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // Info class
    static class Info {
        boolean isBST;
        int size;
        int min;
        int max;

        public Info(boolean isBST, int size, int min, int max) {
            this.isBST = isBST;
            this.size = size;
            this.min = min;
            this.max = max;
        }
    }

    // Variable to store largest BST size
    static int maxBST = 0;

    // Function to find largest BST
    public static Info largestBST(Node root) {

        // Base case
        if (root == null) {
            return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
        }

        // Left and right subtree info
        Info leftInfo = largestBST(root.left);
        Info rightInfo = largestBST(root.right);

        // Current subtree size
        int size = leftInfo.size + rightInfo.size + 1;

        // Current min and max
        int min = Math.min(root.data,
                Math.min(leftInfo.min, rightInfo.min));

        int max = Math.max(root.data,
                Math.max(leftInfo.max, rightInfo.max));

        // Check BST condition
        if (leftInfo.isBST &&
            rightInfo.isBST &&
            root.data > leftInfo.max &&
            root.data < rightInfo.min) {

            maxBST = Math.max(maxBST, size);

            return new Info(true, size, min, max);
        }

        return new Info(false, size, min, max);
    }

    public static void main(String[] args) {

        Node root = new Node(10);

        root.left = new Node(5);
        root.left.left = new Node(3);
        root.left.right = new Node(7);
        root.left.right.right = new Node(8);

        root.right = new Node(15);
        root.right.right = new Node(20);
        root.right.right.left = new Node(25);
        root.right.right.left.left = new Node(22);
        root.right.right.left.right = new Node(27);

        largestBST(root);

        System.out.println(
            "Size of largest BST in the given binary tree: " + maxBST
        );
    }
}