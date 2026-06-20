package bst;

public class sortedarytobst {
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
        public static Node sortedArrayToBST(int[] arr, int start, int end){
            if(start > end){
                return null;
            }
            int mid = start + (end - start) / 2;
            Node node = new Node(arr[mid]);
            node.left = sortedArrayToBST(arr, start, mid - 1);
            node.right = sortedArrayToBST(arr, mid + 1, end);
            return node;
        }

    public static void main(String[] args) {
        Node root = null;
        int[] arr = {1, 2, 3, 4, 5 ,3, 4, 32, 434 , 34, 23, 4, 5, 6, 7, 8, 9};
        System.out.println("Sorted Array to BST:");
        root = sortedArrayToBST(arr, 0, arr.length - 1);
        preorder(root);
    }
}
