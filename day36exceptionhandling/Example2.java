package day36exceptionhandling;

//2.......Write a Java program that demonstrates ArrayIndexOutOfBoundsException.
 
public class Example2 {

	public static void main(String[] args) {
		
		System.out.println("Main -starts");
		try {
			String s = args[0];
			
			int i=Integer.parseInt(s);
			
			int x=10/i;
			
			System.out.println(x);
		}
	     catch(ArrayIndexOutOfBoundsException  e) {
	    	 
	    	 System.out.println("Catch -block");
	     }
		
		  System.out.println("Main- end");
		}
		

	}


