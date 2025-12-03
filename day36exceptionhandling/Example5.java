package day36exceptionhandling;

public class Example5 {

	public static void main(String[] args) {
//4.....Write a Java program to demonstrate NumberFormatException when converting a string to an integer.
		
		System.out.println("Main-method");
		String numberstr= "123abc";

		try {
       int number= Integer.parseInt(numberstr);
       
       System.out.println("Converted number="+number);
       
		}
		catch(NumberFormatException e) {
			System.out.println("Number Formate Exception occured");
			
			System.out.println("Reason="+e.getMessage());
			
		}
		System.out.println("Progran contiune after the execution");

	}

}
