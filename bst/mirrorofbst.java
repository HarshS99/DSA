package bst;

public class mirrorofbst {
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
        public static void mirror(Node root){
            if(root == null){
                return ;
            }
            mirror(root.left);
            mirror(root.right);
            Node temp = root.left;
            root.left = root.right;
            root.right = temp;
            return ;
        }
        public static void priorder(Node root){
            if(root == null){
                return ;
            }
            priorder(root.left);
            System.out.print(root.data+" ");
            priorder(root.right);
        }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        mirror(root);
        priorder(root);
    }
}
