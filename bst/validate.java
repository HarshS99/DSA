package bst;
public class validate {
    static class Node{
        int data;
        Node left;
        Node right;
        public Node (int val){
            this.data = val;
            this.left = null;
            this.right = null;
        }
    }
    public static Node Insert(Node root, int val){
        if(root == null){
            return new Node(val);
        }
        if(val < root.data){
            root.left = Insert(root.left, val);
        }else{
            root.right = Insert(root.right, val);
        }
        return root;
    }
    public static boolean isValidBST(Node root, Node min, Node max) {
        if (root == null) {
            return true;
        }
        if ((min != null && root.data <= min.data) || (max != null && root.data >= max.data)) {
            return false;
        }   
        return isValidBST(root.left, min, root) && isValidBST(root.right, root, max);
    }   
    public static void main(String[] args) {
        int[] values = {20, 10, 30, 5, 15, 25, 10};
        Node root = null;
        for (int val : values) {
            root = Insert(root, val);
        }
        System.out.println(isValidBST(root, null, null));
    }
}
