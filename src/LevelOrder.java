import java.util.*;

//When to use BFS: Level-order traversal, shortest path in an unweighted graph, and finding nodes at a particular tree depth.
class LevelOrder{
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;
        }
    }

    static List<List<Integer>> levelOrder(Node root) {

        List<List<Integer>> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                Node current = queue.poll();
                level.add(current.data);
                if (current.left != null) {
                    queue.offer(current.left);
                }
                if (current.right != null) {
                    queue.offer(current.right);
                }
            }
            result.add(level);
        }
        System.out.println(result);
        return result;
    }

    public static void main(String[] args){
        Node root=new Node(40);
        root.left=new Node(35);
        root.right=new Node(33);
        root.left.left=new Node(34);
        root.left.right=new Node(20);
        root.right.left=new Node(11);
        root.left.left.left=new Node(16);

        levelOrder(root);
    }
}