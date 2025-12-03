package day36exceptionhandling;

public class Exampl4 {

	public static void main(String[] args) {
//5.....Write a Java program using try-catch-finally to show the execution of the finally block. 
		
       System.out.println("Starts-main");
       try {
    	   System.out.println("try-block");
    	   int x=10/5;
    	   System.out.println(x);
       }
       catch(ArithmeticException e) {
    	   System.out.println("catch-block");
       }
       finally {
    	   System.out.println("Finally-block");
       }
       System.out.println("End-main");
	}

}
