package Tree;

public class Mergetowtree {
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
    public static Node buildTree(int nodes[]){
        return buildTreeHelper(nodes, new int[]{-1});
    }
    private static Node buildTreeHelper(int[] nodes, int[] index) {
        index[0]++;
        if (index[0] >= nodes.length || nodes[index[0]] == -1) 
            return null;
        Node newNode = new Node(nodes[index[0]]);
        newNode.left = buildTreeHelper(nodes, index);
        newNode.right = buildTreeHelper(nodes, index);
        return newNode;
    }
    public static Node mergeTrees(Node root1, Node root2){
        if(root1 == null){
            return root2;
        }
        if(root2 == null){
            return root1;
        }
        root1.data += root2.data;
        root1.left = mergeTrees(root1.left, root2.left);
        root1.right = mergeTrees(root1.right, root2.right);
        return root1;
    }
    public static void preOrder(Node root){
        if(root == null){
            return;
        }
        System.out.print(root.data + " ");                  
        preOrder(root.left);
        preOrder(root.right);
    }
    public static void main(String[] args) {
        int nodes1[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, -1};
        int nodes2[] = {6, 7, -1, -1, 8, -1, -1};
        Node root1 = buildTree(nodes1);
        Node root2 = buildTree(nodes2);
        Node mergedRoot = mergeTrees(root1, root2);
        System.out.println("Merged Tree Preorder Traversal:");
        preOrder(mergedRoot);
    }
}
