package Tree;

public class kthleveltraversal {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    private static int index = -1;

    public static Node buildTree(int[] nodes) {
        index++;
        if (index >= nodes.length || nodes[index] == -1) {
            return null;
        }
        Node root = new Node(nodes[index]);
        root.left = buildTree(nodes);
        root.right = buildTree(nodes);
        return root;
    }

    // public static void printKthLevel(Node root, int k) {
    //     if (root == null || k < 1) {
    //         return;
    //     }
    //     Queue<Node> queue = new LinkedList<>();
    //     queue.add(root);
    //     int level = 1;

    //     while (!queue.isEmpty()) {
    //         int size = queue.size();
    //         if (level == k) {
    //             for (int i = 0; i < size; i++) {
    //                 Node node = queue.remove();
    //                 System.out.print(node.data + " ");
    //             }
    //             System.out.println();
    //             return;
    //         }
    //         for (int i = 0; i < size; i++) {
    //             Node node = queue.remove();
    //             if (node.left != null) {
    //                 queue.add(node.left);
    //             }
    //             if (node.right != null) {
    //                 queue.add(node.right);
    //             }
    //         }
    //         level++;
    //     }
    //     System.out.println("No nodes at level " + k);
    // }

    public static void kthlevel(Node root, int level , int k ){
        if(root == null){
            return;
        }
        if(level == k){
            System.out.print(root.data + " ");
            return;
        }
        kthlevel(root.left, level + 1, k);
        kthlevel(root.right, level + 1, k);
    }
        

    public static void main(String[] args) {
        int[] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        Node root = buildTree(nodes);
        int k = 3;
        System.out.println("Tree level " + k + ":");
        // printKthLevel(root, k);
        kthlevel(root, 1, k);
    }
}

