import java.util.*;

//find the maximum and minimum value from given binary tree

class MaxMinBinary{
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;
        }
    }

    static int findMax(Node root) {

        if (root == null) {
            return Integer.MIN_VALUE;
        }

        int leftMax = findMax(root.left);
        int rightMax = findMax(root.right);

        return Math.max(root.data, Math.max(leftMax, rightMax));
    }
    static int findMin(Node root) {

        if (root == null) {
            return Integer.MAX_VALUE;
        }

        int leftMin = findMin(root.left);
        int rightMin = findMin(root.right);

        return Math.min(root.data, Math.min(leftMin, rightMin));
    }
    public static void main(String[] args) {

        Node root = new Node(10);

        root.left = new Node(20);
        root.right = new Node(5);

        root.left.left = new Node(40);
        root.left.right = new Node(50);

        root.right.right = new Node(2);

        System.out.println("Maximum: " + findMax(root));
        System.out.println("Minimum: " + findMin(root));
    }


}