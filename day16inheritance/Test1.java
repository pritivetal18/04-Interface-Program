package day16inheritance;

public class Test1 {

	public static void main(String[] args) {
		B1 b = new C1();
		b.m1();//m1--B1
		b.m2();//m2--A1
		b.m3();//m3--C1
		b.m4();//m4--B1
		b.m5();//m5--C1
		
		System.out.println(b.a);//30
		System.out.println(b.b);//20
		System.out.println(b.c);//40
	}

}
