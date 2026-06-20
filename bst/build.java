package bst;

public class build {
    static class Node {
        int data;
        Node left, right;
        public Node(int val) {
            this.data = val;
            this.left = null;
            this.right = null;
        }
    }
    public static Node insert(Node root, int val){
        if(root == null){
            root = new Node(val);
            return root;
        }
        if(val < root.data){
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }
        return root;

    }
    public static void inorder(Node root) {
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        int [] values = {5,1, 3, 7, 2, 4, 6, 8};
        Node root = null;
        for (int val : values) {
            root = insert(root, val);
        }
        System.out.println("Root value: " + root.data);
        System.out.println("BST built successfully.");
        System.out.print("Inorder traversal: ");
        inorder(root);
    }
}
