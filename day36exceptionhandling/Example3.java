package day36exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Example3 {

	public static void main(String[] args) {
		
//3....Create a Java program that reads a number from the user and handles InputMismatchException.
      
		 Scanner sc = new Scanner(System.in);

	        try {
	            System.out.print("Enter a number= ");
	            int num = sc.nextInt(); 
	            
	            System.out.println("Entered number is= " + num);
	        } 
	        catch (InputMismatchException e) {
	        	
	            System.out.println("Invalid input Please enter a valid integer");
	        } 
	        finally {
	            sc.close(); 
	            System.out.println("Program finished");
	        }
	}

}
