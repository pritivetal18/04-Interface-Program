package day28throw;

public class Exam4 {
	
	 public static void checkNumber(int number) throws Example4 {
	        if (number < 0) {
	            throw new Example4("Negative numbers are not allowed.");
	        } else {
	            System.out.println("Number is valid: " + number);
	        }
	    }

	    public static void main(String[] args) {
	        try {
	            checkNumber(-5); 
	            
	        } catch (Example4 e) {
	            System.out.println("Caught Custom Exception= " + e.getMessage());
	        }

	
		

	}

}
