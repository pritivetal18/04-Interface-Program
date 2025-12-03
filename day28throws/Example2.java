package day28throws;

public class Example2 {
	

	public static void riskyMethod() throws Exception {
        System.out.println("Inside riskyMethod...");
        
        throw new Exception("Something went wrong!");
    }

    public static void main(String[] args) {
        try {
            riskyMethod();  
        } 
        catch (Exception e) {
            System.out.println("Caught Exception: " + e.getMessage());

        }

      }
	}


