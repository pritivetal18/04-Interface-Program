package day26exception;

public class Multiplecatchblock {

	public static void main(String[] args) {
		System.out.println("main-start");
	try {
		String s=args[0];
		int i=Integer.parseInt(s);
		int x=10/i;
		System.out.println(x);
	}
     catch(ArrayIndexOutOfBoundsException  e) {
    	 System.out.println("ArrayIndexOutOfBoundsException  e");
     }
	catch(NumberFormatException e) {
		System.out.println("NumberFormateException e");
	}
	catch(ArithmeticException e ) {
		System.out.println("ArithmeticException e");
	}
	System.out.println("main-end");
	
	}

}
