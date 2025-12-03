package day28throw;

public class Exam3 {

	public static void main(String[] args) {
		Example3 e=new Example3();
		
		try {
			int result=e.Example3Exception(10, 2);
			System.out.println("result="+result);
		}
		catch(ArithmeticException r) {
			
			System.out.println("caught exception ="+r.getMessage());
		}
		

	}

}
