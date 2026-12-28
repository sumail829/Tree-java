import java.util.*;

class BalancedBinaryTree{
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;
        }

    }

    static boolean isBalanced(Node root){
        if(root==null){
            return true;
        }

        int leftHeight=height(root.left);
        int rightHeight=height(root.right);

        if(Math.abs(leftHeight-rightHeight)>1){
            return false;
        }
            return isBalanced(root.left) && isBalanced(root.right);
    }

    static int height(Node root){
        if(root==null){
            return 0;
        }

        return 1+ Math.max(height(root.left),height((root.right)));
    }

    public static void main(String[] args){
        Node root=new Node(40);
        root.left=new Node(43);
        root.left.left=new Node(23);
        root.left.right=new Node(21);
        root.right=new Node(32);
        root.right.left=new Node(34);
        root.right.right=new Node (44);

        System.out.print(isBalanced(root));

    }
}