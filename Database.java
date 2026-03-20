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
        boolean menu = true;
        while (menu == true) { // keep menu looping
            System.out.println("What would you like to do?");
            System.out.println("1: Add to database, 2: Search databse 3: Display database in order");
            System.out.println("4: Display database in post order, 5: Display database in pre order 6: Quit Menu");
            try {
                int answer = input.nextInt();
                input.nextLine();
                switch (answer) {
                case 1: // add
                    
                    break;
                case 2: // search
                    
                    break;
                case 3: // display in order
                    
                    break;
                case 4: // display in post order
                    
                    break;
                case 5: // display in post order
                    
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
}