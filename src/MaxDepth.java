import java.util.*;

//find maximum  depth
//use the formulaa 1+Math.max(leftnode,rightNode)
//so we need to compare so



class MaxDepth{
    static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
        }
    }

      static int maxDepth(Node root){
        if(root==null){
            return 0;
        }

        int leftDepth=maxDepth(root.left);
        int rightDepth=maxDepth(root.right);

        return 1+Math.max(leftDepth,rightDepth);
      }
      public static void main(String[] args){
        Node root=new Node(30);
        root.left=new Node(20);
        root.right=new Node(10);

        root.left.left=new Node(5);

        int result=maxDepth(root);
          System.out.println("Maximum Depth: " + result);
      }

}