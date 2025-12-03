package day3;

public class Substraction {
	
	public int sub(int num1,int num2) {
		int result=num1-num2;
		return result;
	}

	public static void main(String[] args) {
		Substraction s=new Substraction();
		int x=s.sub(70, 40);
		System.out.println(x);

	}

}
