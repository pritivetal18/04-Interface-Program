package day26exception;

public class Test1 {

	public static void main(String[] args) {
		try {
			System.out.println("try-start");
			int a=10/0;
		
		System.out.println("try-end");
		}
		catch(ArithmeticException e) {
			System.out.println("catch-block");
		}
        finally {
        	System.out.println("finally-block");
        }
		System.out.println("Main-end");
	}

}
