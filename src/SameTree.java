import java.util.*;

// find wheather the tree are equal or not

class SameTree{
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;
        }
    }

    static boolean isSameTree(Node p, Node q) {

        // Case 1: Both nodes are null
        if(p==null && q==null){
            return true;
        }

        // Case 2: Only one node is null
        if(p==null || q==null){
            System.out.println("Not same");
           return false;
        }
        // Case 3: Compare their values
        if(p.data!=q.data){
            return false;
        }
       return isSameTree(p.left,q.left) && isSameTree(p.right,q.right);
    }
    public static void main(String[] args) {

        Node p = new Node(10);
        p.left = new Node(20);
        p.right = new Node(30);

        Node q = new Node(10);
        q.left = new Node(20);
        q.right = new Node(30);

        System.out.println(isSameTree(p, q));
    }
}