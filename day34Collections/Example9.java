package day34Collections;

import java.util.ArrayList;
import java.util.Scanner;

public class Example9 {

	public static void main(String[] args) {
//3... Online Shopping Cart: Use an ArrayList to store items selected by a user. Allow add, remove
		//and display cart items using loops...
		
		 ArrayList<String> cart = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Item  2. Remove Item  3. Display Cart  4. Exit");
            
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); 

            if (choice == 1) { // Add...
                System.out.print("Enter item to add: ");
                String item = sc.nextLine();
                cart.add(item);
                System.out.println(item + " added to cart.");
            } 
            else if (choice == 2) { // Remove...
                System.out.print("Enter item to remove: ");
                String item = sc.nextLine();
                if (cart.remove(item)) {
                    System.out.println(item + " removed from cart.");
                } 
                else {
                    System.out.println("Item not found in cart.");
                }
            } 
            else if (choice == 3) { // Display...
                if (cart.isEmpty()) {
                    System.out.println("Cart is empty.");
                }
                else {
                    System.out.println("Items in Cart:");
                    for (String c : cart) {
                        System.out.println("- " + c);
                    }
                }
            } 
            else if (choice == 4) { // Exit....
                System.out.println("Thank you for shopping!");
                break;
            } 
            else {
                System.out.println("Invalid choice!");
            }
        }

	}

}
