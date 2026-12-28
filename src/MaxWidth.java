import java.util.*;

//similar to levelorder

//1. Queue
//2. A way to store each node's index.
//3. A variable to track maximum width.
//             1          index 0
//           /   \
//          3     2       index 0, 1
//         / \   / \
//        5   3  x   9    index 0, 1, 2, 3
//We assign indexes using these rules:
//- Left child: 2 * index
//- Right child: 2 * index + 1
//For example, node 3 at index 0:
//- Left child 5 gets index 0.
//- Right child 3 gets index 1.
//Node 2 at index 1:
//- Left child gets index 2.
//- Right child 9 gets index 3.
//width = rightIndex - leftIndex + 1


class MaxWidth{
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;
        }
    }
    static class Pair {
        Node node;
        long index;

        Pair(Node node, long index) {
            this.node = node;
            this.index = index;
        }
    }

    static int widthOfBinaryTree(Node root) {
        if (root == null) {
            return 0;
        }
        Queue<Pair> queue = new LinkedList<>();

//        Pair firstPair = new Pair(root, 0);
//
//        queue.offer(firstPair);
        queue.offer(new Pair(root, 0));
        int maxWidth = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            long minIndex = queue.peek().index;
            long first = 0;
            long last = 0;
            for (int i = 0; i < size; i++) {
                Pair current = queue.poll();
                long index = current.index - minIndex;
                if (i == 0) {
                    first = index;
                }
                if (i == size - 1) {
                    last = index;
                }
                if (current.node.left != null) {
                    queue.offer(
                            new Pair(current.node.left, 2 * index)
                    );
                }
                if (current.node.right != null) {
                    queue.offer(
                            new Pair(current.node.right, 2 * index + 1)
                    );
                }
            }
            int width = (int) (last - first + 1);
            maxWidth = Math.max(maxWidth, width);
        }
        return maxWidth;
    }
    public static void main(String[] args){
        Node root=new Node(40);
        root.left=new Node(43);
        root.left.left=new Node(23);
        root.left.right=new Node(21);
        root.right=new Node(32);
        root.right.left=new Node(34);
        root.right.right=new Node (44);
    System.out.println(widthOfBinaryTree(root));
    }
}