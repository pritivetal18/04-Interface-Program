package day2;

public class A {
	
	public void m1(int a) {
		System.out.println("m1-method :"+a);
	}
	public void m2(int x,String s) {
		System.out.println("m2-method :"+x +s);	
	}

	public static void main(String[] args) {
		A a1=new A();
		a1.m1(5);
		a1.m1(0);
		a1.m2(7,"abc");
		a1.m2(9,"xyz");
		
		
		

	}

}
