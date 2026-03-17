public class Node {
    int data;
    Node left = null;
    Node right = null;
    Node root = null;
    public Node() {
    }
    public Node(int data) {
        this.data = data;
    }
    public Node(int data, Node left, Node right) {
        this.data = data;
        this.left = left;
        this.right = right;
    }
    public boolean isEmpty() {
        if (root == null) {
            return true;
        } else {
            return false;
        }
    }
    public void add(int data) {
        if (isEmpty() == true) {
            // adding to an empty tree
            root = new Node (data);
            System.out.println("New Node Root " + data);
        } else {
            // adding to the end of an existing tree
            Node current = root;
            while (true) {
                if (current.data == data) {
                    System.out.println("Duplicate found, data not inserted");
                    return;
                }
                if (current.data < data) { // if bigger
                    if (current.right == null) { // if right is empty
                        current.right = new Node(data); // insert to the right
                        System.out.println("Node Inserted Right " + data);
                        return;
                    } else {
                        current = current.right; // traverse right
                    }
                } else { // if smaller
                    if (current.left == null) { // if left is empty
                        current.left = new Node(data); // insert to the left
                        System.out.println("Node Inserted Left " + data);
                        return;
                    } else {
                        current = current.left; // traverse left
                    }
                }
            }
        }
    }
}
