package day26exception;

public class FinallyBlock {

	public static void main(String[] args) {
		System.out.println("Main-start");
      try {
    	  int x=10/10;
      }
      finally {
    	  System.out.println("Finally-Block");
      }
      System.out.println("Main-End");
	}

}
