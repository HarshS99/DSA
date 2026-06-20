package Tree.Symmetric Tree;

public class symmetric {
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public static boolean isSymmetric(Node root){
        return isMirror(root, root);
    }
    public static boolean isMirror(Node node1, Node node2){
        if(node1 == null && node2 == null){
            return true;
        }
        if(node1 == null || node2 == null){
            return false;
        }
        return (node1.data == node2.data) && isMirror(node1.left, node2.right) && isMirror(node1.right, node2.left);
    }
}
