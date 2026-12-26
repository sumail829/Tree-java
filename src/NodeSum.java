import java.util.*;

// sum of all the node 10+20+30+40
//we need to access the data of the node
//so we do root.left.data? lets see

class NodeSum{
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;
        }


    }

    static int nodeSum(Node root){

        if (root == null) {
            return 0;
        }

        int leftSum=nodeSum(root.left);
        int rightSum=nodeSum(root.right);

        return root.data+leftSum+rightSum;

    }

    public static void main(String[] args){
        Node root=new Node(50);
        root.left=new Node(40);
        root.left.left=new Node(20);
        root.left.left.left=new Node(5);
        root.right=new Node(23);
        root.right.right=new Node(44);

        int sum=nodeSum(root);
        System.out.println("The sum is:"+ sum);
    }


}