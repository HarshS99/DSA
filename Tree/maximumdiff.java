package Tree;
import java.util.ArrayList;
import java.util.LinkedList;


public class maximumdiff {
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
    static int idx = -1;

    public static Node buildTree(int[] nodes) {
        idx++;
        if (idx >= nodes.length || nodes[idx] == -1) {
            return null;
        }
        Node newNode = new Node(nodes[idx]);
        newNode.left = buildTree(nodes);
        newNode.right = buildTree(nodes);
        return newNode;
    }

    public static Node lca(Node root, int n1, int n2){
        if(root == null){
            return null;
        }
        if(root.data == n1 || root.data == n2){
            return root;
        }
        Node leftlca = lca(root.left, n1, n2);
        Node rightlca = lca(root.right, n1, n2);

        if(leftlca != null && rightlca != null){
            return root;
        }
        if(leftlca != null){
            return leftlca;
        }else{
            return rightlca;
        }
    }
    public static int lcadist(Node root, int n, int dist){
        if(root == null){
            return -1;
        }
        if(root.data == n){
            return dist;
        }           
        int leftdist = lcadist(root.left, n, dist + 1);
        if(leftdist != -1){
            return leftdist;
        }
        return lcadist(root.right, n, dist + 1);
    }       
        public static int mindiff(Node root, int n1, int n2){
            Node lca = lca(root, n1, n2);
            int dist1 = lcadist(lca, n1, 0);    
            int dist2 = lcadist(lca, n2, 0);
            return dist1 + dist2;
        }
    public static void main(String[] args) {
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, -1};
        int n1 = 4;
        int n2 = 5;
        Node root = buildTree(nodes);
        System.out.println(mindiff(root, n1, n2));
    }
}
