package day36exceptionhandling;

import java.util.Scanner;

public class Test2 {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        try {
            checkPassword(password);
            System.out.println("Password is valid");
        } 
        catch (InvalidPasswordException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }

    static void checkPassword(String password) throws InvalidPasswordException {
    	
        if (password.length() < 8) {
        	
            throw new InvalidPasswordException("Password must be at least 8 characters long.");
        }
    }
}

	


