package day28throws;

public class Example {

	public static void main(String[] args) {
		
		int numerator=10;
		int denominator=0;
		try {
			int result=numerator/denominator;
			System.out.println("result="+result);
		}
		catch(ArithmeticException e) {
			System.out.println("Exception caught="+e.getMessage());
		}
		System.out.println("It is Arithmatic Exception");

	}

}
