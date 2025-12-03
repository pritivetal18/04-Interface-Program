package day28throw;

public class Demo {
	public void checkeven(int number)throws OddNumbersException{
		 if (number % 2 != 0) {
	            throw new OddNumbersException("The number " + number + " is odd.");
	        } else {
	            System.out.println("The number " + number + " is even.");
	        }
	}

	public static void main(String[] args) {
		Demo d=new Demo();
		try {
			d.checkeven(17635);
		}
		catch(OddNumbersException e) {
			System.out.println("Exception caught"+e.getMessage());
		}
		

	}

}
