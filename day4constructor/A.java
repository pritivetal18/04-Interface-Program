package day4constructor;

public class A {
	
	public A() {
		System.out.println("Constructor - -A");
	}

	public static void main(String[] args) {
		System.out.println("main");
		
		A a=new A();
		A a1=new A();

	}

}
