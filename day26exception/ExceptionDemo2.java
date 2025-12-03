package day26exception;

public class ExceptionDemo2 {

	public static void main(String[] args) {
		System.out.println("main-start");
		int a=10;
		
		try {
		int x=a/0;
		System.out.println(x);
		}
		catch(ArithmeticException e) {
			System.out.println("catch-block");
		}
		System.out.println("main-end");
		}
	}


