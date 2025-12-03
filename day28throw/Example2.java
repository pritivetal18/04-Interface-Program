package day28throw;

public class Example2 {
	
	public void negativeno(int number)throws IllegalArgumentException{
		
		System.out.println("Negativeno-start");
		
		if(number<0)
			throw new IllegalArgumentException("Number problem");
		System.out.println("Negativeno-end");
	}
	public static void main(String[] args) {
		Example2 e =new Example2();
		
		try {
			e.negativeno(-2);	
		}
		catch(IllegalArgumentException i) {
			System.out.println("Catch-Block"+ i.getMessage());
		}
		System.out.println("main-end");
		
		

	}

}
