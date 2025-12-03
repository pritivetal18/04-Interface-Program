package day4constructor;

public class Multiplication1 {
	
	int s;
	int f;
	public void mul() {
		int h=s*f;
		System.out.println(h);
	}
	public static void main(String[] args) {
		Multiplication1 m=new Multiplication1();
		m.s=50;
		m.f=40;
		m.mul();
		
		Multiplication1 m1=new Multiplication1();
		m1.s=42;
		m1.f=6;
		m1.mul();
		

	}

}
