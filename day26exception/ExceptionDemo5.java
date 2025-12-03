package day26exception;

public class ExceptionDemo5 {

	public static void main(String[] args) {
		System.out.println("main-start");
		
		String S=null;
		try {
	    System.out.println("try-start");
		System.out.println(S.toLowerCase());
		System.out.println("try-end");
		}
		catch(NullPointerException e) {
			System.out.println("catch-block");
		}
		System.out.println("main-end");

	}

}
