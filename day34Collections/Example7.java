package day34Collections;

import java.util.HashMap;
import java.util.Scanner;

public class Example7 {
	
//1...Library Management System: Use a HashMap to store book ID and book name. 
	//Allow user to add, remove, search, and display books using loops.
	
	 public static void main(String[] args) {
		 
		  HashMap<Integer, String> library = new HashMap<>();
	        Scanner sc = new Scanner(System.in);

	        while (true) {
	            System.out.println("\n1. Add Book  2. Remove Book  3. Search Book  4. Display Books  5. Exit");
	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();
	            sc.nextLine(); 

	            if (choice == 1) {
	                System.out.print("Enter Book ID: ");
	                int id = sc.nextInt();
	                sc.nextLine();
	                System.out.print("Enter Book Name: ");
	                String name = sc.nextLine();
	                library.put(id, name);
	                System.out.println("Book added!");
	            } 
	            else if (choice == 2) {
	                System.out.print("Enter Book ID to remove: ");
	                int id = sc.nextInt();
	                if (library.remove(id) != null)
	                    System.out.println("Book removed!");
	                else
	                    System.out.println("Book not found!");
	            } 
	            else if (choice == 3) {
	                System.out.print("Enter Book ID to search: ");
	                int id = sc.nextInt();
	                if (library.containsKey(id))
	                    System.out.println("Book Found: " + library.get(id));
	                else
	                    System.out.println("Book not found!");
	            } 
	            else if (choice == 4) {
	                System.out.println("Books in Library: " + library);
	            } 
	            else if (choice == 5) {
	                System.out.println("Exiting...");
	                break;
	            } 
	            else {
	                System.out.println("Invalid choice!");
	            }
	        }
	        
	   

	}

}
