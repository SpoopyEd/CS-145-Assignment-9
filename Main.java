// Eduardo Aguilera
// CS145
// 3/16/26
// Assignment 9, create a database using a binary search tree
// Node holds EmployeeNumber representing employee EmployeeNumber: Employee Number, name, job position

public class Main {
    public static void main(String[] args) {
        Node tree = new Node();
        tree.add(3,"Eduardo", "Warehouse");
        tree.add(4,"Greg", "Sales");
        tree.add(6,"Rowley", "Geek Squad");
        tree.add(1,"Eduardo", "Warehouse");
        tree.add(5,"Greg", "Sales");
        tree.add(2,"Rowley", "Geek Squad");
        tree.inOrder();
        tree.preOrder();
        tree.postOrder(); 
    }
}