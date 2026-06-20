package bst;

public class deletbst {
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
    public static Node delete(Node root, int key) {
        if (root == null) {
            return null; // Key not found, return null
        }
        if (key < root.data) {
            root.left = delete(root.left, key); // Recur for left subtree
        } else if (key > root.data) {
            root.right = delete(root.right, key); // Recur for right subtree
        } else {
            // Node with only one child or no child
            if (root.left == null) {        
                return root.right; // Return the non-null child or null
            } else if (root.right == null) {
                return root.left; // Return the non-null child
            }
            // Node with two children: Get the inorder successor (smallest in the right subtree)
            Node successor = findMin(root.right);
            root.data = successor.data; // Copy the successor's value to this node
            root.right = delete(root.right, successor.data); // Delete the successor
        }
        return root;
    }
    private static Node findMin(Node node) {
        while (node.left != null) {
            node = node.left; // Move to the leftmost node
        }
        return node;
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
        root = delete(root, 3); // Deleting a node with value 3
        System.out.println("Root value: " + root.data);
        System.out.println("BST built successfully.");
        System.out.print("Inorder traversal: ");
        System.out.println("Before deletion:");
        System.out.println("Inorder traversal: ");
        inorder(root);
    }
}
