package binarysearch;
import java.util.ArrayList;

public class printroottoleaf {
    static class Node{
        int data ;
        Node left ; 
        Node right;
        public Node (int val){
            this.data = val;
            this.left = null;
            this.right = null;
        }
        public static void printRootToLeaf(Node root ,ArrayList<Integer> path){
            if(root==null){
                return ;
            }
            path.add(root.data);
            if(root.left ==null && root.right == null){
                for(int i : path){
                    System.out.print(i+" ");
                }
                System.out.println();
            }
            printRootToLeaf(root.left , path);
            printRootToLeaf(root.right , path);
        }
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        Node.printRootToLeaf(root, new ArrayList<>());
    }
}
