package day2;

public class Substraction {
	
	public void sub(int a,int b) {
		int c= a-b;
		System.out.println("substraction is "+c);
	}

	public static void main(String[] args) {
		
		Substraction s=new Substraction();
		s.sub(7, 9);
		s.sub(10, 20);

	}

}
