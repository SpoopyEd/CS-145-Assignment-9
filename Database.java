// Eduardo Aguilera
// CS145
// 3/16/26
// Assignment 9, create a database using a binary search tree
// Database class that houses database management methods

import java.util.Scanner;

public class Database {
    public static Scanner input = new Scanner(System.in);  // create a Scanner object
    public static void userMenu() {
        Node tree = new Node();
        // starter database
        tree.add(3,"Eduardo", "Warehouse");
        tree.add(4,"Greg", "Sales");
        tree.add(6,"Rowley", "Geek Squad");
        tree.add(1,"Rodrick", "Warehouse");
        tree.add(5,"Susan", "Sales");
        tree.add(2,"Manny", "Geek Squad");
        boolean menu = true;
        while (menu == true) { // keep menu looping
            System.out.println("What would you like to do?");
            System.out.println("1: Add to database, 2: Search database 3: Display database in order");
            System.out.println("4: Display database in pre order, 5: Display database in post order 6: Quit Menu");
            try {
                int answer = input.nextInt();
                input.nextLine();
                switch (answer) {
                case 1: // add
                    tree = addPrompt(tree);
                    break;
                case 2: // search
                    searchPrompt(tree);
                    break;
                case 3: // display in order
                    tree.inOrder();
                    break;
                case 4: // display in pre order
                    tree.preOrder();
                    break;
                case 5: // display in post order
                    tree.postOrder();
                    break;
                case 6: // quit
                    menu = false;
                    break;
                default:
                    System.out.println("Not an option, try again");
                    break;
                }
            } catch (Exception e) {
                System.out.println("Invalid input, digit answers only");
                input.nextLine(); // clears input
            }
        }
    }
    // prompts
    public static Node addPrompt(Node tree) { // prompt for adding employee
        System.out.print("What is the employee number of the new employee?: ");
        int employeeNumber = input.nextInt();
        input.nextLine(); // clears input
        System.out.print("What is the name of the new employee?: ");
        String name = input.nextLine();
        System.out.print("What is the position of the new employee?: ");
        String position = input.nextLine();
        tree.add(employeeNumber, name, position);
        return tree;
    }
    public static void searchPrompt(Node tree) { // prompt for searching for an employee
        boolean menu = true;
        while (menu == true) { // keep menu looping
            System.out.println("What would you like to search for?");
            System.out.println("1: Employee Number, 2: Name or Position, 3: Quit Menu");
            try {
                int answer = input.nextInt();
                input.nextLine(); // clears input
                switch (answer) {
                case 1: // number
                    System.out.println("What employee number would you like to search for?");
                    int number = input.nextInt();
                    input.nextLine();
                    tree.searchNumber(number);
                    break;
                case 2: // name or position
                    System.out.println("What is the name or position you'd like to search for?");
                    String search = input.nextLine();
                    tree.searchFor(search);
                    break;
                case 3:
                    menu = false;
                    break;
                default:
                    System.out.println("Not an option, try again");
                    break;
                }
            } catch (Exception e) {
                System.out.println("Invalid input, digit answers only");
                input.nextLine(); // clears input
            }
        }
    }
}