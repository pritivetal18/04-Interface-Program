package day28throw;

public class Exam5 {
	public static void validateAge(int age)throws Example5{
		
			 if (age < 18) {
		            throw new Example5("You are underage and not eligible to vote.");
		        } else {
		            System.out.println("You are eligible to vote.");
		        }
		    }

		    public static void main(String[] args) {
		        try {
		            validateAge(16);
		            
		        } catch (Example5 e) {
		        	
		            System.out.println("Caught Exception: " + e.getMessage());
		}
		
	}


		

	}


