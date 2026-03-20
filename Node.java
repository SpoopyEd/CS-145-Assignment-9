// Eduardo Aguilera
// CS145
// 3/16/26
// Assignment 9, create a database using a binary search tree
// Node holds data representing employee data: 
// employee number, name, job position
// originally planned for random number but set number is better for demonstration
// actual database would likely increment or use random numbers

public class Node {
    int employeeNumber;
    String name;
    String position;
    Node left = null;
    Node right = null;
    Node root = null;
    // contructors
    public Node() {
    }
    public Node(int employeeNumber, String name, String position) {
        this.employeeNumber = employeeNumber;
        this.name = name;
        this.position = position;
    }
    // methods
    public void add(int employeeNumber, String name, String position) { // adds employee with attributes given
        if (root == null) {
            // adding to an empty tree
            root = new Node (employeeNumber, name, position);
            System.out.println("New Root Node Added");
            printInfo(root);
        } else {
            // adding to the end of an existing tree
            Node current = root;
            while (true) {
                if (current.employeeNumber == employeeNumber) {
                    System.out.println("Duplicate found, Employee not added");
                    return;
                }
                if (current.employeeNumber < employeeNumber) { // if bigger
                    if (current.right == null) { // if right is empty
                        current.right = new Node(employeeNumber, name, position); // insert to the right
                        System.out.println("New Node Added");
                        printInfo(current.right);
                        return;
                    } else {
                        current = current.right; // traverse right
                    }
                } else { // if smaller
                    if (current.left == null) { // if left is empty
                        current.left = new Node(employeeNumber, name, position); // insert to the left
                        System.out.println("New Node Added");
                        printInfo(current.left);
                        return;
                    } else {
                        current = current.left; // traverse left
                    }
                }
            }
        }
    }
    public void printInfo(Node root) { // prints nodes information
    if (root == null) return; // if tree is empty
    System.out.printf("Employee Number: %d%nName: %s%nPosition: %s%n", root.employeeNumber, root.name, root.position);
    }
    public void searchFor(String search) { // method added for the purpose of being able to invoke the method on an object, recursion wouldn't work otherwise
        search(root, search);
    }
    public void search(Node root, String search) { // traverses and prints in order
        if (root == null) return; // if tree is empty
        if (search.equals(root.name) || search.equals(root.position)) { // if search matches name or position
            printInfo(root); // display info
        }
        search(root.left, search);
        search(root.right, search);
        // code uses recursion to traverse in order
    }
    public void searchNumber(int search) { // searches for employee number given
        if (root == null) return; // if tree is empty
        Node current = root;
        while (true) {
            if (current.employeeNumber == search) { // if number matches
                System.out.println("Match Found:");
                printInfo(current);
                return;
            }
            if (current.employeeNumber < search) { // if bigger
                if (current.right == null) { // if right is empty
                    System.out.println("No matches found");
                    return;
                } else {
                    current = current.right; // traverse right
                }
            } else { // if smaller
                if (current.left == null) { // if left is empty
                    System.out.println("No matches found");
                    return;
                } else {
                    current = current.left; // traverse left
                }
            }
        }
    }
    // traversals
    // in order
    public void inOrder() { // method added for the purpose of being able to invoke the method on an object, recursion wouldn't work otherwise
        System.out.println("In Order:");
        traverseIn(root);
        System.out.println();
    }
    public void traverseIn(Node root) { // traverses and prints in order
    if (root == null) return; // if tree is empty
    traverseIn(root.left); // go left
    printInfo(root); // prints information
    traverseIn(root.right); // go right
    // code uses recursion to traverse in order
    }
    // pre order
    public void preOrder() { // method added for the purpose of being able to invoke the method on an object, recursion wouldn't work otherwise
        System.out.println("Pre Order:");
        traversePre(root);
        System.out.println();
    }
    public void traversePre(Node root) { // traverses and prints in pre order
    if (root == null) return; // if tree is empty
    printInfo(root); // prints information
    traversePre(root.left); // go left
    traversePre(root.right); // go right
    // code uses recursion to traverse in pre order
    }
    // post order
    public void postOrder() { // method added for the purpose of being able to invoke the method on an object, recursion wouldn't work otherwise
        System.out.println("Post Order:");
        traversePost(root);
        System.out.println();
    }
    public void traversePost(Node root) { // traverses and prints in post order
    if (root == null) return; // if tree is empty
    traversePost(root.left); // go left
    traversePost(root.right); // go right
    printInfo(root); // prints information
    // code uses recursion to traverse in post order
    }
}
