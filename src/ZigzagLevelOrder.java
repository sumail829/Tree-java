import java.util.*;

//4. Why are we using this approach?
//We use BFS because we still need to process one level at a time.
//
//We use a Boolean variable to alternate directions.
//- Use it: Zigzag traversal, alternating level processing, and problems requiring reversed level output.
//- Don't use it: If ordinary left-to-right traversal is sufficient.
//- Time complexity: \(O(n^2)\) in the worst case with level.add(0, ...), because inserting at index zero shifts existing elements. We can optimize this to \(O(n)\) using a deque or by reversing each level.

class ZigzagLevelOrder{
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;
        }
    }
    static List<List<Integer>> zigzagLevelOrder(Node root) {

        List<List<Integer>> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        boolean leftToRight = true;

        while (!queue.isEmpty()) {

            int size = queue.size();

            List<Integer> level = new ArrayList<>();

            for (int i = 0; i < size; i++) {

                Node current = queue.poll();

                if (leftToRight) {
                    level.add(current.data);
                } else {
                    level.add(0, current.data);
                }

                if (current.left != null) {
                    queue.offer(current.left);
                }

                if (current.right != null) {
                    queue.offer(current.right);
                }
            }

            result.add(level);

            leftToRight = !leftToRight;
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

        zigzagLevelOrder(root);
    }
}