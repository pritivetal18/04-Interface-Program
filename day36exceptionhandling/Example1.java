package day36exceptionhandling;

public class Example1 {
//1......Write a Java program to handle ArithmeticException when dividing a number by zero.
			
	public static void main(String[] args) {
		
		System.out.println("main-Starts");
		try {
			
			int x=10/0;
			System.out.println(x);
		}
		catch(ArithmeticException e) {
			
			System.out.println("Catch-block");
		}
		System.out.println("main-End");


	}

}
