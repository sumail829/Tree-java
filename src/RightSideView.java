import java.util.*;

//We already know that size tells us how many nodes are present at the current level.
//
//Here's the interesting part:
//
//The last node processed at each level is the rightmost node.
//
//Therefore, we can use:
//if (i == size - 1) {
//    result.add(current.data);
//}

class RightSideView{
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;
        }
    }

    static List<Integer> rightSideView(Node root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                Node current = queue.poll();
                if (i == size - 1) {
                    result.add(current.data);
                }
                if (current.left != null) {
                    queue.offer(current.left);
                }
                if (current.right != null) {
                    queue.offer(current.right);
                }
            }
        }
        System.out.println(result);
        return result;
    }

    public static void main(String[] args){
        Node root=new Node(40);
        root.left=new Node(43);
        root.left.left=new Node(23);
        root.left.right=new Node(21);
        root.right=new Node(32);
        root.right.left=new Node(34);
        root.right.right=new Node (44);

        rightSideView(root);
    }
}