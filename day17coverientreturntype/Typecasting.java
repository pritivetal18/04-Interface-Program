package day17coverientreturntype;

public class Typecasting {
	public Object m1() {
		return 10;
	}
	public Object m2() {
		return "ABC";
	}

	public static void main(String[] args) {
		Typecasting t=new Typecasting();
		int x=(int)t.m1();
		String s=(String)t.m2();
		
		System.out.println(x);
		System.out.println(s);
	

	}

}
