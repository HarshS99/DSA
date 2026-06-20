package bst;

public class searchbst {
    static class Node {
        int data;
        Node left, right;
        public Node(int val) {
            this.data = val;
            this.left = null;
            this.right = null;
        }
    }
    public static boolean search(Node root, int target) {
        if (root == null) {
            return false; // Target not found
        }
        if (root.data == target) {
            return true; // Target found
        }
        if (target < root.data) {
            return search(root.left, target); // Search in the left subtree
        } else {
            return search(root.right, target); // Search in the right subtree
        }
    }
    public static Node inorder(Node root){
        if(root==null){
            return null;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
        return root;
    }
    public static Node insert(Node root, int val){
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

    public static void main(String[] args) {
        int [] values = {5,1, 3, 7, 2, 4, 6, 8};
        Node root = null;
        for (int val : values) {
            root = insert(root, val);
        }
        int target = 7;
        boolean found = search(root, target);
        if (found) {
            System.out.println("Value " + target + " found in the BST.");
        } else {
            System.out.println("Value " + target + " not found in the BST.");
        }
            System.out.print("Inorder traversal: ");
            inorder(root);
    } 
}
