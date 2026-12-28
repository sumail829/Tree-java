import java.util.*;

//class DiameterofBt{
//    static class Node{
//        int data;
//        Node left;
//        Node right;
//
//        public Node(int data){
//            this.data=data;
//        }
//    }
//    static int diameterOfBinaryTree(Node root) {
//        if(root ==null){
//            return 0;
//        }
//        int leftNode=maxDepth(root.left);
//        int rightNode=maxDepth(root.right);
//
//        int currentDiameter=leftNode+rightNode;
//
//        int leftDiameter = diameterOfBinaryTree(root.left);
//        int rightDiameter = diameterOfBinaryTree(root.right);
//        return Math.max(
//                currentDiameter,
//                Math.max(leftDiameter, rightDiameter)
//        );
//    }
//
//    static int maxDepth(Node root){
//        if(root==null){
//            return 0;
//        }
//
//        int leftDepth=maxDepth(root.left);
//        int rightDepth=maxDepth(root.right);
//
//        return 1+Math.max(leftDepth, rightDepth);
//    }

    class DiameterofBt {

        static class Node {
            int data;
            Node left;
            Node right;

            Node(int data) {
                this.data = data;
            }
        }

        static int diameter = 0;

        static int diameterOfBinaryTree(Node root) {
            diameter = 0;
            height(root);
            return diameter;
        }

        static int height(Node root) {

            if (root == null) {
                return 0;
            }

            int leftHeight = height(root.left);
            int rightHeight = height(root.right);
            System.out.println(leftHeight);
            System.out.println(rightHeight);

            // Calculate diameter passing through current node
            diameter = Math.max(diameter, leftHeight + rightHeight);

            // Return height to the parent node
            return 1 + Math.max(leftHeight, rightHeight);
        }
        public static void main(String[] args){
            Node root=new Node(40);
            root.left=new Node(43);
//            root.left.left=new Node(23);
//            root.left.right=new Node(21);
            root.right=new Node(32);
//            root.right.left=new Node(34);
//            root.right.right=new Node (44);
            System.out.print(diameterOfBinaryTree(root));
        }
    }
