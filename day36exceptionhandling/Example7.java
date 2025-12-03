package day36exceptionhandling;

public class Example7 {

	public static void main(String[] args) {
		
//7.......Create a Java program to demonstrate nested try-catch blocks.
		 try {
	            
	            int[] numbers = {10, 20, 30};

	            try {
	                
	                System.out.println("Accessing element at index 5: " + numbers[5]);
	            }  
	            catch (ArrayIndexOutOfBoundsException e) {
	                System.out.println("Inner Catch 1: " + e);
	            }

	            try {
	                
	                int result = numbers[1] / 0;
	                System.out.println("Result: " + result);
	            } 
	            catch (ArithmeticException e) {
	                System.out.println("Inner Catch 2: " + e);
	            }

	        } 
		 catch (Exception e) {
	            
	            System.out.println("Outer Catch: " + e);
	        }

	        System.out.println("Program continues after handling exceptions.");
	    }
	

	}


