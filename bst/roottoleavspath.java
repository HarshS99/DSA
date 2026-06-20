package bst;
import java.util.ArrayList;
import java.util.List;
public class roottoleavspath {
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
        }
        else{
            root.right = Insert(root.right, val);
        }
        return root;
    }
    public static void Roottoleaves(Node root,List<Integer> path){
        if(root==null){
            return ;
        }
        path.add(root.data);
        if(root.left==null && root.right == null){
            System.out.println(path);
        }
        Roottoleaves(root.left, path);
        Roottoleaves(root.right, path);
        path.remove(path.size()-1);
    }
   public static void main(String[] args) {
        Node root = null;
        int[] values = {20, 10, 30, 5, 15, 25, 35};
        for (int val :values) {
            root = Insert(root, val);
        }
        List<Integer> path = new ArrayList<>();
        Roottoleaves(root, path);
   }
}
