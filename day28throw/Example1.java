package day28throw;

public class Example1 {
	
    public static void main(String[] args) {
        String str = null;

        try {
            if (str == null) {
                
                throw new NullPointerException("Try Block");
            }

            
            System.out.println(str.length());

        } 
        catch (NullPointerException e) {
        	
            System.out.println("Catch Block=" + e.getMessage());
        }

        System.out.println("Throw Example");
    }

}
