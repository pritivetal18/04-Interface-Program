package day2;

public class Multiplication {
	
	public void mul(float a,float b) {
		float c=a*b;
		System.out.println("multiplication is " +c);
	}

	public static void main(String[] args) {
		
		Multiplication m=new Multiplication();
		m.mul(4, 8);
		m.mul(8,9);

	}

}
