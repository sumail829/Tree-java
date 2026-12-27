import java.util.*;

//left->right->root
//- Use it: When children must be processed before their parent.
//- Example: Deleting a tree safely, calculating directory sizes, and evaluating expression trees.
//- Don't use it: When you need to process the parent before its children; preorder is more suitable.
//All three traversals take \(O(n)\) time and \(O(h)\) recursive stack space.
class PostorderTraversal{
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;

        }

    }

    static void postorder(Node root){
        if (root == null) {
            return;
        }

        postorder(root.left);
        postorder(root.right);
        System.out.println(root.data);
    }

    public static void main(String[] args){
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);

        postorder(root);
    }
}