package day28throw;

public class Exam7 {
	
	public static void checkPalindrome(int num) throws Example7 {	
       
	int temp=num;
    int rev=0;
       
       while(num!=0) {
    	   
    	 int rem=num%10;
    	 rev=rev*10+rem;
    	 num=num/10;
       }
        if (temp!=rev) {
        	
            throw new Example7("The number is not palindrom="+temp);
        }
        else {
            System.out.println("The number is  palindrom="+temp);
        }
    }

    public static void main(String[] args) {
        try {
            checkPalindrome(153);  
        } 
        catch (Example7 e) {
        	
            System.out.println("Caught Exception: " + e.getMessage());
        }

	


	}

}
