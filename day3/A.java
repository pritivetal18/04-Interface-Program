package day3;

public class A {
	
	public int m1 () {
		System.out.println("m1-method");
		return(10);
	}
	public String m2(int x) {
		System.out.println("m2-method"+x);
		return("abc");
	}

	public static void main(String[] args) {
		
		A a=new A();
		int x=a.m1();
		System.out.println(x);
		
		String s=a.m2(15);
		System.out.println(s);

	}

}
