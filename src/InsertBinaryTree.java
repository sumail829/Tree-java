import java.util.*;

class InsertBinaryTree{
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;
        }

    }
    static Node insertIntoBST(Node root, int val) {

        if(root==null){
            return new Node(val);
        }

        if(val<root.data){
            root.left = insertIntoBST(root.left, val);
        }
        else if (val > root.data) {
            root.right = insertIntoBST(root.right, val);
        }

        return root;


    }
    static void inorder(Node root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(40);
        root.left = new Node(23);
        root.left.left = new Node(19);
        root.left.right = new Node(33);
        root.right = new Node(44);
        root.right.left = new Node(41);
        root.right.right = new Node(45);

        System.out.println("Before insertion:");
        inorder(root);

        root = insertIntoBST(root, 30);

        System.out.println("\nAfter insertion:");
        inorder(root);
    }

}