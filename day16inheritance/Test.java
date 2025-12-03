package day16inheritance;

public class Test {

	public static void main(String[] args) {
	
		A a=new B();
		a.m1();//m1--B
		a.m2();//m2--A
		//a.m3();//compiler error
		
		System.out.println(a.a);//10
		System.out.println(a.b);//20
		//System.out.println(a.c);//compiler error
	}
	}

       
