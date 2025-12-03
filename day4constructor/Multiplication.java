package day4constructor;

public class Multiplication {
	
	int a;
	int b;
	
	public Multiplication(int a,int b) {
		this.a=a;
		this.b=b;
	}
	public void mul() {
		int c=a*b;
		System.out.println(c);
	}

	public static void main(String[] args) {
		
		Multiplication m=new Multiplication(100,2);
		m.mul();
		

		Multiplication m1=new Multiplication(200,8);
		m1.mul();

		
	}
		

	}


