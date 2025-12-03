package day17coverientreturntype;

public class Example {
	
	public Object m1() {
		return 10;
	}
	public Object m2() {
		return "HELLO WORLD";
	}
	public Object m3() {
		return 1237.67f;
	}
	public static void main(String[] args) {
		Example e=new Example();	
		int x=(int)e.m1();
		String s=(String)e.m2();
		float f=(float)e.m3();
		
		System.out.println(x);
		System.out.println(s);
		System.out.println(f);
		
		

	}

}
