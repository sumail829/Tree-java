import java.util.*;

// first make the left and right node count ie make left and rightnode
//add all 1+leftnode+rightnode here 1 is the root


class CountNode{
    static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
        }
    }

    static int countNode(Node root){
        if(root==null){
            return 0;
        }

        int leftNode=countNode(root.left);
        int rightNode=countNode(root.right);

        return 1+leftNode+rightNode;





    }

    public static void main(String[] args){
        Node root=new Node(50);
        root.left=new Node(40);
        root.left.left=new Node(20);
        root.left.left.left=new Node(5);
        root.right=new Node(23);
        root.right.right=new Node(44);

        int count=countNode(root);
        System.out.println("Total count:"+ count);



    }




}