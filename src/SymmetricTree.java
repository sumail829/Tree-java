import java.util.*;

class SymmetricTree{
    static class Node{
        int data;
        Node left;
        Node right;


        public Node(int data){
            this.data=data;
        }
    }
    static boolean isSymmetric(Node root){
        if(root==null){
            return true;
        }

        return isMirror(root.left,root.right);
    }
    static boolean isMirror(Node left,Node right){
        if(left==null && right==null){
            return true;

        }

        if(left==null || right==null){
            return false;
        }

        if(left.data!=right.data){
            return false;
        }

        return isMirror(left.left,right.right) && isMirror(left.right,right.left);
    }

    public static void main(String[] args){
        Node root=new Node(40);
        root.left=new Node(43);
        root.left.left=new Node(23);
        root.left.right=new Node(34);
        root.right=new Node(43);
        root.right.left=new Node(34);
        root.right.right=new Node (23);

        System.out.print(isSymmetric(root));

    }
}