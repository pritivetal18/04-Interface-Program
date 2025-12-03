package day3;

public class Multiplication {
	
	public int mul(int num1,int num2) {
		int result= num1*num2;
		return result;
	}

	public static void main(String[] args) {
		
		Multiplication m=new Multiplication();
		int x=m.mul(8,4);
		System.out.println(x);
		
		int y=m.mul(3, 8);
		System.out.println(y);

	}

}
