package day4constructor;

public class Substraction1 {
	
	int a;
	int b;	
	public void sub() {
		int c=a-b;
		System.out.println(c);
	}
	public static void main(String[] args) {
	 
		Substraction1 s=new Substraction1();
		s.a=67;
		s.b=50;
		s.sub();
		
		Substraction1 s1=new Substraction1();
		s1.a=80;
		s1.b=78;
		s1.sub();
		

	}

}
