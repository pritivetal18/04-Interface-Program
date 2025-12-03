package day28throws;

import java.io.IOException;

public class Example4 {
		
		 public static void readFile() throws IOException {
		        throw new IOException("File not found!");
		    }

		    public static void divideByZero() throws ArithmeticException {
		        throw new ArithmeticException("Cannot divide by zero!");
		    }
		   public static void main(String args[]) {
			   
		        try {
		            readFile();         
		            divideByZero();     
		        } catch (IOException e) {
		            System.out.println("Caught IOException: " + e.getMessage());
		        } catch (ArithmeticException e) {
		            System.out.println("Caught ArithmeticException: " + e.getMessage());
		        }

	}

}
