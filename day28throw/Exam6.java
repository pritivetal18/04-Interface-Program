package day28throw;

public class Exam6 {
	
	 public static void accessElement(int[] arr, int index) throws Example6 {
        if (index < 0 || index >= arr.length) {
        	
            throw new Example6("Invalid array index= " + index);
        } 
        else {
            System.out.println("Element at index " + index + "= " + arr[index]);
        }
    
	 }
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        try {
            accessElement(numbers, 5); 
            
        } 
        catch (Example6 e) {
            System.out.println("Caught Exception: " + e.getMessage());
		
        }
	}

}
