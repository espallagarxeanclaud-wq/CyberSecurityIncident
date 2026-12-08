public class BinarySearchTree {
    class Node {
        int incidentID;
        Node left, right;

        Node(int id) {
            incidentID = id;
        }
    }

    Node root;

    public void insert(int id) {
        root = insertNode(root, id);
    }

    private Node insertNode(Node root, int id) {
        if (root == null) {
            return new Node(id);
        }

        if (id < root.incidentID) {
            root.left = insertNode(root.left, id);
        } else if (id > root.incidentID) {
            root.right = insertNode(root.right, id);
        }

        return root;
    }

    public boolean search(int id) {
        Node current = root;

        while (current != null) {
            if (id == current.incidentID) {
                return true;
            } else if (id < current.incidentID) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return false;
    }
}
