package day36exceptionhandling;

public class Example6 {

	public static void main(String[] args) {
//6.....Write a Java program that uses multiple catch blocks (e.g., ArithmeticException, NullPointerException). 
		
	  System.out.println("main start");
	  
	  try {
		  String str= args[0];
		  
		  int x=Integer.parseInt(str);
		  
		  int num =100/x;
		  
		  System.out.println(x);
		  
		  System.out.println(num);
		  
	  }
	  catch(ArrayIndexOutOfBoundsException e) {
		  System.out.println("Enter the input value");
	  }
	  catch(NumberFormatException e) {
		  System.out.println("Enter a number here");
	  }
	  catch(ArithmeticException e) {
		  System.out.println("Enter a non-zero value");
	  }
	  catch(Exception e) {
		  System.out.println("catch-block");
	  }
	  finally {
		  System.out.println("finally-block");
	  }
	  System.out.println("main-end");

	}

}
