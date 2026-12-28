import java.util.*;

//A node is called a good node if there is no node with a greater value than it on the path from the root to that node.
//          3
//        /   \
//       1     4
//      /     / \
//     3     1   5
//- 3 → Good. It's the root.
//- 1 → Good? No. Its ancestor 3 is greater.
//- 4 → Good. It's greater than 3.
//- 3 (left child of 1) → Not good. Its ancestor 3 is equal, not greater. So it IS good.
//- 1 (left child of 4) → Not good. Its ancestor 4 is greater.
//- 5 → Good. It's greater than all its ancestors.

class GoodNodeBt{
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    static int goodNodes(Node root) {
        return countGood(root, Integer.MIN_VALUE);
    }

    static int countGood(Node root, int maxSoFar) {

        if (root == null) {
            return 0;
        }

        int count = 0;

        if (root.data >= maxSoFar) {
            count = 1;
        }

        maxSoFar = Math.max(maxSoFar, root.data);

        int left = countGood(root.left, maxSoFar);
        int right = countGood(root.right, maxSoFar);

        return count + left + right;
    }
    public static void main(String[] args){
        Node root=new Node(40);
        root.left=new Node(43);
        root.left.left=new Node(23);
        root.left.right=new Node(21);
        root.right=new Node(32);
        root.right.left=new Node(34);
        root.right.right=new Node (44);

        System.out.println(goodNodes(root));
    }
}