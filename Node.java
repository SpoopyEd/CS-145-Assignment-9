// Eduardo Aguilera
// CS145
// 3/16/26
// Assignment 9, create a database using a binary search tree
// Node holds employeeNumber representing employee data: 
// Employee Number, name, job position

import java.security.SecureRandom;

public class Node {
    private static final SecureRandom randomNumbers = new SecureRandom();
    int employeeNumber;
    String name;
    String position;
    Node left = null;
    Node right = null;
    Node root = null;
    public Node() {
        //employeeNumber = randomNumbers.nextInt(100);
    }
    public Node(String name, String position) {
        employeeNumber = randomNumbers.nextInt(100);
        this.name = name;
        this.position = position;
    }
    public Node(String name, String position, Node left, Node right) {
        employeeNumber = randomNumbers.nextInt(100);
        this.name = name;
        this.position = position;
        this.left = left;
        this.right = right;
    }
    public Node(int employeeNumber, String name, String position) { // test, set employee number
        this.employeeNumber = employeeNumber;
        this.name = name;
        this.position = position;
    }
    public Node(int employeeNumber, String name, String position, Node left, Node right) { // test, set employee number
        this.employeeNumber = employeeNumber;
        this.name = name;
        this.position = position;
        this.left = left;
        this.right = right;
    }

    public boolean isEmpty() { // needed?
        if (root == null) {
            return true;
        } else {
            return false;
        }
    }

    public void inOrder() { // method added for the purpose of being able to invoke the method on an object, recursion wouldn't work otherwise
        System.out.println("In Order:");
        traverseIn(root);
        System.out.println();
    }
    public void traverseIn(Node root) { // traverses and prints in order
    if (root == null) return; // if tree is empty
    traverseIn(root.left); // go left
    printNum(root); // prints information // test
    traverseIn(root.right); // go right
    // code uses recursion to traverse in order
    }

    public void preOrder() { // method added for the purpose of being able to invoke the method on an object, recursion wouldn't work otherwise
        System.out.println("Pre Order:");
        traversePre(root);
        System.out.println();
    }

    public void traversePre(Node root) { // traverses and prints in pre order
    if (root == null) return; // if tree is empty
    printNum(root); // prints information // test
    traversePre(root.left); // go left
    traversePre(root.right); // go right
    // code uses recursion to traverse in pre order
    }

    public void postOrder() { // method added for the purpose of being able to invoke the method on an object, recursion wouldn't work otherwise
        System.out.println("Post Order:");
        traversePost(root);
        System.out.println();
    }
    public void traversePost(Node root) { // traverses and prints in post order
    if (root == null) return; // if tree is empty
    traversePost(root.left); // go left
    traversePost(root.right); // go right
    printNum(root); // prints information // test
    // code uses recursion to traverse in post order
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
    public void searchNumber(int search) { // traverses and prints in order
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

    public void printInfo(Node root) { // prints nodes information
    if (root == null) return; // if tree is empty
    System.out.printf("Node:%nEmployee Number: %d%nName: %s%nPosition: %s%n", root.employeeNumber, root.name, root.position);
    }

    public void printNum(Node root) { // test, prints employee number
    if (root == null) return; // if tree is empty
    System.out.printf("Node:%nEmployee Number: %d%n", root.employeeNumber);
    }

    public void add(String name, String position) {
        if (isEmpty() == true) {
            // adding to an empty tree
            root = new Node (name, position);
            System.out.printf("New Root Node:%nEmployee Number: %d%nName: %s%nPosition: %s%n", root.employeeNumber, name, position);
        } else {
            // adding to the end of an existing tree
            Node current = root;
            while (true) {
                if (current.employeeNumber == employeeNumber) {
                    System.out.println("Duplicate found, employeeNumber not inserted");
                    return;
                }
                if (current.employeeNumber < employeeNumber) { // if bigger
                    if (current.right == null) { // if right is empty
                        current.right = new Node(name, position); // insert to the right
                        System.out.printf("Node Inserted Right:%nEmployee Number: %d%nName: %s%nPosition: %s%n", current.right.employeeNumber, name, position);
                        return;
                    } else {
                        current = current.right; // traverse right
                    }
                } else { // if smaller
                    if (current.left == null) { // if left is empty
                        current.left = new Node(name, position); // insert to the left
                        System.out.printf("Node Inserted Left:%nEmployee Number: %d%nName: %s%nPosition: %s%n", current.left.employeeNumber, name, position);
                        return;
                    } else {
                        current = current.left; // traverse left
                    }
                }
            }
        }
    }
    public void add(int employeeNumber, String name, String position) { // test add method, for adding with set employee number
        if (isEmpty() == true) {
            // adding to an empty tree
            root = new Node (employeeNumber, name, position);
            System.out.printf("New Root Node:%nEmployee Number: %d%nName: %s%nPosition: %s%n", root.employeeNumber, name, position);
        } else {
            // adding to the end of an existing tree
            Node current = root;
            while (true) {
                if (current.employeeNumber == employeeNumber) {
                    System.out.println("Duplicate found, employeeNumber not inserted");
                    return;
                }
                if (current.employeeNumber < employeeNumber) { // if bigger
                    if (current.right == null) { // if right is empty
                        current.right = new Node(employeeNumber, name, position); // insert to the right
                        System.out.printf("Node Inserted Right:%nEmployee Number: %d%n", current.right.employeeNumber);
                        return;
                    } else {
                        current = current.right; // traverse right
                        System.out.println("Traverse Right");
                    }
                } else { // if smaller
                    if (current.left == null) { // if left is empty
                        current.left = new Node(employeeNumber, name, position); // insert to the left
                        System.out.printf("Node Inserted Left:%nEmployee Number: %d%n", current.left.employeeNumber);
                        return;
                    } else {
                        current = current.left; // traverse left
                        System.out.println("Traverse Left");
                    }
                }
            }
        }
    }
}
