package day3;

public class Division {
	
	public int div(int num1,int num2) {
		int result=num1/num2;
		return result;
	}

	public static void main(String[] args) {
		
		Division d=new Division();
		int x=d.div(50, 5);
		System.out.println(x);
		

	}

}
