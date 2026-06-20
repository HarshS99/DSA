package bst;

public class bsttobalancebst {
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
    public static void preorder(Node root){
        if(root == null){
            return ;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void storeInorder(Node root, java.util.List<Integer> list){
        if(root == null){
            return ;
        }
        storeInorder(root.left, list);
        list.add(root.data);
        storeInorder(root.right, list);
    }
    public static Node sortedArrayToBST(java.util.List<Integer> list, int start, int end){
        if(start > end){
            return null;
        }
        int mid = start + (end - start) / 2;
        Node node = new Node(list.get(mid));
        node.left = sortedArrayToBST(list, start, mid - 1);
        node.right = sortedArrayToBST(list, mid + 1, end);
        return node;
    }

    public static void main(String[] args) {
        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(15);
        root.right.right = new Node(20

        java.util.List<Integer> list = new java.util.ArrayList<>();
        storeInorder(root, list);

        System.out.println("Balanced BST:");
        root = sortedArrayToBST(list, 0, list.size() - 1);
        preorder(root);
    }
}
