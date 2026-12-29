
class DeleteBinaryTree {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    // Find the smallest node in a subtree
    static Node findMin(Node root) {

        while (root.left != null) {
            root = root.left;
        }

        return root;
    }

    // Delete a node from BST
    static Node deleteNode(Node root, int key) {

        // Case 1: Node doesn't exist
        if (root == null) {
            return null;
        }

        // Search for the node
        if (key < root.data) {
            root.left = deleteNode(root.left, key);
        }
        else if (key > root.data) {
            root.right = deleteNode(root.right, key);
        }

        // We found the node
        else {

            // Case 2: No left child
            if (root.left == null) {
                return root.right;
            }

            // Case 3: No right child
            else if (root.right == null) {
                return root.left;
            }

            // Case 4: Two children
            Node successor = findMin(root.right);

            root.data = successor.data;

            root.right = deleteNode(root.right, successor.data);
        }

        return root;
    }

    // Display using inorder traversal
    static void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(40);

        root.left = new Node(23);
        root.left.left = new Node(19);
        root.left.right = new Node(33);

        root.right = new Node(44);
        root.right.left = new Node(41);
        root.right.right = new Node(45);

        System.out.println("Before deletion:");
        inorder(root);

        root = deleteNode(root, 23);

        System.out.println("\nAfter deletion:");
        inorder(root);
    }
}
