import java.util.*;

class BinarySearchTree{
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;
        }
    }

    static Node searchBST(Node root, int val) {

        if(root==null){
            return null;
        }

        if (root.data == val) {
            return root;
        }

        if (val < root.data) {
            return searchBST(root.left, val);
        }

        return searchBST(root.right, val);


    }

    public static void main(String[] args){
        Node root=new Node(40);
        root.left=new Node(23);
        root.left.left=new Node(19);
        root.left.right=new Node(33);
        root.right=new Node(44);
        root.right.left=new Node(41);
        root.right.right=new Node (45);

        Node result = searchBST(root, 50);

        if (result != null) {
            System.out.println(result.data);
        } else {
            System.out.println("Not found");
        }



    }
}