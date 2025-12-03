package day26exception;

public class Test {

	public static void main(String[] args) {
		System.out.println("main -start");
	     try {
			 int x=10/0;
	     }
         catch(ArithmeticException e) {
			System.out.println("It is Arithmetic Exception");
         }
            System.out.println("main-end");
	}

}
