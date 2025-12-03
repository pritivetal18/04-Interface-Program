package day28throw;

public class Exam8 {
	
	  public static void checkString(String input) throws Example8{
		  
        if (input == null || input.trim().isEmpty()) {
        	
            throw new Example8("Input string is empty");
        }
        else {
            System.out.println("Valid input= " + input);
        }
    }

    public static void main(String[] args) {
        try {
            checkString("");  
        } 
        catch (Example8 e) {
        	
            System.out.println("Caught Exception= " + e.getMessage());
        }
    }


	

	}


