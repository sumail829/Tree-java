import java.util.*;

//Find the minimum depth of the tree;
//formula might be 1+Math.min(leftDepth,rightDepth)

class MinDepth {
    static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
        }
    }

    static int minDepth(Node root) {
        if (root == null) {
            return 0;
        }

        int leftDepth = minDepth(root.left);
        int rightDepth = minDepth(root.right);

        return 1 + Math.min(leftDepth, rightDepth);
    }

    public static void main(String[] args){
        Node root=new Node(30);
        root.left=new Node(20);
//        root.right=new Node(10);
        root.left.left=new Node(5);

        int result=minDepth(root);
        System.out.println("Minimum Depth: " + result);
    }

}