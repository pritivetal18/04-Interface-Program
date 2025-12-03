package day2;

public class Division {
	
	public void div(int a, int b) {
		int c=a/b;
		System.out.println("division is"+c);
	}

	public static void main(String[] args) {
		Division d=new Division();
		d.div(99, 80);
		d.div(40, 50);

	}

}
