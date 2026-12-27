import java.util.*;
//so first leftchild->root->rightchild
//Inorder instead: When you want sorted values from a Binary Search Tree.

class InorderTraversal{
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;
        }
    }

    static void inorder(Node root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.println(root.data);
        inorder(root.right);
    }
    public static void main(String[] args){
        Node root=new Node(50);
        root.left=new Node(40);
        root.left.left=new Node(30);
        root.left.right=new Node(14);
        root.right=new Node(20);
        root.right.left=new Node(10);
        inorder(root);
    }
}