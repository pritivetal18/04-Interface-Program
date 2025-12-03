package day26exception;

public class ExceptionDemo6 {

	public static void main(String[] args) {
	  System.out.println("main-start");
	  String S=null;
	  try {
		  System.out.println("try-start");
		  System.out.println(S.toLowerCase());
		  System.out.println("try-end");
	  }
	  catch(Exception e) {
		  System.out.println("catch-block");
	  }
	  finally {
		  System.out.println("finally-block");
	  }
	  
	  

	}

}
