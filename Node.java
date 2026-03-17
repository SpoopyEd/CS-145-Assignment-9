// Eduardo Aguilera
// CS145
// 3/16/26
// Assignment 9, create a database using a binary search tree
// Node holds EmployeeNumber representing employee data: 
// Employee Number, name, job position

import java.security.SecureRandom;

public class Node {
    private static final SecureRandom randomNumbers = new SecureRandom();
    int EmployeeNumber;
    String name;
    String position;
    Node left = null;
    Node right = null;
    Node root = null;
    public Node() {
        EmployeeNumber = randomNumbers.nextInt(100);
    }
    public Node(String name, String position) {
        EmployeeNumber = randomNumbers.nextInt(100);
        this.name = name;
        this.position = position;
    }
    public Node(String name, String position, Node left, Node right) {
        EmployeeNumber = randomNumbers.nextInt(100);
        this.name = name;
        this.position = position;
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
    public void add(String name, String position) {
        if (isEmpty() == true) {
            // adding to an empty tree
            root = new Node (name, position);
            System.out.printf("New Root Node:%nEmployee Number: %d%nName: %s%nPosition: %s%n", root.EmployeeNumber, name, position);
        } else {
            // adding to the end of an existing tree
            Node current = root;
            while (true) {
                if (current.EmployeeNumber == EmployeeNumber) {
                    System.out.println("Duplicate found, EmployeeNumber not inserted");
                    return;
                }
                if (current.EmployeeNumber < EmployeeNumber) { // if bigger
                    if (current.right == null) { // if right is empty
                        current.right = new Node(name, position); // insert to the right
                        System.out.printf("Node Inserted Right:%nEmployee Number: %d%nName: %s%nPosition: %s%n", current.right.EmployeeNumber, name, position);
                        return;
                    } else {
                        current = current.right; // traverse right
                    }
                } else { // if smaller
                    if (current.left == null) { // if left is empty
                        current.left = new Node(name, position); // insert to the left
                        System.out.printf("Node Inserted Left:%nEmployee Number: %d%nName: %s%nPosition: %s%n", current.left.EmployeeNumber, name, position);
                        return;
                    } else {
                        current = current.left; // traverse left
                    }
                }
            }
        }
    }
}
